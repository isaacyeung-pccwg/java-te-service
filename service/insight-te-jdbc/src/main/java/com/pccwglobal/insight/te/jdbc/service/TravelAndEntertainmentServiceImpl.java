package com.pccwglobal.insight.te.jdbc.service;

import static com.pccwglobal.insight.te.common.constant.Constant.*;
import static com.pccwglobal.insight.te.jdbc.mapper.CompanyEntityDynamicSqlSupport.companyEntity;
import static com.pccwglobal.insight.te.jdbc.mapper.CountryDynamicSqlSupport.country;
import static com.pccwglobal.insight.te.jdbc.mapper.DepartmentDynamicSqlSupport.department;
import static com.pccwglobal.insight.te.jdbc.mapper.EventEnrolmentDynamicSqlSupport.eventEnrolment;
import static com.pccwglobal.insight.te.jdbc.mapper.EventManagementEventDynamicSqlSupport.eventManagementEvent;
import static com.pccwglobal.insight.te.jdbc.mapper.ExchangeDynamicSqlSupport.exchange;
import static com.pccwglobal.insight.te.jdbc.mapper.GenericCodeDynamicSqlSupport.genericCode;
import static com.pccwglobal.insight.te.jdbc.mapper.JoinEventDynamicSqlSupport.joinEvent;
import static com.pccwglobal.insight.te.jdbc.mapper.OverseaTravelDynamicSqlSupport.BUCFO;
import static com.pccwglobal.insight.te.jdbc.mapper.OverseaTravelDynamicSqlSupport.CEO;
import static com.pccwglobal.insight.te.jdbc.mapper.OverseaTravelDynamicSqlSupport.ID;
import static com.pccwglobal.insight.te.jdbc.mapper.OverseaTravelDynamicSqlSupport.OTRefNo;
import static com.pccwglobal.insight.te.jdbc.mapper.OverseaTravelDynamicSqlSupport.approver1;
import static com.pccwglobal.insight.te.jdbc.mapper.OverseaTravelDynamicSqlSupport.approver2;
import static com.pccwglobal.insight.te.jdbc.mapper.OverseaTravelDynamicSqlSupport.approver3;
import static com.pccwglobal.insight.te.jdbc.mapper.OverseaTravelDynamicSqlSupport.dateFrm1;
import static com.pccwglobal.insight.te.jdbc.mapper.OverseaTravelDynamicSqlSupport.dateFrm2;
import static com.pccwglobal.insight.te.jdbc.mapper.OverseaTravelDynamicSqlSupport.dateFrm3;
import static com.pccwglobal.insight.te.jdbc.mapper.OverseaTravelDynamicSqlSupport.dest1;
import static com.pccwglobal.insight.te.jdbc.mapper.OverseaTravelDynamicSqlSupport.dest2;
import static com.pccwglobal.insight.te.jdbc.mapper.OverseaTravelDynamicSqlSupport.dest3;
import static com.pccwglobal.insight.te.jdbc.mapper.OverseaTravelDynamicSqlSupport.formStatus;
import static com.pccwglobal.insight.te.jdbc.mapper.OverseaTravelDynamicSqlSupport.groupAppr;
import static com.pccwglobal.insight.te.jdbc.mapper.OverseaTravelDynamicSqlSupport.groupApprStatus;
import static com.pccwglobal.insight.te.jdbc.mapper.OverseaTravelDynamicSqlSupport.overseaTravel;
import static com.pccwglobal.insight.te.jdbc.mapper.OverseaTravelDynamicSqlSupport.requester;
import static com.pccwglobal.insight.te.jdbc.mapper.OverseaTravelDynamicSqlSupport.salesApprover;
import static com.pccwglobal.insight.te.jdbc.mapper.OverseaTravelDynamicSqlSupport.status1;
import static com.pccwglobal.insight.te.jdbc.mapper.OverseaTravelDynamicSqlSupport.status2;
import static com.pccwglobal.insight.te.jdbc.mapper.OverseaTravelDynamicSqlSupport.status3;
import static com.pccwglobal.insight.te.jdbc.mapper.OverseaTravelDynamicSqlSupport.status4;
import static com.pccwglobal.insight.te.jdbc.mapper.OverseaTravelDynamicSqlSupport.status5;
import static com.pccwglobal.insight.te.jdbc.mapper.OverseaTravelDynamicSqlSupport.status6;
import static com.pccwglobal.insight.te.jdbc.mapper.OverseaTravelDynamicSqlSupport.travelClass;
import static com.pccwglobal.insight.te.jdbc.mapper.ReportingLevelDynamicSqlSupport.reportingLevel;
import static com.pccwglobal.insight.te.jdbc.mapper.SalesRegionDynamicSqlSupport.salesRegion;
import static com.pccwglobal.insight.te.jdbc.mapper.StaffGroupDynamicSqlSupport.staffGroup;
import static com.pccwglobal.insight.te.jdbc.mapper.StaffInfoDynamicSqlSupport.staffInfo;
import static com.pccwglobal.insight.te.jdbc.mapper.StaffRegionDynamicSqlSupport.staffRegion;
import static com.pccwglobal.insight.te.jdbc.mapper.TitleDynamicSqlSupport.title;
import static com.pccwglobal.insight.te.jdbc.mapper.VendorDynamicSqlSupport.vendor;
import static org.mybatis.dynamic.sql.SqlBuilder.and;
import static org.mybatis.dynamic.sql.SqlBuilder.equalTo;
import static org.mybatis.dynamic.sql.SqlBuilder.isBetween;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;
import static org.mybatis.dynamic.sql.SqlBuilder.isGreaterThan;
import static org.mybatis.dynamic.sql.SqlBuilder.isGreaterThanOrEqualTo;
import static org.mybatis.dynamic.sql.SqlBuilder.isIn;
import static org.mybatis.dynamic.sql.SqlBuilder.isInCaseInsensitive;
import static org.mybatis.dynamic.sql.SqlBuilder.isInWhenPresent;
import static org.mybatis.dynamic.sql.SqlBuilder.isNotInCaseInsensitive;
import static org.mybatis.dynamic.sql.SqlBuilder.isNotNull;
import static org.mybatis.dynamic.sql.SqlBuilder.isNull;
import static org.mybatis.dynamic.sql.SqlBuilder.multiply;
import static org.mybatis.dynamic.sql.SqlBuilder.or;
import static org.mybatis.dynamic.sql.SqlBuilder.selectDistinct;
import static org.mybatis.dynamic.sql.SqlBuilder.sortColumn;
import static org.mybatis.dynamic.sql.SqlBuilder.stringConstant;
import static org.mybatis.dynamic.sql.select.SelectDSL.select;

import com.google.cloud.spring.storage.GoogleStorageResource;
import com.pccwglobal.insight.te.common.constant.Constant;
import com.pccwglobal.insight.te.common.exception.AppException;
import com.pccwglobal.insight.te.common.exception.NotFoundException;
import com.pccwglobal.insight.te.common.exception.UnauthorizedException;
import com.pccwglobal.insight.te.common.utils.Utils;
import com.pccwglobal.insight.te.common.vo.ApproverVo;
import com.pccwglobal.insight.te.common.vo.AttachmentVo;
import com.pccwglobal.insight.te.common.vo.CityVo;
import com.pccwglobal.insight.te.common.vo.CompanyEntityVo;
import com.pccwglobal.insight.te.common.vo.CountryVo;
import com.pccwglobal.insight.te.common.vo.CurrentUserVo;
import com.pccwglobal.insight.te.common.vo.DepartmentVo;
import com.pccwglobal.insight.te.common.vo.EventLogVo;
import com.pccwglobal.insight.te.common.vo.EventVo;
import com.pccwglobal.insight.te.common.vo.ExchangeVo;
import com.pccwglobal.insight.te.common.vo.GenericCodeVo;
import com.pccwglobal.insight.te.common.vo.GroupVo;
import com.pccwglobal.insight.te.common.vo.JoinEventVo;
import com.pccwglobal.insight.te.common.vo.QueryCriteria;
import com.pccwglobal.insight.te.common.vo.RelatedTravelAndEntertainmentVo;
import com.pccwglobal.insight.te.common.vo.ReportingLevelVo;
import com.pccwglobal.insight.te.common.vo.SalesApproverVo;
import com.pccwglobal.insight.te.common.vo.SalesRegionVo;
import com.pccwglobal.insight.te.common.vo.SearchResultRecordVo;
import com.pccwglobal.insight.te.common.vo.SearchResultVo;
import com.pccwglobal.insight.te.common.vo.StaffInfoVo;
import com.pccwglobal.insight.te.common.vo.StaffRegionVo;
import com.pccwglobal.insight.te.common.vo.TitleVo;
import com.pccwglobal.insight.te.common.vo.TravelAndEntertainmentVo;
import com.pccwglobal.insight.te.common.vo.TravelPlanVo;
import com.pccwglobal.insight.te.jdbc.mapper.*;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.StringJoiner;
import java.util.UUID;
import java.util.stream.Collectors;

import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.apache.ibatis.session.SqlSession;
import org.mybatis.dynamic.sql.SortSpecification;
import org.mybatis.dynamic.sql.render.RenderingStrategies;
import org.mybatis.dynamic.sql.select.render.SelectStatementProvider;
import org.mybatis.dynamic.sql.where.WhereApplier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.core.io.ResourceLoader;
import org.springframework.core.io.WritableResource;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StreamUtils;

@Service
public class TravelAndEntertainmentServiceImpl implements TravelAndEntertainmentService {

    private static final int DEFAULT_PAGE_SIZE = 25;
    private static SelectStatementProvider staffInfoSelect =
            select(
                    staffInfo.loginName.as("loginName"),
                    staffInfo.staffNameFirst.as("staffNameFirst"),
                    staffInfo.staffNameLast.as("staffNameLast"),
                    staffInfo.staffNickname.as("staffNickname"),
                    staffInfo.staffNameChinese.as("staffNameChinese"),
                    staffInfo.manNo.as("manNo"),
                    staffInfo.dateJoined.as("dateJoined"),
                    staffInfo.dateQuit.as("dateQuit"),
                    staffInfo.sex.as("sex"),
                    staffInfo.nationality.as("nationality"),
                    staffInfo.grade.as("grade"),
                    staffInfo.leaveEntitled.as("leaveEntitled"),
                    staffInfo.leaveBalance.as("leaveBalance"),
                    staffInfo.lastYrBalance.as("lastYrBalance"),
                    staffInfo.floaterleave.as("floaterleave"),
                    staffInfo.email.as("email"),
                    staffInfo.subRegionID.as("subRegionID"),
                    staffInfo.isStaff.as("isStaff"),
                    staffInfo.payCurr.as("payCurr"),
                    staffInfo.staffNo.as("staffNo"),
                    staffInfo.nonRegular.as("nonRegular"),
                    staffInfo.company.as("company"),
                    companyEntity.coName.as("companyText"),
                    staffInfo.department.as("department"),
                    department.deptname.as("departmentText"),
                    staffInfo.officeLocation.as("officeLocation"),
                    country.countryName.as("officeLocationText"),
                    staffInfo.title.as("title"),
                    title.titleName.as("titleText"),
                    staffInfo.position.as("position"))
                    .from(staffInfo)
                    .leftJoin(companyEntity)
                    .on(staffInfo.company, equalTo(companyEntity.coCode))
                    .leftJoin(department)
                    .on(staffInfo.department, equalTo(department.ID))
                    .leftJoin(country)
                    .on(staffInfo.officeLocation, equalTo(country.ID))
                    .leftJoin(title)
                    .on(staffInfo.title, equalTo(TitleDynamicSqlSupport.ID))
                    .build()
                    .render(RenderingStrategies.MYBATIS3);
    private final Logger log = LoggerFactory.getLogger(this.getClass());
    private SqlSession sqlSession;
    private OverseaTravelMapper overseaTravelMapper;
    private NotificationService notificationService;
    private VendorMapper vendorMapper;
    private BRBudgetMapper brBudgetMapper;
    private BRBudgetLineMapper brBudgetLineMapper;
    private PCActFlowMapper pcActFlowMapper;
    private ResourceLoader resourceLoader;
    @Value("${gsPath}")
    private String gsPath;
    private ApproveOverseaTravelMapper approveOverseaTravelMapper;

    @Autowired
    public TravelAndEntertainmentServiceImpl(
            SqlSession sqlSession, NotificationService notificationService, ResourceLoader resourceLoader, ApproveOverseaTravelMapper approveOverseaTravelMapper) {
        this.sqlSession = sqlSession;
        this.notificationService = notificationService;
        this.resourceLoader = resourceLoader;
        this.approveOverseaTravelMapper = approveOverseaTravelMapper;
    }

    @Override
    public SearchResultVo fetchActionItemsForUser(String login, QueryCriteria query) {
        query = initQuery(query);

        WhereApplier criteria =
                d ->
                        d.where(
                                overseaTravel.formStatus,
                                isNotInCaseInsensitive(STATUS_SAVED, STATUS_CANCELLED, STATUS_APPROVED, STATUS_DENIED),
                                and(
                                        approver1,
                                        isEqualTo(login),
                                        and(status1, isInCaseInsensitive(STATUS_AWAITING_APPROVAL, STATUS_ON_HOLD)),
                                        or(
                                                approver2,
                                                isEqualTo(login),
                                                and(status2, isInCaseInsensitive(STATUS_AWAITING_APPROVAL, STATUS_ON_HOLD))),
                                        or(
                                                approver2,
                                                isEqualTo(login),
                                                and(status2, isInCaseInsensitive(STATUS_AWAITING_APPROVAL, STATUS_ON_HOLD))),
                                        or(
                                                approver3,
                                                isEqualTo(login),
                                                and(status3, isInCaseInsensitive(STATUS_AWAITING_APPROVAL, STATUS_ON_HOLD))),
                                        or(
                                                salesApprover,
                                                isEqualTo(login),
                                                and(status4,
                                                        isInCaseInsensitive(STATUS_AWAITING_APPROVAL, STATUS_ON_HOLD))),
                                        or(
                                                BUCFO,
                                                isEqualTo(login),
                                                and(status5,
                                                        isInCaseInsensitive(STATUS_AWAITING_APPROVAL, STATUS_ON_HOLD))),
                                        or(
                                                CEO,
                                                isEqualTo(login),
                                                and(status6,
                                                        isInCaseInsensitive(STATUS_AWAITING_APPROVAL, STATUS_ON_HOLD))),
                                        or(
                                                groupApprStatus,
                                                isEqualTo(STATUS_AWAITING_APPROVAL).filter(s -> isPrereleaseUser(login) && isInGroupApprover(
                                                        login))
                                        )
                                ));
        return doSearch(criteria, query);
    }

    private QueryCriteria initQuery(QueryCriteria query) {
        if (query == null) {
            query = new QueryCriteria();
        }
        if (query.getOffset() == null) {
            query.setOffset(0);
        }
        if (query.getLimit() == null) {
            query.setLimit(DEFAULT_PAGE_SIZE);
        }
        return query;
    }

    private SearchResultVo doSearch(WhereApplier criteria, final QueryCriteria query) {
        SearchResultVo result = new SearchResultVo();

        Long total = getOverseaTravelMapper().count(c -> c.applyWhere(criteria));
        if (total == 0) {
            return emptySearchResult();
        }
        result.setTotalCount(total);
        result.setPage(query.getOffset() / query.getLimit());

        // order by natual sequence ( ID ) by default
        SortSpecification sorting =
                query.getSortBy() != null ? sortColumn(query.getSortBy()) : sortColumn("ReqDate").descending();
        sorting =
                query.getSortDirection() != null
                        ? query.getSortDirection().equalsIgnoreCase("desc") ? sorting.descending() : sorting
                        : sorting;

        SelectStatementProvider selectStatement = null;
        if (query.getSortBy() != null && query.getSortBy().equalsIgnoreCase("country.countryName")) {
            selectStatement =
                    selectDistinct(
                            overseaTravel.ID,
                            overseaTravel.OTRefNo,
                            overseaTravel.balance,
                            overseaTravel.localCcy,
                            overseaTravel.reqDate,
                            overseaTravel.dest1,
                            overseaTravel.dateFrm1,
                            overseaTravel.dateFrm2,
                            overseaTravel.dateFrm3,
                            overseaTravel.requester,
                            overseaTravel.formStatus,
                            country.countryName)
                            .from(overseaTravel)
                            .leftJoin(country, "country")
                            .on(overseaTravel.dest1, equalTo(country.ID))
                            .applyWhere(criteria)
                            .orderBy(sorting)
                            .limit(query.getLimit())
                            .offset(query.getOffset())
                            .build()
                            .render(RenderingStrategies.MYBATIS3);
        } else if (query.getSortBy() != null && query.getSortBy().equalsIgnoreCase("gc.Description")) {
            selectStatement =
                    selectDistinct(
                            overseaTravel.ID,
                            overseaTravel.OTRefNo,
                            overseaTravel.balance,
                            overseaTravel.localCcy,
                            overseaTravel.reqDate,
                            overseaTravel.dest1,
                            overseaTravel.dateFrm1,
                            overseaTravel.dateFrm2,
                            overseaTravel.dateFrm3,
                            overseaTravel.requester,
                            overseaTravel.formStatus,
                            genericCode.description)
                            .from(overseaTravel)
                            .leftJoin(genericCode, "gc")
                            .on(
                                    overseaTravel.formStatus,
                                    equalTo(genericCode.codeValue),
                                    and(genericCode.codeType, equalTo(stringConstant(GENERIC_CODE_TYPE_TE_STATUS))),
                                    and(genericCode.codeCat, equalTo(stringConstant(GENERIC_CODE_CAT_TE_STATUS))))
                            .applyWhere(criteria)
                            .orderBy(sorting)
                            .limit(query.getLimit())
                            .offset(query.getOffset())
                            .build()
                            .render(RenderingStrategies.MYBATIS3);
        } else if (query.getSortBy() != null && query.getSortBy().equalsIgnoreCase("balanceUSD")) {
            selectStatement =
                    selectDistinct(
                            overseaTravel.ID,
                            overseaTravel.OTRefNo,
                            overseaTravel.balance,
                            overseaTravel.localCcy,
                            overseaTravel.reqDate,
                            overseaTravel.dest1,
                            overseaTravel.dateFrm1,
                            overseaTravel.dateFrm2,
                            overseaTravel.dateFrm3,
                            overseaTravel.requester,
                            overseaTravel.formStatus,
                            multiply(overseaTravel.balance, exchange.rate).as("balanceUSD"),
                            exchange.currencyTo.as("USD"))
                            .from(overseaTravel)
                            .leftJoin(exchange)
                            .on(
                                    overseaTravel.localCcy,
                                    equalTo(exchange.currencyFrom),
                                    and(exchange.currencyTo, equalTo(stringConstant("USD"))))
                            .applyWhere(criteria)
                            .orderBy(sorting)
                            .limit(query.getLimit())
                            .offset(query.getOffset())
                            .build()
                            .render(RenderingStrategies.MYBATIS3);
        } else {
            selectStatement =
                    select(
                            overseaTravel.ID,
                            overseaTravel.OTRefNo,
                            overseaTravel.balance,
                            overseaTravel.localCcy,
                            overseaTravel.reqDate,
                            overseaTravel.dest1,
                            overseaTravel.dateFrm1,
                            overseaTravel.dateFrm2,
                            overseaTravel.dateFrm3,
                            overseaTravel.requester,
                            overseaTravel.formStatus)
                            .from(overseaTravel)
                            .applyWhere(criteria)
                            .orderBy(sorting)
                            .limit(query.getLimit())
                            .offset(query.getOffset())
                            .build()
                            .render(RenderingStrategies.MYBATIS3);
        }

        List<SearchResultRecordVo> list =
                getOverseaTravelMapper().selectMany(selectStatement).stream()
                        .map(
                                ot -> {
                                    SearchResultRecordVo recordVo = new SearchResultRecordVo();
                                    recordVo.setId(ot.getID());
                                    recordVo.setBalance(ot.getBalance());
                                    recordVo.setLocalCurrency(ot.getLocalCcy());
                                    recordVo.setRefNo(ot.getOTRefNo());
                                    recordVo.setRequestDate(ot.getReqDate());
                                    recordVo.setStartDate(
                                            Utils.formatStartDate(Utils.min(ot.getDateFrm1(), ot.getDateFrm2(), ot.getDateFrm3())));
                                    if (ot.getRequester() != null) {
                                        recordVo.setRequester(fetchStaffInfoByLogin(ot.getRequester()));
                                    }
                                    if (ot.getFormStatus() != null && !ot.getFormStatus().isEmpty()) {
                                        recordVo.setFormStatus(
                                                fetchGenericCodesOfApprovalStatus().stream()
                                                        .filter(
                                                                code -> ot.getFormStatus().equalsIgnoreCase(code.getCodeValue()))
                                                        .findFirst()
                                                        .orElse(null));
                                    }
                                    if (ot.getLocalCcy() != null && ot.getLocalCcy().equalsIgnoreCase("USD")) {
                                        recordVo.setBalanceUSD(ot.getBalance());
                                    } else {
                                        ExchangeVo rate = fetchExchangeRate(ot.getLocalCcy(), "USD");
                                        recordVo.setBalanceUSD(
                                                (ot.getBalance() == null || rate == null)
                                                        ? new BigDecimal(0.00)
                                                        : ot.getBalance().multiply(rate.getRate()));
                                    }

                                    List<CountryVo> countries = new ArrayList<>();
                                    countries.add(fetchCountryById(ot.getDest1()));
                                    recordVo.setDestinationCountries(countries);

                                    return recordVo;
                                })
                        .collect(Collectors.toList());

        result.setData(list);
        return result;
    }

    private OverseaTravelMapper getOverseaTravelMapper() {
        if (overseaTravelMapper == null) {
            overseaTravelMapper = sqlSession.getMapper(OverseaTravelMapper.class);
        }
        return overseaTravelMapper;
    }

    private SearchResultVo emptySearchResult() {
        SearchResultVo result = new SearchResultVo();
        result.setTotalCount(0);
        result.setPage(0);
        result.setData(new ArrayList<>());
        return result;
    }

    @Cacheable("exchangeRate")
    public ExchangeVo fetchExchangeRate(String from, String to) {
        if (from == null || from.isEmpty() || to == null || to.isEmpty()) {
            return null;
        }
        ExchangeMapper mapper = sqlSession.getMapper(ExchangeMapper.class);
        return mapper.selectDistinct(s -> s
                        .where(exchange.currencyFrom, isEqualTo(from), and(exchange.currencyTo, isEqualTo(to)))
                        .orderBy(exchange.period.descending())
                        .limit(1))
                .stream()
                .map(
                        e -> {
                            ExchangeVo vo = new ExchangeVo();
                            BeanUtils.copyProperties(e, vo);
                            return vo;
                        })
                .findFirst()
                .orElse(null);
    }

    @Override
    public SearchResultVo fetchTECreatedByUser(String login, QueryCriteria query) {
        query = initQuery(query);

        List<JoinEventVo> teEvents = null;
        if (query.getEventId() != null) {
            teEvents = fetchJoinEventsByEventId(query.getEventId());
            if (teEvents == null || teEvents.size() == 0) {
                return emptySearchResult();
            }
        }

        QueryCriteria finalQuery = query;
        List<JoinEventVo> finalTeEvents = teEvents;
        WhereApplier criteria =
                d ->
                        d.where(requester, isEqualTo(login))
                                .and(ID, isEqualTo(finalQuery.getTeId()).filter(Objects::nonNull))
                                .and(OTRefNo, isEqualTo(finalQuery.getRefNo()).filter(Objects::nonNull))
                                .and(
                                        dest1,
                                        isEqualTo(finalQuery.getCountryId()).filter(Objects::nonNull),
                                        or(dest2, isEqualTo(finalQuery.getCountryId()).filter(Objects::nonNull)),
                                        or(dest3, isEqualTo(finalQuery.getCountryId()).filter(Objects::nonNull)))
                                .and(formStatus, isEqualTo(finalQuery.getFormStatus()).filter(Objects::nonNull))
                                .and(travelClass, isEqualTo(finalQuery.getTravelClass()).filter(Objects::nonNull))
                                .and(
                                        dateFrm1,
                                        isBetween(finalQuery.getDateFrom())
                                                .and(finalQuery.getDateTo())
                                                .filter((from, to) -> from != null && to != null),
                                        or(
                                                dateFrm2,
                                                isBetween(finalQuery.getDateFrom())
                                                        .and(finalQuery.getDateTo())
                                                        .filter((from, to) -> from != null && to != null)),
                                        or(
                                                dateFrm3,
                                                isBetween(finalQuery.getDateFrom())
                                                        .and(finalQuery.getDateTo())
                                                        .filter((from, to) -> from != null && to != null)))
                                .and(
                                        ID,
                                        isInWhenPresent(
                                                finalTeEvents != null
                                                        ? finalTeEvents.stream()
                                                        .map(JoinEventVo::getTEID)
                                                        .collect(Collectors.toList())
                                                        : Collections.emptyList()))
                                .and(requester, isEqualTo(finalQuery.getRequesterLogin()).filter(Objects::nonNull));

        return doSearch(criteria, finalQuery);
    }

    @Override
    public SearchResultVo fetchTEPendingApprovalByUser(String login, QueryCriteria query) {
        query = initQuery(query);

        List<JoinEventVo> teEvents = null;
        if (query.getEventId() != null) {
            teEvents = fetchJoinEventsByEventId(query.getEventId());
            if (teEvents == null || teEvents.size() == 0) {
                return emptySearchResult();
            }
        }

        QueryCriteria finalQuery = query;
        List<JoinEventVo> finalTeEvents = teEvents;
        WhereApplier criteria =
                d ->
                        d.where(
                                        approver1,
                                        isEqualTo(login),
                                        or(
                                                approver2,
                                                isEqualTo(login)),
                                        or(
                                                approver3,
                                                isEqualTo(login)),
                                        or(
                                                salesApprover,
                                                isEqualTo(login)),
                                        or(BUCFO, isEqualTo(login)),
                                        or(CEO, isEqualTo(login)),
                                        or(groupAppr, isEqualTo(login)),
                                        or(groupApprStatus,
                                                isEqualTo(STATUS_AWAITING_APPROVAL).filter(s -> isInGroupApprover(
                                                        login))))
                                .and(ID, isEqualTo(finalQuery.getTeId()).filter(Objects::nonNull))
                                .and(OTRefNo, isEqualTo(finalQuery.getRefNo()).filter(Objects::nonNull))
                                .and(
                                        dest1,
                                        isEqualTo(finalQuery.getCountryId()).filter(Objects::nonNull),
                                        or(dest2, isEqualTo(finalQuery.getCountryId()).filter(Objects::nonNull)),
                                        or(dest3, isEqualTo(finalQuery.getCountryId()).filter(Objects::nonNull)))
                                .and(formStatus, isEqualTo(finalQuery.getFormStatus()).filter(Objects::nonNull))
                                .and(travelClass, isEqualTo(finalQuery.getTravelClass()).filter(Objects::nonNull))
                                .and(
                                        dateFrm1,
                                        isBetween(finalQuery.getDateFrom())
                                                .and(finalQuery.getDateTo())
                                                .filter((from, to) -> from != null && to != null),
                                        or(
                                                dateFrm2,
                                                isBetween(finalQuery.getDateFrom())
                                                        .and(finalQuery.getDateTo())
                                                        .filter((from, to) -> from != null && to != null)),
                                        or(
                                                dateFrm3,
                                                isBetween(finalQuery.getDateFrom())
                                                        .and(finalQuery.getDateTo())
                                                        .filter((from, to) -> from != null && to != null)))
                                .and(
                                        approver1,
                                        isEqualTo(finalQuery.getApproverLogin()).filter(Objects::nonNull),
                                        or(approver2, isEqualTo(finalQuery.getApproverLogin()).filter(Objects::nonNull)),
                                        or(approver3, isEqualTo(finalQuery.getApproverLogin()).filter(Objects::nonNull)))
                                .and(
                                        ID,
                                        isInWhenPresent(
                                                finalTeEvents != null
                                                        ? finalTeEvents.stream()
                                                        .map(JoinEventVo::getTEID)
                                                        .collect(Collectors.toList())
                                                        : Collections.emptyList()))
                                .and(requester, isEqualTo(finalQuery.getRequesterLogin()).filter(Objects::nonNull))
                                .and(
                                        salesApprover,
                                        isEqualTo(finalQuery.getSalesApproverLogin()).filter(Objects::nonNull))
                                .and(
                                        formStatus,
                                        isNotInCaseInsensitive(STATUS_CANCELLED, STATUS_SAVED));
        return doSearch(criteria, finalQuery);
    }

    private boolean isInGroupApprover(String login) {
        return fetchGroupsByLogin(login).stream()
                .anyMatch(g -> StringUtils.equals(USER_GROUP_ID_TEGA, g.getID()));
    }

    @Override
    public SearchResultVo fetchTEOfAnyUser(String login, QueryCriteria query) {
        query = initQuery(query);

        QueryCriteria finalQuery = query;

        List<ReportingLevelVo> reportingLevelVos = null;
        if (query.getRegion() != null) {
            reportingLevelVos = fetchReportingLevelsByStaffRegionType(login, query.getRegion());
            if (reportingLevelVos == null || reportingLevelVos.size() == 0) {
                return emptySearchResult();
            }
        }

        List<JoinEventVo> teEvents = null;
        if (query.getEventId() != null) {
            teEvents = fetchJoinEventsByEventId(query.getEventId());
            if (teEvents == null || teEvents.size() == 0) {
                return emptySearchResult();
            }
        }

        List<ReportingLevelVo> finalReportingLevelVos = reportingLevelVos;
        List<JoinEventVo> finalTeEvents = teEvents;
        WhereApplier criteria =
                d ->
                        d.where(ID, isEqualTo(finalQuery.getTeId()).filter(Objects::nonNull))
                                .and(OTRefNo, isEqualTo(finalQuery.getRefNo()).filter(Objects::nonNull))
                                .and(
                                        dest1,
                                        isEqualTo(finalQuery.getCountryId()).filter(Objects::nonNull),
                                        or(dest2, isEqualTo(finalQuery.getCountryId()).filter(Objects::nonNull)),
                                        or(dest3, isEqualTo(finalQuery.getCountryId()).filter(Objects::nonNull)))
                                .and(formStatus, isEqualTo(finalQuery.getFormStatus()).filter(Objects::nonNull))
                                .and(travelClass, isEqualTo(finalQuery.getTravelClass()).filter(Objects::nonNull))
                                .and(
                                        dateFrm1,
                                        isBetween(finalQuery.getDateFrom())
                                                .and(finalQuery.getDateTo())
                                                .filter((from, to) -> from != null && to != null),
                                        or(
                                                dateFrm2,
                                                isBetween(finalQuery.getDateFrom())
                                                        .and(finalQuery.getDateTo())
                                                        .filter((from, to) -> from != null && to != null)),
                                        or(
                                                dateFrm3,
                                                isBetween(finalQuery.getDateFrom())
                                                        .and(finalQuery.getDateTo())
                                                        .filter((from, to) -> from != null && to != null)))
                                .and(
                                        approver1,
                                        isEqualTo(finalQuery.getApproverLogin()).filter(Objects::nonNull),
                                        or(approver2, isEqualTo(finalQuery.getApproverLogin()).filter(Objects::nonNull)),
                                        or(approver3, isEqualTo(finalQuery.getApproverLogin()).filter(Objects::nonNull)))
                                .and(
                                        requester,
                                        isInWhenPresent(
                                                finalReportingLevelVos != null
                                                        ? finalReportingLevelVos.stream()
                                                        .map(ReportingLevelVo::getLoginName)
                                                        .collect(Collectors.toList())
                                                        : Collections.emptyList()))
                                .and(
                                        ID,
                                        isInWhenPresent(
                                                finalTeEvents != null
                                                        ? finalTeEvents.stream()
                                                        .map(JoinEventVo::getTEID)
                                                        .collect(Collectors.toList())
                                                        : Collections.emptyList()))
                                .and(requester, isEqualTo(finalQuery.getRequesterLogin()).filter(Objects::nonNull))
                                .and(
                                        salesApprover,
                                        isEqualTo(finalQuery.getSalesApproverLogin()).filter(Objects::nonNull));

        return doSearch(criteria, finalQuery);
    }

    @Override
    public TravelAndEntertainmentVo fetchTEById(String login, int id) {
        if (login == null) {
            return null;
        }
        OverseaTravel ot = getOverseaTravelMapper().selectByPrimaryKey(id).orElse(null);
        return convertOverseaTravelToTravelAndEntertainmentVo(login, ot);
    }

    @Override
    public TravelAndEntertainmentVo fetchTEByRefNo(String login, String refNo) {
//    if (login == null || refNo == null) {
//      return null;
//    }
        OverseaTravel ot =
                getOverseaTravelMapper().select(s -> s.where(overseaTravel.OTRefNo, isEqualTo(refNo)))
                        .stream()
                        .findFirst()
                        .orElse(null);
        return convertOverseaTravelToTravelAndEntertainmentVo(login, ot);
    }

    @Override
    public List<RelatedTravelAndEntertainmentVo> fetchRelatedTE(String login, Integer id) {
        if (login == null || id == null) {
            return Collections.emptyList();
        }

        OverseaTravel ot = getOverseaTravelMapper().selectByPrimaryKey(id).orElse(null);
        if (ot == null) {
            return Collections.emptyList();
        }
        if (ot.getMasterOT() != null && ot.getMasterOT() == 0) {
            // this is a master TE, fetch the sub TEs directly
            return fetchDirectSubTEsByMasterId(login, id);
        } else if (ot.getMasterOT() != null && ot.getMasterOT() > 0) {
            // this is a sub TE
            return fetchDirectSubTEsByMasterId(login, ot.getMasterOT());
        } else {
            return Collections.emptyList();
        }
    }

    @Cacheable("masterTEOfTEId")
    public RelatedTravelAndEntertainmentVo fetchMasterTE(String login, Integer masterId) {
        if (masterId == null || masterId <= 0) {
            return null;
        }
        return getOverseaTravelMapper()
                .selectMany(
                        select(
                                overseaTravel.ID,
                                overseaTravel.OTRefNo,
                                overseaTravel.balance,
                                overseaTravel.formStatus,
                                overseaTravel.localCcy,
                                overseaTravel.masterOT)
                                .from(overseaTravel)
                                .where(overseaTravel.ID, isEqualTo(masterId))
                                .build()
                                .render(RenderingStrategies.MYBATIS3))
                .stream()
                .map(
                        ot -> {
                            RelatedTravelAndEntertainmentVo vo = new RelatedTravelAndEntertainmentVo();
                            vo.setId(ot.getID());
                            vo.setRefNo(ot.getOTRefNo());
                            vo.setBalance(ot.getBalance());
                            vo.setCurrency(ot.getLocalCcy());
                            vo.setMasterId(ot.getMasterOT());
                            vo.setStatus(fetchGenericCodesOfApprovalStatusByCodeValue(ot.getFormStatus()));
                            return vo;
                        })
                .findFirst()
                .orElse(null);
    }

    @Cacheable("listOfApprovers")
    @Override
    public List<ApproverVo> fetchApprovers(String login) {
        StaffInfoMapper mapper = sqlSession.getMapper(StaffInfoMapper.class);

        return mapper.selectDistinct(s -> s.leftJoin(staffGroup)
                        .on(StaffInfoDynamicSqlSupport.loginName, equalTo(StaffGroupDynamicSqlSupport.loginName))
                        .where(StaffGroupDynamicSqlSupport.groupID, isEqualTo(USER_GROUP_ID_OT))
                        .and(
                                StaffInfoDynamicSqlSupport.dateQuit,
                                isNull(),
                                or(StaffInfoDynamicSqlSupport.dateQuit, isGreaterThan(new Date()))))
                .stream()
                .map(
                        si -> {
                            ApproverVo vo = new ApproverVo();
                            BeanUtils.copyProperties(si, vo);
                            return vo;
                        })
                .collect(Collectors.toList());
    }

    @Cacheable("listOfSalesApprovers")
    @Override
    public List<SalesApproverVo> fetchSalesApprovers(String login) {
        StaffInfoMapper mapper = sqlSession.getMapper(StaffInfoMapper.class);
        return mapper.selectDistinct(s -> s.leftJoin(staffGroup)
                        .on(StaffInfoDynamicSqlSupport.loginName, equalTo(StaffGroupDynamicSqlSupport.loginName))
                        .where(StaffGroupDynamicSqlSupport.groupID, isEqualTo(USER_GROUP_ID_RSH))
                        .and(
                                StaffInfoDynamicSqlSupport.dateQuit,
                                isNull(),
                                or(StaffInfoDynamicSqlSupport.dateQuit, isGreaterThan(new Date()))))
                .stream()
                .map(
                        si -> {
                            SalesApproverVo vo = new SalesApproverVo();
                            BeanUtils.copyProperties(si, vo);
                            return vo;
                        })
                .collect(Collectors.toList());
    }

    @Cacheable("staffInfo")
    public StaffInfoVo fetchStaffInfoByLogin(String login) {
        StaffInfoMapper mapper = sqlSession.getMapper(StaffInfoMapper.class);
        return mapper
                .selectStaff(
                        select(
                                staffInfo.loginName.as("loginName"),
                                staffInfo.staffNameFirst.as("staffNameFirst"),
                                staffInfo.staffNameLast.as("staffNameLast"),
                                staffInfo.staffNickname.as("staffNickname"),
                                staffInfo.staffNameChinese.as("staffNameChinese"),
                                staffInfo.manNo.as("manNo"),
                                staffInfo.dateJoined.as("dateJoined"),
                                staffInfo.dateQuit.as("dateQuit"),
                                staffInfo.sex.as("sex"),
                                staffInfo.nationality.as("nationality"),
                                staffInfo.grade.as("grade"),
                                staffInfo.leaveEntitled.as("leaveEntitled"),
                                staffInfo.leaveBalance.as("leaveBalance"),
                                staffInfo.lastYrBalance.as("lastYrBalance"),
                                staffInfo.floaterleave.as("floaterleave"),
                                staffInfo.email.as("email"),
                                staffInfo.subRegionID.as("subRegionID"),
                                staffInfo.isStaff.as("isStaff"),
                                staffInfo.payCurr.as("payCurr"),
                                staffInfo.staffNo.as("staffNo"),
                                staffInfo.nonRegular.as("nonRegular"),
                                staffInfo.company.as("company"),
                                companyEntity.coName.as("companyText"),
                                staffInfo.department.as("department"),
                                department.deptname.as("departmentText"),
                                staffInfo.officeLocation.as("officeLocation"),
                                country.countryName.as("officeLocationText"),
                                staffInfo.title.as("title"),
                                title.titleName.as("titleText"),
                                staffInfo.position.as("position"))
                                .from(staffInfo)
                                .leftJoin(companyEntity)
                                .on(staffInfo.company, equalTo(companyEntity.coCode))
                                .leftJoin(department)
                                .on(staffInfo.department, equalTo(department.ID))
                                .leftJoin(country)
                                .on(staffInfo.officeLocation, equalTo(country.ID))
                                .leftJoin(title)
                                .on(staffInfo.title, equalTo(TitleDynamicSqlSupport.ID))
                                .where(staffInfo.loginName, isEqualTo(login))
                                .build()
                                .render(RenderingStrategies.MYBATIS3))
                .orElse(null);
    }

    @Cacheable("staffInfos")
    public List<StaffInfoVo> fetchStaffInfosByLogin(List<String> logins) {
        StaffInfoMapper mapper = sqlSession.getMapper(StaffInfoMapper.class);
        return mapper.select(s -> s.where(StaffInfoDynamicSqlSupport.loginName, isIn(logins)))
                .stream()
                .map(
                        staff -> {
                            StaffInfoVo vo = new StaffInfoVo();
                            BeanUtils.copyProperties(staff, vo);
                            return vo;
                        })
                .collect(Collectors.toList());
    }

    @Cacheable("companyEntityByCode")
    public CompanyEntityVo fetchCompanyEntityByCode(String companyCode) {
        CompanyEntityMapper mapper = sqlSession.getMapper(CompanyEntityMapper.class);
        CompanyEntity co = mapper.selectByPrimaryKey(companyCode).orElse(null);
        if (co != null) {
            CompanyEntityVo vo = new CompanyEntityVo();
            BeanUtils.copyProperties(co, vo);
            return vo;
        }
        return null;
    }

    @Cacheable("country")
    public CountryVo fetchCountryById(@NonNull String id) {
        CountryMapper mapper = sqlSession.getMapper(CountryMapper.class);
        Country country = mapper.selectByPrimaryKey(id).orElse(null);
        if (country != null) {
            CountryVo vo = new CountryVo();
            BeanUtils.copyProperties(country, vo);
            return vo;
        }
        return null;
    }

    @Cacheable("genericCodes")
    public List<GenericCodeVo> fetchGenericCodes(
            String codeType, String codeCat, String filterCode, String codeSubCat) {
        GenericCodeMapper mapper = sqlSession.getMapper(GenericCodeMapper.class);
        return mapper.select(s -> s
                        .where(GenericCodeDynamicSqlSupport.codeType, isEqualTo(codeType).filter(Objects::nonNull))
                        .and(GenericCodeDynamicSqlSupport.codeCat, isEqualTo(codeCat).filter(Objects::nonNull))
                        .and(GenericCodeDynamicSqlSupport.filterCode, isEqualTo(filterCode).filter(Objects::nonNull))
                        .and(GenericCodeDynamicSqlSupport.codeSubcat, isEqualTo(codeSubCat).filter(Objects::nonNull))
                        .orderBy(GenericCodeDynamicSqlSupport.sequence)).stream()
                .map(
                        code -> {
                            GenericCodeVo vo = new GenericCodeVo();
                            BeanUtils.copyProperties(code, vo);
                            return vo;
                        })
                .collect(Collectors.toList());
    }

    @Cacheable("joinEventReasonCodes")
    public List<GenericCodeVo> fetchGenericCodesOfJoinEventReason() {
        return fetchGenericCodes(
                GENERIC_CODE_TYPE_TE_JOIN_EVENT_REASON, GENERIC_CODE_CAT_TE_JOIN_EVENT_REASON, null, null);
    }

    @Cacheable(value = "approvalStatusCodesByUsername")
    public List<GenericCodeVo> fetchGenericCodesOfApprovalStatus(String username) {

        List<GenericCodeVo> genericCodeVoList =
                fetchGenericCodes(GENERIC_CODE_TYPE_TE_STATUS, GENERIC_CODE_CAT_TE_STATUS, null, null);

        //TODO: refactor after release
        if (!isPrereleaseUser(username)) {
            return genericCodeVoList.stream().filter(genericCodeVo -> !StringUtils.equals(
                    STATUS_AWAITING_GROUP_APPROVAL, genericCodeVo.getCodeValue())).collect(Collectors.toList());
        }

        return genericCodeVoList;
    }

    @Cacheable("approvalStatusCodes")
    public List<GenericCodeVo> fetchGenericCodesOfApprovalStatus() {
        List<GenericCodeVo> genericCodeVoList =
                fetchGenericCodes(GENERIC_CODE_TYPE_TE_STATUS, GENERIC_CODE_CAT_TE_STATUS, null, null);

        return genericCodeVoList;
    }

    @Cacheable("countries")
    public List<CountryVo> fetchAllCountries() {
        CountryMapper mapper = sqlSession.getMapper(CountryMapper.class);
        return mapper.select(s -> s.orderBy(country.countryName)).stream()
                .map(
                        country -> {
                            CountryVo vo = new CountryVo();
                            BeanUtils.copyProperties(country, vo);
                            return vo;
                        })
                .collect(Collectors.toList());
    }

    @Cacheable("cities")
    public List<CityVo> fetchAllCities() {
        CityMapper mapper = sqlSession.getMapper(CityMapper.class);
        return mapper.select(s -> s).stream()
                .map(
                        city -> {
                            CityVo vo = new CityVo();
                            BeanUtils.copyProperties(city, vo);
                            return vo;
                        })
                .collect(Collectors.toList());
    }

    @Cacheable("salesRegions")
    public List<SalesRegionVo> fetchAllSalesRegions() {
        SalesRegionMapper mapper = sqlSession.getMapper(SalesRegionMapper.class);
        return mapper.select(s -> s.orderBy(salesRegion.orderID)).stream()
                .map(
                        r -> {
                            SalesRegionVo vo = new SalesRegionVo();
                            BeanUtils.copyProperties(r, vo);
                            return vo;
                        })
                .collect(Collectors.toList());
    }

    @Cacheable("staffRegions")
    public List<StaffRegionVo> fetchAllStaffRegions() {
        StaffRegionMapper mapper = sqlSession.getMapper(StaffRegionMapper.class);
        return mapper.select(s -> s.orderBy(StaffRegionDynamicSqlSupport.sequence))
                .stream()
                .map(
                        region -> {
                            StaffRegionVo vo = new StaffRegionVo();
                            BeanUtils.copyProperties(region, vo);
                            return vo;
                        })
                .collect(Collectors.toList());
    }

    @Cacheable("staffRegionsByType")
    public List<StaffRegionVo> fetchStaffRegionsByType(String type) {
        StaffRegionMapper mapper = sqlSession.getMapper(StaffRegionMapper.class);
        return mapper.select(s -> s.where(staffRegion.type, isEqualTo(type))
                        .orderBy(staffRegion.sequence)).stream()
                .map(
                        region -> {
                            StaffRegionVo vo = new StaffRegionVo();
                            BeanUtils.copyProperties(region, vo);
                            return vo;
                        })
                .collect(Collectors.toList());
    }

    @Override
    public List<EventVo> fetchAvailableEventsOfRecentYears(String login, int years) {
        EventVoMapper mapper = sqlSession.getMapper(EventVoMapper.class);
        SelectStatementProvider selectStatement =
                select(
                        eventManagementEvent.ID,
                        eventManagementEvent.name,
                        eventManagementEvent.startDate,
                        eventManagementEvent.endDate,
                        eventManagementEvent.countryID,
                        eventManagementEvent.city,
                        eventEnrolment.reasonCode,
                        eventEnrolment.reasonOthers,
                        eventEnrolment.justification)
                        .from(eventManagementEvent)
                        .leftJoin(eventEnrolment)
                        .on(eventManagementEvent.ID, equalTo(eventEnrolment.eventID))
                        .where(eventEnrolment.ID, isNotNull())
                        .and(eventEnrolment.requesterLogin, isEqualTo(login))
                        .and(eventEnrolment.status, isEqualTo(EVENT_ENROLMENT_STATUS_APPROVED))
                        .and(
                                eventManagementEvent.endDate,
                                isGreaterThanOrEqualTo(DateUtils.addYears(new Date(), -years)))
                        .orderBy(
                                eventManagementEvent.startDate,
                                eventManagementEvent.endDate,
                                eventManagementEvent.name)
                        .build()
                        .render(RenderingStrategies.MYBATIS3);
        return mapper.selectEventVo(selectStatement);
    }

    @Cacheable("allRecentEvents")
    @Override
    public List<EventVo> fetchAllEventsOfRecentYears(String login, int years) {
        EventManagementEventMapper mapper = sqlSession.getMapper(EventManagementEventMapper.class);

        SelectStatementProvider selectStatement =
                select(
                        eventManagementEvent.ID,
                        eventManagementEvent.name,
                        eventManagementEvent.startDate,
                        eventManagementEvent.endDate,
                        eventManagementEvent.countryID,
                        eventManagementEvent.city)
                        .from(eventManagementEvent)
                        .where(
                                eventManagementEvent.endDate,
                                isGreaterThanOrEqualTo(DateUtils.addYears(new Date(), -years)))
                        .orderBy(
                                eventManagementEvent.startDate,
                                eventManagementEvent.endDate,
                                eventManagementEvent.name)
                        .build()
                        .render(RenderingStrategies.MYBATIS3);
        List<EventManagementEvent> list = mapper.selectMany(selectStatement);
        return list.stream()
                .map(
                        e -> {
                            EventVo vo = new EventVo();
                            BeanUtils.copyProperties(e, vo);
                            return vo;
                        })
                .collect(Collectors.toList());
    }

    public List<JoinEventVo> fetchJoiningEventsByTEID(int teId) {
        JoinEventMapper mapper = sqlSession.getMapper(JoinEventMapper.class);
        List<JoinEventVo> list =
                mapper.select(s -> s.where(JoinEventDynamicSqlSupport.TEID, isEqualTo(teId)))
                        .stream()
                        .map(
                                e -> {
                                    JoinEventVo vo = new JoinEventVo();
                                    BeanUtils.copyProperties(e, vo);
                                    GenericCodeVo reason =
                                            fetchGenericCodesOfJoinEventReason().stream()
                                                    .filter(code -> code.getCodeValue().equals(e.getJoinReasonCode()))
                                                    .findFirst()
                                                    .orElse(null);
                                    if (reason != null) {
                                        vo.setJoinReasonText(reason.getDescription());
                                    }
                                    return vo;
                                })
                        .collect(Collectors.toList());

        List<JoinEventVo> result = new ArrayList<>();
        result.add(list.stream().filter(je -> je.getTravelPlan() == 1).findFirst().orElse(null));
        result.add(list.stream().filter(je -> je.getTravelPlan() == 2).findFirst().orElse(null));
        result.add(list.stream().filter(je -> je.getTravelPlan() == 3).findFirst().orElse(null));
        return result;
    }

    @Cacheable("staffTitle")
    public TitleVo fetchTitleById(@NonNull String id) {
        TitleMapper mapper = sqlSession.getMapper(TitleMapper.class);
        Title title = mapper.selectByPrimaryKey(id).orElse(null);
        if (title != null) {
            TitleVo vo = new TitleVo();
            BeanUtils.copyProperties(title, vo);
            return vo;
        }
        return null;
    }

    @Cacheable("department")
    public DepartmentVo fetchDepartmentById(String id) {
        DepartmentMapper mapper = sqlSession.getMapper(DepartmentMapper.class);
        Department dept = mapper.selectByPrimaryKey(id).orElse(null);
        if (dept != null) {
            DepartmentVo vo = new DepartmentVo();
            BeanUtils.copyProperties(dept, vo);
            return vo;
        }
        return null;
    }

    @Cacheable("currentUser")
    @Override
    public CurrentUserVo fetchCurrentUserByLogin(String login) {
        StaffInfoVo si = fetchStaffInfoByLogin(login);
        if (si != null) {
            CurrentUserVo vo = new CurrentUserVo();
            BeanUtils.copyProperties(si, vo);
            vo.setGroups(fetchGroupsByLogin(login));
            return vo;
        }
        return null;
    }

    @Cacheable("groups")
    @Override
    public List<GroupVo> fetchGroupsByLogin(String login) {
        GroupMapper mapper = sqlSession.getMapper(GroupMapper.class);
        return mapper.select(s -> s.leftJoin(staffGroup)
                        .on(GroupDynamicSqlSupport.ID, equalTo(StaffGroupDynamicSqlSupport.groupID))
                        .where(StaffGroupDynamicSqlSupport.loginName, isEqualTo(login))
                        .and(GroupDynamicSqlSupport.ID, isNotNull())).stream()
                .map(
                        g -> {
                            GroupVo vo = new GroupVo();
                            BeanUtils.copyProperties(g, vo);
                            return vo;
                        })
                .collect(Collectors.toList());
    }

    @Cacheable("staffsByPartialMatch")
    @Override
    public List<StaffInfoVo> fetchPeopleByPartialMatch(String login, String search) {
        StaffInfoMapper mapper = sqlSession.getMapper(StaffInfoMapper.class);
        return mapper.selectStaffs(
                select(
                        staffInfo.loginName.as("loginName"),
                        staffInfo.staffNameFirst.as("staffNameFirst"),
                        staffInfo.staffNameLast.as("staffNameLast"),
                        staffInfo.staffNickname.as("staffNickname"),
                        staffInfo.staffNameChinese.as("staffNameChinese"),
                        staffInfo.manNo.as("manNo"),
                        staffInfo.dateJoined.as("dateJoined"),
                        staffInfo.dateQuit.as("dateQuit"),
                        staffInfo.sex.as("sex"),
                        staffInfo.nationality.as("nationality"),
                        staffInfo.grade.as("grade"),
                        staffInfo.leaveEntitled.as("leaveEntitled"),
                        staffInfo.leaveBalance.as("leaveBalance"),
                        staffInfo.lastYrBalance.as("lastYrBalance"),
                        staffInfo.floaterleave.as("floaterleave"),
                        staffInfo.email.as("email"),
                        staffInfo.subRegionID.as("subRegionID"),
                        staffInfo.isStaff.as("isStaff"),
                        staffInfo.payCurr.as("payCurr"),
                        staffInfo.staffNo.as("staffNo"),
                        staffInfo.nonRegular.as("nonRegular"),
                        staffInfo.company.as("company"),
                        companyEntity.coName.as("companyText"),
                        staffInfo.department.as("department"),
                        department.deptname.as("departmentText"),
                        staffInfo.officeLocation.as("officeLocation"),
                        country.countryName.as("officeLocationText"),
                        staffInfo.title.as("title"),
                        title.titleName.as("titleText"),
                        staffInfo.position.as("position"))
                        .from(staffInfo)
                        .leftJoin(companyEntity)
                        .on(staffInfo.company, equalTo(companyEntity.coCode))
                        .leftJoin(department)
                        .on(staffInfo.department, equalTo(department.ID))
                        .leftJoin(country)
                        .on(staffInfo.officeLocation, equalTo(country.ID))
                        .leftJoin(title)
                        .on(staffInfo.title, equalTo(TitleDynamicSqlSupport.ID))
                        .where()
                        .and(
                                StaffInfoDynamicSqlSupport.dateQuit,
                                isNull(),
                                or(StaffInfoDynamicSqlSupport.dateQuit, isGreaterThan(new Date())))
                        .build()
                        .render(RenderingStrategies.MYBATIS3));
    }

    @Cacheable("reportingLevelsByStaffRegionId")
    @Override
    public List<ReportingLevelVo> fetchReportingLevelsByRegionID(String login, String regionId) {
        ReportingLevelMapper mapper = sqlSession.getMapper(ReportingLevelMapper.class);
        return mapper.select(s -> s
                        .where(ReportingLevelDynamicSqlSupport.staffRegionID, isEqualTo(regionId)))
                .stream()
                .map(
                        r -> {
                            ReportingLevelVo vo = new ReportingLevelVo();
                            BeanUtils.copyProperties(r, vo);
                            return vo;
                        })
                .collect(Collectors.toList());
    }

    @Cacheable("reportingLevelsByStaffRegionType")
    @Override
    public List<ReportingLevelVo> fetchReportingLevelsByStaffRegionType(String login, String type) {
        ReportingLevelMapper mapper = sqlSession.getMapper(ReportingLevelMapper.class);
        return mapper.select(s -> s
                        .where(
                                reportingLevel.staffRegionID,
                                isIn(
                                        fetchSubStaffRegionsByParentRegionIds(
                                                fetchStaffRegionsByType(type).stream()
                                                        .map(StaffRegionVo::getID)
                                                        .collect(Collectors.toList()))
                                                .stream()
                                                .map(StaffRegionVo::getID)
                                                .collect(Collectors.toList())))
                ).stream()
                .map(
                        r -> {
                            ReportingLevelVo vo = new ReportingLevelVo();
                            BeanUtils.copyProperties(r, vo);
                            return vo;
                        })
                .collect(Collectors.toList());
    }
    //added by JM
    public void validateReason(String login, TravelAndEntertainmentVo te) throws Exception {
                                    
            if (te != null && te.getTravelPlans() != null && !te.getTravelPlans().isEmpty()) {
                log.debug("testlogJM getTravelPlans found");
 
                 if (te.getTravelPlans().get(0).getReason() != null && te.getTravelPlans().get(0).getReason().length() > 80 && !te.getTravelPlans().get(0).getReason().isEmpty()) {
                        throw new AppException(String.format("Error 'Reason For Travel' for destination 1  is too long, Please shorten it around 80 characters "));
                 }
                 if( te.getTravelPlans().size() > 1){
                    if (te.getTravelPlans().get(1).getReason() != null && te.getTravelPlans().get(1).getReason().length() > 80 && !te.getTravelPlans().get(1).getReason().isEmpty()) {
                            throw new AppException(String.format("Error 'Reason For Travel' for destination 2 is too long, Please shorten it around 80 characters "));
                    }
                 }
                 if( te.getTravelPlans().size() > 2){
                    if (te.getTravelPlans().get(2).getReason() != null && te.getTravelPlans().get(2).getReason().length() > 80 && !te.getTravelPlans().get(2).getReason().isEmpty()) {
                            throw new AppException(String.format("Error 'Reason For Travel' for destination 3 is too long, Please shorten it around 80 characters "));
                    }
                 }

            }        
        
    }

    public void validateJoinEvents(String login, TravelAndEntertainmentVo te) throws Exception {
        for (JoinEventVo joinEventVo : te.getJoinEvents()) {
            if (joinEventVo != null
                    && joinEventVo.getEventID() != null
                    && joinEventVo.getJoinReasonCode() != null) {

                JoinEventMapper mapper = sqlSession.getMapper(JoinEventMapper.class);
                List<JoinEvent> list =
                        mapper
                                .select(s -> s
                                        .where(joinEvent.eventID, isEqualTo(joinEventVo.getEventID()))
                                        .and(joinEvent.createBy, isEqualTo(te.getRequester()))

                                );
                List<RelatedTravelAndEntertainmentVo> related = new ArrayList();
                if (te.getID() != null) {
                    related = fetchRelatedTE(login, te.getID());
                } else if (te.getMasterOT() != null) {
                    related = fetchRelatedTE(login, te.getMasterOT());
                }
                for (JoinEvent e : list) {
                    if (related.stream()
                            .map(r -> r.getId())
                            .collect(Collectors.toList())
                            .contains(e.getEventID())) {
                        // this event is being used in related TEs, which is ok
                        continue;
                    } else if (te.getID() != null && te.getID().equals(e.getTEID())) {
                        // this is updating the TE itself
                        continue;
                    } else if (te.getMasterOT() != null && te.getMasterOT().equals(e.getTEID())) {
                        continue;
                    } else {
                        throw new AppException(
                                String.format("Error to save T&E. The selected event is already being used in TE%06d", e.getTEID()));
                    }
                }
            }
        }
    }

    @Override
    @Transactional
    public TravelAndEntertainmentVo createTE(String login, TravelAndEntertainmentVo te)
            throws Exception {
        log.debug("creating new TE by user {} with payload {}", login, te);
                //update by jm
        validateReason(login, te);
        validateJoinEvents(login, te);
        OverseaTravel ot = convertTravelAndEntertainmentVoToOverseaTravel(login, te);

        if (!StringUtils.isAllBlank(te.getTravelFareJust(), te.getHotelJust(), te.getAddTptJust())) {
            ot.setGroupApproval(true);
        } else {
            ot.setGroupApproval(false);
        }

        log.debug("new TE converted to OverseaTravel {}", ot);
        if (getOverseaTravelMapper().insert(ot) > 0) {
            // created corresponding records in tblTEJoinEvent
            int idx = 0;
            for (JoinEventVo joinEventVo : te.getJoinEvents()) {
                if (joinEventVo != null
                        && (joinEventVo.getEventID() != null || joinEventVo.getEventName() != null)
                        && joinEventVo.getJoinReasonCode() != null) {
                    createJoinEventForTEId(
                            login,
                            joinEventVo.getEventID(),
                            joinEventVo.getEventName(),
                            joinEventVo.getJoinReasonCode(),
                            joinEventVo.getJoinReasonText(),
                            ot.getID(),
                            idx + 1);
                }
                idx++;
            }
            ot.setOTRefNo(String.format("TE%06d", ot.getID()));

            createTEJustifications(login, ot.getID(), te.getTravelFareJust(), te.getHotelJust(), te.getAddTptJust());

            createActionEventLog(login, ot.getID(), "Saved");
            createStatusEventLog(login, ot.getID(), "Saved");

            if (getOverseaTravelMapper().updateByPrimaryKey(ot) > 0) {
                return convertOverseaTravelToTravelAndEntertainmentVo(login, ot);
            }
        }
        return null;
    }

    @Override
    @Transactional
    public TravelAndEntertainmentVo updateTE(
            String login, Integer id, TravelAndEntertainmentVo travel) throws Exception {
        log.debug("updateTE, travel={}", travel);
        preUpdateTE(login, id, travel, TE_ACTION_UPDATE);
        //update by jm
        validateReason(login, travel);
        validateJoinEvents(login, travel);
        OverseaTravel update = convertTravelAndEntertainmentVoToOverseaTravel(login, travel);
        if (update != null) {
            // the following fields should not be updated
            update.setCreatedBy(null);
            update.setReqDate(null);
            update.setOTRefNo(null);
            update.setMasterOT(null);
            update.setFormStatus(null);
            update.setDate1(DEFAULT_DATE_TIME_STR);
            update.setDate2(DEFAULT_DATE_TIME_STR);
            update.setDate3(DEFAULT_DATE_TIME_STR);
            update.setDate4(DEFAULT_DATE_TIME_STR);
            update.setDate5(DEFAULT_DATE_TIME_STR);
            update.setDate6(DEFAULT_DATE_TIME_STR);
            update.setStatus1(SQL_EMPTY_APPROVER);
            update.setStatus2(SQL_EMPTY_APPROVER);
            update.setStatus3(SQL_EMPTY_APPROVER);
            update.setStatus4(SQL_EMPTY_APPROVER);
            update.setStatus5(SQL_EMPTY_APPROVER);
            update.setStatus6(SQL_EMPTY_APPROVER);

            if (!StringUtils.isAllBlank(travel.getTravelFareJust(), travel.getHotelJust(), travel.getAddTptJust())) {
                update.setGroupApproval(true);
            } else {
                update.setGroupApproval(false);
            }

            updateTEJustification(login, travel.getID(), travel.getTravelFareJust(), travel.getHotelJust(), travel.getAddTptJust());
            log.debug("{}", update);
            if (getOverseaTravelMapper().updateByPrimaryKeySelective(update) == 1) {
                // delete existing records in tblTEJoinEvent of this TE ID
                deleteJoinEventsForTEId(login, update.getID());

                // create corresponding records in tblTEJoinEvent
                int idx = 0;
                for (JoinEventVo joinEventVo : travel.getJoinEvents()) {
                    if (joinEventVo != null
                            && (joinEventVo.getEventID() != null || joinEventVo.getEventName() != null)
                            && joinEventVo.getJoinReasonCode() != null) {
                        createJoinEventForTEId(
                                login,
                                joinEventVo.getEventID(),
                                joinEventVo.getEventName(),
                                joinEventVo.getJoinReasonCode(),
                                joinEventVo.getJoinReasonText(),
                                id,
                                idx + 1);
                    }
                    idx++;
                }

                return convertOverseaTravelToTravelAndEntertainmentVo(
                        login, getOverseaTravelMapper().selectByPrimaryKey(update.getID()).orElse(null));
            }
        }
        return null;
    }

    @Override
    @Transactional
    public TravelAndEntertainmentVo submitTE(String login, Integer id, TravelAndEntertainmentVo te)
            throws Exception {
        OverseaTravel ot = preUpdateTE(login, id, te, TE_ACTION_SUBMIT);
        if (ot.getFormStatus() == null || !ot.getFormStatus().equalsIgnoreCase(STATUS_SAVED)) {
            String msg =
                    String.format("TE id %d status %s could not be submitted", id, ot.getFormStatus());
            log.error(msg);
            throw new AppException(msg);
        }

        if (te != null) {
            if (te.getID() == null && id == null) {
                te = createTE(login, te);
            } else {
                te = updateTE(login, id, te);
            }
            ot = convertTravelAndEntertainmentVoToOverseaTravel(login, te);
        }
        if (ot.getNoOfApprover() > 0) {
            if (ot.getApprover1() != null && !ot.getApprover1().isEmpty()) {
                ot.setStatus1(STATUS_AWAITING_APPROVAL);
            }
            if (ot.getApprover2() != null && !ot.getApprover2().isEmpty()) {
                ot.setStatus2(STATUS_AWAITING_APPROVAL);
            }
            if (ot.getApprover3() != null && !ot.getApprover3().isEmpty()) {
                ot.setStatus3(STATUS_AWAITING_APPROVAL);
            }
        } else {
            if (ot.getCEO() != null && !ot.getCEO().isEmpty()) {
                ot.setStatus6(STATUS_AWAITING_APPROVAL);
            }
        }

        ot.setFormStatus(STATUS_AWAITING_APPROVAL);
        ot.setReqDate(new Date());

        if (getOverseaTravelMapper().updateByPrimaryKeySelective(ot) == 1) {
            TravelAndEntertainmentVo newTE = convertOverseaTravelToTravelAndEntertainmentVo(login, ot);

            if (newTE.getApprovers().isEmpty()) {
                notificationService.notifyApprover(
                        fetchCurrentUserByLogin(login),
                        newTE,
                        newTE.getCeoApproverVo(),
                        fetchGenericCodesOfApprovalStatusByCodeValue(STATUS_AWAITING_APPROVAL));
            } else {
                notificationService.notifyApprovers(
                        fetchCurrentUserByLogin(login),
                        newTE,
                        newTE.getApprovers(),
                        fetchGenericCodesOfApprovalStatusByCodeValue(STATUS_AWAITING_APPROVAL));
            }

            notificationService.notifyRequesterForStatusChange(
                    fetchCurrentUserByLogin(login),
                    fetchCurrentUserByLogin(newTE.getRequester()),
                    newTE,
                    "Submitted");


            createActionEventLog(login, ot.getID(), "Submitted");
            createStatusEventLog(login, ot.getID(), "Awaiting for Approval");

            return newTE;
        } else {
            throw new Exception("failed to update backend record");
        }
    }

    @Override
    @Transactional
    public TravelAndEntertainmentVo cancelTE(String login, Integer id)
            throws NotFoundException, UnauthorizedException {
        OverseaTravel ot = preUpdateTE(login, id, null, TE_ACTION_CANCEL);

        if (ot.getFormStatus() == null || ot.getFormStatus().equalsIgnoreCase(STATUS_APPROVED)) {
            log.error("TE id {} status {} could not be cancelled", id, ot.getFormStatus());
        }

        ot.setFormStatus(STATUS_CANCELLED);
        if (approveOverseaTravelMapper.updateByPrimaryKeySelective(ot) == 1) {
            TravelAndEntertainmentVo newTE = convertOverseaTravelToTravelAndEntertainmentVo(login, ot);
            notificationService.notifyRequesterForStatusChange(
                    fetchCurrentUserByLogin(login),
                    fetchCurrentUserByLogin(newTE.getRequester()),
                    newTE,
                    "Cancelled");

            createActionEventLog(login, ot.getID(), "Cancelled");
            createStatusEventLog(login, ot.getID(), "Cancelled");

            return newTE;
        }
        return null;
    }

    @Override
    @Transactional
    public TravelAndEntertainmentVo approveTE(String login, Integer id)
            throws NotFoundException, UnauthorizedException {
        if (login == null || login.isEmpty()) {
            throw new UnauthorizedException("unauthorized");
        }
        if (id == null || id <= 0) {
            throw new NotFoundException("not found");
        }
        OverseaTravel ot = getOverseaTravelMapper().selectByPrimaryKey(id).orElse(null);
        if (ot == null) {
            throw new NotFoundException("not found");
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(Constant.ACTION_TIME_DATE_PATTERN);

        if (!isStatusNull(ot.getFormStatus())
                && Arrays.asList(STATUS_AWAITING_APPROVAL, STATUS_ON_HOLD, STATUS_AWAITING_GROUP_APPROVAL).indexOf(ot.getFormStatus())
                < 0) {
            throw new UnauthorizedException(
                    String.format("This action is not allowed for form status %s . ", ot.getFormStatus()));
        }

        Boolean isPrereleaseUser = isPrereleaseUser(login);

        int index = getPendingApproversFromOverseaTravel(ot).indexOf(login);
        if (index >= 0) {
            switch (index) {
                case 0:
                    ot.setStatus1(STATUS_APPROVED);
                    ot.setDate1(LocalDateTime.now().format(formatter));
                    break;
                case 1:
                    ot.setStatus2(STATUS_APPROVED);
                    ot.setDate2(LocalDateTime.now().format(formatter));
                    break;
                case 2:
                    ot.setStatus3(STATUS_APPROVED);
                    ot.setDate3(LocalDateTime.now().format(formatter));
                    break;
            }
            String sales = getSalesApproverFromOverseaTravel(ot);
            if (sales != null && sales.equals(login)) {
                ot.setStatus4(STATUS_APPROVED);
                ot.setDate4(LocalDateTime.now().format(formatter));
            }
            String bucfo = getBUCFOApproverFromOverseaTravel(ot);
            if (bucfo != null && bucfo.equals(login)) {
                ot.setStatus5(STATUS_APPROVED);
                ot.setDate5(LocalDateTime.now().format(formatter));
            }
            String ceo = getCEOApproverFromOverseaTravel(ot);
            if (ceo != null && ceo.equals(login)) {
                ot.setStatus6(STATUS_APPROVED);
                ot.setDate6(LocalDateTime.now().format(formatter));
            }
        } else {
            String sales = getPendingSalesApproverFromOverseaTravel(ot);
            if (sales != null && sales.equals(login)) {
                ot.setStatus4(STATUS_APPROVED);
                ot.setDate4(LocalDateTime.now().format(formatter));

                String bucfo = getBUCFOApproverFromOverseaTravel(ot);
                if (bucfo != null && bucfo.equals(login)) {
                    ot.setStatus5(STATUS_APPROVED);
                    ot.setDate5(LocalDateTime.now().format(formatter));
                }
                String ceo = getCEOApproverFromOverseaTravel(ot);
                if (ceo != null && ceo.equals(login)) {
                    ot.setStatus6(STATUS_APPROVED);
                    ot.setDate6(LocalDateTime.now().format(formatter));
                }
            } else {
                String bucfo = getPendingBUCFOApproverFromOverseaTravel(ot);
                if (bucfo != null && bucfo.equals(login)) {
                    ot.setStatus5(STATUS_APPROVED);
                    ot.setDate5(LocalDateTime.now().format(formatter));

                    String ceo = getCEOApproverFromOverseaTravel(ot);
                    if (ceo != null && ceo.equals(login)) {
                        ot.setStatus6(STATUS_APPROVED);
                        ot.setDate6(LocalDateTime.now().format(formatter));
                    }
                } else {
                    String ceo = getPendingCEOApproverFromOverseaTravel(ot);
                    if (ceo != null && ceo.equals(login)) {
                        ot.setStatus6(STATUS_APPROVED);
                        ot.setDate6(LocalDateTime.now().format(formatter));
                    } else if (isPrereleaseUser && isPendingGroupApprovalFromOverseaTravel(ot)) {
                        if (fetchGroupsByLogin(login).stream()
                                .anyMatch(g -> StringUtils.equals(g.getID(), USER_GROUP_ID_TEGA))) {
                            ot.setGroupAppr(login);
                            ot.setGroupApprStatus(STATUS_APPROVED);
                            ot.setGroupApprDate(Calendar.getInstance().getTime());
                        } else {
                            throw new UnauthorizedException("not pending on your approval");
                        }
                    } else {
                        throw new UnauthorizedException("not pending on your approval");
                    }
                }
            }
        }

        log.debug("{}", ot);
        log.debug("areApproversApproved=" + areApproversApproved(ot));
        log.debug("isSalesApproved=" + isSalesApproved(ot));
        log.debug("isCEOApproved=" + isCEOApproved(ot));
        log.debug("isGroupApprovedOrNotRequired=" + isGroupApprovedOrNotRequired(ot));

        if (areApproversApproved(ot) && isSalesApproved(ot) && isCEOApproved(ot)
                && isGroupApprovedOrNotRequired(ot)) {
            String oldStatus = ot.getFormStatus();
            // fully approved
            ot.setFormStatus(STATUS_APPROVED);
            if (approveOverseaTravelMapper.updateByPrimaryKeySelective(ot) == 1) {
                // send notification to requester

                TravelAndEntertainmentVo te = convertOverseaTravelToTravelAndEntertainmentVo(login, ot);
                createBR(login, te);

                if (StringUtils.equalsIgnoreCase(oldStatus, STATUS_AWAITING_GROUP_APPROVAL)) {
                    notificationService.notifyRequesterForGroupApprovalStatusChange(
                            fetchCurrentUserByLogin(login),
                            fetchCurrentUserByLogin(te.getRequester()),
                            te,
                            "Approved");
                } else {
                    notificationService.notifyRequesterForStatusChange(
                            fetchCurrentUserByLogin(login),
                            fetchCurrentUserByLogin(te.getRequester()),
                            te,
                            "Approved");
                }

                createActionEventLog(login, ot.getID(), "Approved");
                createStatusEventLog(login, ot.getID(), "Approved");

                return te;
            }
        } else if (areApproversApproved(ot) && isSalesApproved(ot) && isCEOApproved(ot) && !isGroupApprovedOrNotRequired(ot)) {
            if (isPrereleaseUser && ot.getGroupApproval() != null && ot.getGroupApproval()) {
                ot.setFormStatus(STATUS_AWAITING_GROUP_APPROVAL);
                ot.setGroupApprStatus(STATUS_AWAITING_APPROVAL);

                if (approveOverseaTravelMapper.updateByPrimaryKeySelective(ot) == 1) {
                    TravelAndEntertainmentVo te = convertOverseaTravelToTravelAndEntertainmentVo(login, ot);
                    CurrentUserVo currentUserVo = fetchCurrentUserByLogin(login);
                    notificationService.notifyGroupApproval(currentUserVo, te);
                    notificationService.notifyApprovers(
                            currentUserVo,
                            te,
                            fetchGroupApprovers(),
                            fetchGenericCodesOfApprovalStatusByCodeValue(STATUS_AWAITING_GROUP_APPROVAL));
                    notificationService.notifyRequesterForStatusChange(fetchCurrentUserByLogin(login), fetchCurrentUserByLogin(te.getRequester()), te, "Approved");

                    createActionEventLog(login, ot.getID(), "Approved");
                    createStatusEventLog(login, ot.getID(), "Awaiting for Group Approval");

                    return te;
                }
            } else {
                ot.setFormStatus(STATUS_APPROVED);
                if (approveOverseaTravelMapper.updateByPrimaryKeySelective(ot) == 1) {

                    TravelAndEntertainmentVo te = convertOverseaTravelToTravelAndEntertainmentVo(login, ot);
                    createBR(login, te);
                    notificationService.notifyRequesterForStatusChange(
                            fetchCurrentUserByLogin(login),
                            fetchCurrentUserByLogin(te.getRequester()),
                            te,
                            "Approved");

                    createActionEventLog(login, ot.getID(), "Approved");
                    createStatusEventLog(login, ot.getID(), "Approved");

                    return te;
                }
            }
        } else if (areApproversApproved(ot) && isSalesApproved(ot) && !isCEOApproved(ot)) {
            // pending on CEO
            if (!isApproverNull(ot.getBUCFO())) {
                ot.setStatus5(STATUS_AWAITING_APPROVAL);
            } else if (!isApproverNull(ot.getCEO())) {
                ot.setStatus6(STATUS_AWAITING_APPROVAL);
            }
            ot.setFormStatus(STATUS_AWAITING_APPROVAL);
            if (approveOverseaTravelMapper.updateByPrimaryKeySelective(ot) == 1) {
                TravelAndEntertainmentVo te = convertOverseaTravelToTravelAndEntertainmentVo(login, ot);
                notificationService.notifyApprover(
                        fetchCurrentUserByLogin(login),
                        te,
                        fetchCEOApprover(login),
                        fetchGenericCodesOfApprovalStatusByCodeValue(STATUS_AWAITING_APPROVAL));
                notificationService.notifyRequesterForStatusChange(
                        fetchCurrentUserByLogin(login),
                        fetchCurrentUserByLogin(te.getRequester()),
                        te,
                        "Approved");

                createActionEventLog(login, ot.getID(), "Approved");

                return te;
            }
        } else if (areApproversApproved(ot) && !isSalesApproved(ot)) {
            // pending on sales
            ot.setStatus4(STATUS_AWAITING_APPROVAL);
            ot.setFormStatus(STATUS_AWAITING_APPROVAL);
            if (approveOverseaTravelMapper.updateByPrimaryKeySelective(ot) == 1) {
                TravelAndEntertainmentVo te = convertOverseaTravelToTravelAndEntertainmentVo(login, ot);
                notificationService.notifyApprover(
                        fetchCurrentUserByLogin(login),
                        te,
                        te.getSalesApproverVo(),
                        fetchGenericCodesOfApprovalStatusByCodeValue(STATUS_AWAITING_APPROVAL));
                notificationService.notifyRequesterForStatusChange(
                        fetchCurrentUserByLogin(login),
                        fetchCurrentUserByLogin(ot.getRequester()),
                        te,
                        "Approved");

                createActionEventLog(login, ot.getID(), "Approved");

                return te;
            }
        } else if (!areApproversApproved(ot)) {
            // pending on one of the approvers
            ot.setFormStatus(STATUS_AWAITING_APPROVAL);
            if (approveOverseaTravelMapper.updateByPrimaryKeySelective(ot) == 1) {
                // send notification to requester
                TravelAndEntertainmentVo te = convertOverseaTravelToTravelAndEntertainmentVo(login, ot);
                notificationService.notifyRequesterForStatusChange(
                        fetchCurrentUserByLogin(login),
                        fetchCurrentUserByLogin(ot.getRequester()),
                        te,
                        "Approved");

                createActionEventLog(login, ot.getID(), "Approved");

                return te;
            }
        } else {
            log.error("unexpected approval status for TE {}", ot);
        }
        return convertOverseaTravelToTravelAndEntertainmentVo(login, ot);
    }

    @Override
    @Transactional
    public TravelAndEntertainmentVo holdTE(String login, Integer id, String reason) throws Exception {
        if (login == null || login.isEmpty()) {
            throw new UnauthorizedException("unauthorized");
        }
        if (id == null || id <= 0) {
            throw new NotFoundException("not found");
        }
        OverseaTravel ot = getOverseaTravelMapper().selectByPrimaryKey(id).orElse(null);
        if (ot == null) {
            throw new NotFoundException("not found");
        }

        if (!isStatusNull(ot.getFormStatus())
                && Arrays.asList(STATUS_AWAITING_APPROVAL, STATUS_ON_HOLD).indexOf(ot.getFormStatus())
                < 0) {
            throw new UnauthorizedException(
                    String.format("This action is not allowed for form status %s .", ot.getFormStatus()));
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(Constant.ACTION_TIME_DATE_PATTERN);

        if (ot.getApprover1() != null && ot.getApprover1().equals(login)) {
            if (ot.getStatus1().equals(STATUS_AWAITING_APPROVAL)) {
                ot.setStatus1(STATUS_ON_HOLD);
                ot.setDate1(LocalDateTime.now().format(formatter));

                if (ot.getSalesApprover() != null && ot.getSalesApprover().equals(login)) {
                    ot.setStatus4(STATUS_ON_HOLD);
                    ot.setDate4(LocalDateTime.now().format(formatter));
                }
            }
        } else if (ot.getApprover2() != null && ot.getApprover2().equals(login)) {
            if (ot.getStatus2().equals(STATUS_AWAITING_APPROVAL)) {
                ot.setStatus2(STATUS_ON_HOLD);
                ot.setDate2(LocalDateTime.now().format(formatter));

                if (ot.getSalesApprover() != null && ot.getSalesApprover().equals(login)) {
                    ot.setStatus4(STATUS_ON_HOLD);
                    ot.setDate4(LocalDateTime.now().format(formatter));
                }
            }
        } else if (ot.getApprover3() != null && ot.getApprover3().equals(login)) {
            if (ot.getStatus3().equals(STATUS_AWAITING_APPROVAL)) {
                ot.setStatus3(STATUS_ON_HOLD);
                ot.setDate3(LocalDateTime.now().format(formatter));

                if (ot.getSalesApprover() != null && ot.getSalesApprover().equals(login)) {
                    ot.setStatus4(STATUS_ON_HOLD);
                    ot.setDate4(LocalDateTime.now().format(formatter));
                }
            }
        } else if (ot.getSalesApprover() != null && ot.getSalesApprover().equals(login)) {
            if (ot.getStatus4().equals(STATUS_AWAITING_APPROVAL)) {
                ot.setStatus4(STATUS_ON_HOLD);
                ot.setDate4(LocalDateTime.now().format(formatter));
            }
        } else if (ot.getBUCFO() != null && ot.getBUCFO().equals(login)) {
            if (ot.getStatus5().equals(STATUS_AWAITING_APPROVAL)) {
                ot.setStatus5(STATUS_ON_HOLD);
                ot.setDate5(LocalDateTime.now().format(formatter));
            }
        } else if (ot.getCEO() != null && ot.getCEO().equals(login)) {
            if (ot.getStatus6().equals(STATUS_AWAITING_APPROVAL)) {
                ot.setStatus6(STATUS_ON_HOLD);
                ot.setDate5(LocalDateTime.now().format(formatter));
            }
        } else {
            throw new UnauthorizedException("not pending on your action");
        }

        ot.setFormStatus(STATUS_ON_HOLD);
        ot.setHoldReason(reason);
        if (approveOverseaTravelMapper.updateByPrimaryKeySelective(ot) == 1) {
            TravelAndEntertainmentVo te = convertOverseaTravelToTravelAndEntertainmentVo(login, ot);
            notificationService.notifyRequesterForStatusChange(
                    fetchCurrentUserByLogin(login),
                    fetchCurrentUserByLogin(ot.getRequester()),
                    te,
                    "On Hold");

            createActionEventLog(login, ot.getID(), "On Hold");
            createHoldReasonEventLog(login, ot.getID(), reason);
            createStatusEventLog(login, ot.getID(), "On Hold");

            return te;
        } else {
            throw new Exception("failed to hold TE");
        }
    }

    @Override
    @Transactional
    public TravelAndEntertainmentVo denyTE(String login, Integer id) throws Exception {
        if (login == null || login.isEmpty()) {
            throw new UnauthorizedException("unauthorized");
        }
        if (id == null || id <= 0) {
            throw new NotFoundException("not found");
        }
        OverseaTravel ot = getOverseaTravelMapper().selectByPrimaryKey(id).orElse(null);
        if (ot == null) {
            throw new NotFoundException("not found");
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(Constant.ACTION_TIME_DATE_PATTERN);
        if (ot.getApprover1() != null && ot.getApprover1().equals(login)) {
            if (ot.getFormStatus().equals(STATUS_AWAITING_APPROVAL)
                    && ot.getStatus1().equals(STATUS_AWAITING_APPROVAL)
                    || ot.getFormStatus().equals(STATUS_ON_HOLD) && ot.getStatus1().equals(STATUS_ON_HOLD)) {
                ot.setStatus1(STATUS_DENIED);
                ot.setDate1(LocalDateTime.now().format(formatter));

                if (ot.getSalesApprover() != null && ot.getSalesApprover().equals(login)) {
                    ot.setStatus4(STATUS_DENIED);
                    ot.setDate4(LocalDateTime.now().format(formatter));
                }
            }
        } else if (ot.getApprover2() != null && ot.getApprover2().equals(login)) {
            if (ot.getFormStatus().equals(STATUS_AWAITING_APPROVAL)
                    && ot.getStatus2().equals(STATUS_AWAITING_APPROVAL)
                    || ot.getFormStatus().equals(STATUS_ON_HOLD) && ot.getStatus2().equals(STATUS_ON_HOLD)) {
                ot.setStatus2(STATUS_DENIED);
                ot.setDate2(LocalDateTime.now().format(formatter));

                if (ot.getSalesApprover() != null && ot.getSalesApprover().equals(login)) {
                    ot.setStatus4(STATUS_DENIED);
                    ot.setDate4(LocalDateTime.now().format(formatter));
                }
            }
        } else if (ot.getApprover3() != null && ot.getApprover3().equals(login)) {
            if (ot.getFormStatus().equals(STATUS_AWAITING_APPROVAL)
                    && ot.getStatus3().equals(STATUS_AWAITING_APPROVAL)
                    || ot.getFormStatus().equals(STATUS_ON_HOLD) && ot.getStatus3().equals(STATUS_ON_HOLD)) {
                ot.setStatus3(STATUS_DENIED);
                ot.setDate3(LocalDateTime.now().format(formatter));

                if (ot.getSalesApprover() != null && ot.getSalesApprover().equals(login)) {
                    ot.setStatus4(STATUS_DENIED);
                    ot.setDate4(LocalDateTime.now().format(formatter));
                }
            }
        } else if (ot.getSalesApprover() != null && ot.getSalesApprover().equals(login)) {
            if (ot.getFormStatus().equals(STATUS_AWAITING_APPROVAL)
                    && ot.getStatus4().equals(STATUS_AWAITING_APPROVAL)
                    || ot.getFormStatus().equals(STATUS_ON_HOLD) && ot.getStatus4().equals(STATUS_ON_HOLD)) {
                ot.setStatus4(STATUS_DENIED);
                ot.setDate4(LocalDateTime.now().format(formatter));
            }
        } else if (ot.getBUCFO() != null && ot.getBUCFO().equals(login)) {
            if (ot.getFormStatus().equals(STATUS_AWAITING_APPROVAL)
                    && ot.getStatus5().equals(STATUS_AWAITING_APPROVAL)
                    || ot.getFormStatus().equals(STATUS_ON_HOLD) && ot.getStatus5().equals(STATUS_ON_HOLD)) {
                ot.setStatus5(STATUS_DENIED);
                ot.setDate5(LocalDateTime.now().format(formatter));
            }
        } else if (ot.getCEO() != null && ot.getCEO().equals(login)) {
            if (ot.getFormStatus().equals(STATUS_AWAITING_APPROVAL)
                    && ot.getStatus6().equals(STATUS_AWAITING_APPROVAL)
                    || ot.getFormStatus().equals(STATUS_ON_HOLD) && ot.getStatus6().equals(STATUS_ON_HOLD)) {
                ot.setStatus6(STATUS_DENIED);
                ot.setDate6(LocalDateTime.now().format(formatter));
            }
        } else if (isPrereleaseUser(login) && StringUtils.equals(ot.getFormStatus(), STATUS_AWAITING_GROUP_APPROVAL)
                && isInGroupApprover(login)) { //TODO: refactor after release
            ot.setGroupAppr(login);
            ot.setGroupApprStatus(STATUS_DENIED);
            ot.setGroupApprDate(new Date());
        } else {
            throw new UnauthorizedException("not pending on your approval");
        }
        String oldStatus = ot.getFormStatus();
        ot.setFormStatus(STATUS_DENIED);
        if (approveOverseaTravelMapper.updateByPrimaryKeySelective(ot) == 1) {
            TravelAndEntertainmentVo te = convertOverseaTravelToTravelAndEntertainmentVo(login, ot);

            if (StringUtils.equalsIgnoreCase(oldStatus, STATUS_AWAITING_GROUP_APPROVAL)) {
                notificationService.notifyRequesterForGroupApprovalStatusChange(
                        fetchCurrentUserByLogin(login),
                        fetchCurrentUserByLogin(te.getRequester()),
                        te,
                        "Denied");
            } else {
                notificationService.notifyRequesterForStatusChange(
                        fetchCurrentUserByLogin(login),
                        fetchCurrentUserByLogin(te.getRequester()),
                        te,
                        "Denied");
            }

            createActionEventLog(login, ot.getID(), "Denied");
            createStatusEventLog(login, ot.getID(), "Denied");

            return te;
        } else {
            throw new Exception("failed to deny TE");
        }
    }

    @Override
    public ApproverVo fetchCEOApprover(String login) {
        StaffInfoMapper mapper = sqlSession.getMapper(StaffInfoMapper.class);
        return mapper.select(s -> s.leftJoin(staffGroup)
                        .on(staffInfo.loginName, equalTo(staffGroup.loginName))
                        .where(staffGroup.groupID, isEqualTo(USER_GROUP_ID_CEO))
                        .and(
                                staffInfo.dateQuit,
                                isNull(),
                                or(StaffInfoDynamicSqlSupport.dateQuit, isGreaterThan(new Date())))
                ).stream()
                .map(
                        si -> {
                            ApproverVo vo = new ApproverVo();
                            BeanUtils.copyProperties(si, vo);
                            return vo;
                        })
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<ApproverVo> fetchGroupApprovers() {
        StaffInfoMapper mapper = sqlSession.getMapper(StaffInfoMapper.class);
        return mapper.select(s -> s.leftJoin(staffGroup)
                        .on(staffInfo.loginName, equalTo(staffGroup.loginName))
                        .where(staffGroup.groupID, isEqualTo(USER_GROUP_ID_TEGA))
                        .and(
                                staffInfo.dateQuit,
                                isNull(),
                                or(StaffInfoDynamicSqlSupport.dateQuit, isGreaterThan(new Date())))
                ).stream()
                .map(
                        si -> {
                            ApproverVo vo = new ApproverVo();
                            BeanUtils.copyProperties(si, vo);
                            return vo;
                        })
                .collect(Collectors.toList());
    }

    public List<JoinEventVo> fetchJoinEventsByEventId(int eventId) {
        JoinEventMapper mapper = sqlSession.getMapper(JoinEventMapper.class);
        return mapper.select(s -> s.where(JoinEventDynamicSqlSupport.eventID, isEqualTo(eventId))
                ).stream()
                .map(
                        e -> {
                            JoinEventVo vo = new JoinEventVo();
                            BeanUtils.copyProperties(e, vo);
                            GenericCodeVo reason =
                                    fetchGenericCodesOfJoinEventReason().stream()
                                            .filter(code -> code.getCodeValue().equals(e.getJoinReasonCode()))
                                            .findFirst()
                                            .orElse(null);
                            if (reason != null) {
                                vo.setJoinReasonText(reason.getDescription());
                            }
                            return vo;
                        })
                .collect(Collectors.toList());
    }

    public OverseaTravel convertTravelAndEntertainmentVoToOverseaTravel(
            String login, TravelAndEntertainmentVo travel) {
        if (travel == null) {
            return null;
        }
        CurrentUserVo requesterVo = fetchCurrentUserByLogin(travel.getRequester());
        ApproverVo ceoAppr = fetchCEOApprover(login);

        OverseaTravel ot = new OverseaTravel();
        ot.setCreatedBy(login);
        ot.setID(travel.getID());
        ot.setOTRefNo(
                travel.getOTRefNo() != null
                        ? travel.getOTRefNo()
                        : travel.getID() != null ? String.format("TE%06d", travel.getID()) : null);
        ot.setMasterOT(travel.getMasterOT());
        ot.setRequester(travel.getRequester());
        ot.setReqDate(new Date());
        ot.setPosition(
                travel.getPosition() != null
                        ? travel.getPosition()
                        : travel.getRequesterVo() != null && travel.getRequesterVo().getTitle() != null
                        ? travel.getRequesterVo().getTitle()
                        : "");
        ot.setDepartment(
                travel.getDepartment() != null
                        ? travel.getDepartment()
                        : travel.getRequesterVo() != null && travel.getRequesterVo().getDepartment() != null
                        ? travel.getRequesterVo().getDepartment()
                        : "");
        ot.setLocalCcy(travel.getLocalCcy());
        ot.setTravelClass(travel.getTravelClass());
        ot.setBalance(
                BigDecimal.valueOf(
                        travel.getTravelPlans().stream()
                                .reduce(
                                        0f,
                                        (total, p) -> total + (p.getTotalCost() != null ? p.getTotalCost() : 0f),
                                        Float::sum)));
        ot.setFormStatus(STATUS_SAVED);
        ot.setJoinEvent(
                (travel.getJoinEvent() != null && travel.getJoinEvent())
                        || travel.getTravelPlans().stream()
                        .filter(
                                plan -> {
                                    return plan.getEvent() != null
                                            && plan.getEvent().getEventID() != null
                                            && plan.getEvent().getEventID() > 0;
                                })
                        .count()
                        > 0);
        ot.setAddRemark(travel.getAddRemark() != null ? Utils.filterNonLatinChars(travel.getAddRemark()).getBytes() : "".getBytes());
        ot.setOthrExpDesc(
                travel.getOthrExpDesc() != null ? Utils.filterNonLatinChars(travel.getOthrExpDesc()).getBytes() : "".getBytes());
        ot.setCoverDuty(travel.getCoverDuty());

        ot.setApprover1("");
        ot.setApprover2("");
        ot.setApprover3("");

        Short noOfApprover = 0;

        if (travel.getApprovers().size() > 0
                && travel.getApprovers().get(0) != null
                && travel.getApprovers().get(0).getLoginName() != null) {
            ot.setApprover1(travel.getApprovers().get(0).getLoginName());
            noOfApprover++;
        }
        if (travel.getApprovers().size() > 1
                && travel.getApprovers().get(1) != null
                && travel.getApprovers().get(1).getLoginName() != null) {
            ot.setApprover2(travel.getApprovers().get(1).getLoginName());
            noOfApprover++;
        }
        if (travel.getApprovers().size() > 2
                && travel.getApprovers().get(2) != null
                && travel.getApprovers().get(2).getLoginName() != null) {
            ot.setApprover3(travel.getApprovers().get(2).getLoginName());
            noOfApprover++;
        }
        ot.setNoOfApprover(noOfApprover);
        // set default values
        ot.setDate1(DEFAULT_DATE_TIME_STR);
        ot.setDate2(DEFAULT_DATE_TIME_STR);
        ot.setDate3(DEFAULT_DATE_TIME_STR);
        ot.setDate4(DEFAULT_DATE_TIME_STR);
        ot.setDate5(DEFAULT_DATE_TIME_STR);
        ot.setDate6(DEFAULT_DATE_TIME_STR);
        ot.setStatus1(SQL_EMPTY_APPROVER);
        ot.setStatus2(SQL_EMPTY_APPROVER);
        ot.setStatus3(SQL_EMPTY_APPROVER);
        ot.setStatus4(SQL_EMPTY_APPROVER);
        ot.setStatus5(SQL_EMPTY_APPROVER);
        ot.setStatus6(SQL_EMPTY_APPROVER);
        ot.setFlight2(BigDecimal.valueOf(0f));
        ot.setHotelCh2(BigDecimal.valueOf(0f));
        ot.setAirFare2(BigDecimal.valueOf(0f));
        ot.setEntertainment2(BigDecimal.valueOf(0f));
        ot.setInlandExp2(BigDecimal.valueOf(0f));
        ot.setRecreatExp2(BigDecimal.valueOf(0f));
        ot.setSelfMealExp2(BigDecimal.valueOf(0f));
        ot.setOtherTrvlExp2(BigDecimal.valueOf(0f));
        ot.setFlight3(BigDecimal.valueOf(0f));
        ot.setHotelCh3(BigDecimal.valueOf(0f));
        ot.setAirFare3(BigDecimal.valueOf(0f));
        ot.setEntertainment3(BigDecimal.valueOf(0f));
        ot.setInlandExp3(BigDecimal.valueOf(0f));
        ot.setRecreatExp3(BigDecimal.valueOf(0f));
        ot.setSelfMealExp3(BigDecimal.valueOf(0f));
        ot.setOtherTrvlExp3(BigDecimal.valueOf(0f));

        ot.setSalesApprover(
                travel.getSalesApproverVo() != null ? travel.getSalesApproverVo().getLoginName() : "");

        if (requesterVo.getGroups().stream().anyMatch(g -> g.getID().contentEquals(Constant.USER_GROUP_ID_SMT))) {
            ot.setBUCFO("");
            ot.setCEO(ceoAppr.getLoginName());
        } else {
            ot.setBUCFO(ceoAppr.getLoginName());
            ot.setCEO("");
        }

        ot.setHoldReason("");
        ot.setProcessedBy("");
        ot.setProcessDate(DEFAULT_DATE_TIME_STR);
        ot.setProcessStatus("");
        ot.setAppr_1st_Esc(0);
        ot.setAppr_n_Esc(0);
        ot.setProc_1st_Esc(0);
        ot.setProc_n_Esc(0);

        ot.setReason1("");
        ot.setReason2("");
        ot.setReason3("");

        // travel plan 1
        ot.setDateFrm1(travel.getTravelPlans().get(0).getFrom());
        ot.setDateTo1(travel.getTravelPlans().get(0).getTo());
        ot.setDest1(travel.getTravelPlans().get(0).getDest());
        ot.setCity1(travel.getTravelPlans().get(0).getCity());
        ot.setFlight1(
                BigDecimal.valueOf(
                        travel.getTravelPlans().get(0).getFlightHour() != null
                                ? travel.getTravelPlans().get(0).getFlightHour()
                                : 0f));
        ot.setReason1(
                travel.getTravelPlans().get(0).getReason() == null
                        ? ""
                        : Utils.filterNonLatinChars(travel.getTravelPlans().get(0).getReason()));
        ot.setContact1(travel.getTravelPlans().get(0).getContact());
        ot.setHotelCh1(
                BigDecimal.valueOf(
                        travel.getTravelPlans().get(0).getHotelAndTax() != null
                                ? travel.getTravelPlans().get(0).getHotelAndTax()
                                : 0f));
        ot.setAirFare1(
                BigDecimal.valueOf(
                        travel.getTravelPlans().get(0).getAirFare() != null
                                ? travel.getTravelPlans().get(0).getAirFare()
                                : 0f));
        ot.setEntertainment1(
                BigDecimal.valueOf(
                        travel.getTravelPlans().get(0).getEntertainment() != null
                                ? travel.getTravelPlans().get(0).getEntertainment()
                                : 0f));
        ot.setInlandExp1(
                BigDecimal.valueOf(
                        travel.getTravelPlans().get(0).getOtherTravelFare() != null
                                ? travel.getTravelPlans().get(0).getOtherTravelFare()
                                : 0f));
        ot.setRecreatExp1(
                BigDecimal.valueOf(
                        travel.getTravelPlans().get(0).getRecreationalExpense() != null
                                ? travel.getTravelPlans().get(0).getRecreationalExpense()
                                : 0f));
        ot.setSelfMealExp1(
                BigDecimal.valueOf(
                        travel.getTravelPlans().get(0).getDailyRegularExpense() != null
                                ? travel.getTravelPlans().get(0).getDailyRegularExpense()
                                : 0f));
        ot.setOtherTrvlExp1(
                BigDecimal.valueOf(
                        travel.getTravelPlans().get(0).getOtherExpense() != null
                                ? travel.getTravelPlans().get(0).getOtherExpense()
                                : 0f));
        ot.setHotelStar1(travel.getTravelPlans().get(0).getHotelStar() != null ? travel.getTravelPlans().get(0).getHotelStar() : BigDecimal.valueOf(3));

        // travel plan 2
        if (travel.getTravelPlans().size() > 1 && travel.getTravelPlans().get(1) != null) {
            ot.setDateFrm2(travel.getTravelPlans().get(1).getFrom());
            ot.setDateTo2(travel.getTravelPlans().get(1).getTo());
            ot.setDest2(travel.getTravelPlans().get(1).getDest());
            ot.setCity2(travel.getTravelPlans().get(1).getCity());
            ot.setFlight2(
                    BigDecimal.valueOf(
                            travel.getTravelPlans().get(1).getFlightHour() != null
                                    ? travel.getTravelPlans().get(1).getFlightHour()
                                    : 0f));
            ot.setReason2(
                    travel.getTravelPlans().get(1).getReason() == null
                            ? ""
                            : Utils.filterNonLatinChars(travel.getTravelPlans().get(1).getReason()));
            ot.setContact2(travel.getTravelPlans().get(1).getContact());
            ot.setHotelCh2(
                    BigDecimal.valueOf(
                            travel.getTravelPlans().get(1).getHotelAndTax() != null
                                    ? travel.getTravelPlans().get(1).getHotelAndTax()
                                    : 0f));
            ot.setAirFare2(
                    BigDecimal.valueOf(
                            travel.getTravelPlans().get(1).getAirFare() != null
                                    ? travel.getTravelPlans().get(1).getAirFare()
                                    : 0f));
            ot.setEntertainment2(
                    BigDecimal.valueOf(
                            travel.getTravelPlans().get(1).getEntertainment() != null
                                    ? travel.getTravelPlans().get(1).getEntertainment()
                                    : 0f));
            ot.setInlandExp2(
                    BigDecimal.valueOf(
                            travel.getTravelPlans().get(1).getOtherTravelFare() != null
                                    ? travel.getTravelPlans().get(1).getOtherTravelFare()
                                    : 0f));
            ot.setRecreatExp2(
                    BigDecimal.valueOf(
                            travel.getTravelPlans().get(1).getRecreationalExpense() != null
                                    ? travel.getTravelPlans().get(1).getRecreationalExpense()
                                    : 0f));
            ot.setSelfMealExp2(
                    BigDecimal.valueOf(
                            travel.getTravelPlans().get(1).getDailyRegularExpense() != null
                                    ? travel.getTravelPlans().get(1).getDailyRegularExpense()
                                    : 0f));
            ot.setOtherTrvlExp2(
                    BigDecimal.valueOf(
                            travel.getTravelPlans().get(1).getOtherExpense() != null
                                    ? travel.getTravelPlans().get(1).getOtherExpense()
                                    : 0f));
            ot.setHotelStar2(travel.getTravelPlans().get(1).getHotelStar() != null ? travel.getTravelPlans().get(1).getHotelStar() : BigDecimal.valueOf(3));
        }

        // travel plan 3
        if (travel.getTravelPlans().size() > 2 && travel.getTravelPlans().get(2) != null) {
            ot.setDateFrm3(travel.getTravelPlans().get(2).getFrom());
            ot.setDateTo3(travel.getTravelPlans().get(2).getTo());
            ot.setDest3(travel.getTravelPlans().get(2).getDest());
            ot.setCity3(travel.getTravelPlans().get(2).getCity());
            ot.setFlight3(
                    BigDecimal.valueOf(
                            travel.getTravelPlans().get(2).getFlightHour() != null
                                    ? travel.getTravelPlans().get(2).getFlightHour()
                                    : 0f));
            ot.setReason3(
                    travel.getTravelPlans().get(2).getReason() == null
                            ? ""
                            : Utils.filterNonLatinChars(travel.getTravelPlans().get(2).getReason()));
            ot.setContact3(travel.getTravelPlans().get(2).getContact());
            ot.setHotelCh3(
                    BigDecimal.valueOf(
                            travel.getTravelPlans().get(2).getHotelAndTax() != null
                                    ? travel.getTravelPlans().get(2).getHotelAndTax()
                                    : 0f));
            ot.setAirFare3(
                    BigDecimal.valueOf(
                            travel.getTravelPlans().get(2).getAirFare() != null
                                    ? travel.getTravelPlans().get(2).getAirFare()
                                    : 0f));
            ot.setEntertainment3(
                    BigDecimal.valueOf(
                            travel.getTravelPlans().get(2).getEntertainment() != null
                                    ? travel.getTravelPlans().get(2).getEntertainment()
                                    : 0f));
            ot.setInlandExp3(
                    BigDecimal.valueOf(
                            travel.getTravelPlans().get(2).getOtherTravelFare() != null
                                    ? travel.getTravelPlans().get(2).getOtherTravelFare()
                                    : 0f));
            ot.setRecreatExp3(
                    BigDecimal.valueOf(
                            travel.getTravelPlans().get(2).getRecreationalExpense() != null
                                    ? travel.getTravelPlans().get(2).getRecreationalExpense()
                                    : 0f));
            ot.setSelfMealExp3(
                    BigDecimal.valueOf(
                            travel.getTravelPlans().get(2).getDailyRegularExpense() != null
                                    ? travel.getTravelPlans().get(2).getDailyRegularExpense()
                                    : 0f));
            ot.setOtherTrvlExp3(
                    BigDecimal.valueOf(
                            travel.getTravelPlans().get(2).getOtherExpense() != null
                                    ? travel.getTravelPlans().get(2).getOtherExpense()
                                    : 0f));
            ot.setHotelStar3(travel.getTravelPlans().get(2).getHotelStar() != null
                    ? travel.getTravelPlans().get(2).getHotelStar() : BigDecimal.valueOf(3));
        }

        if (!StringUtils.isAllBlank(travel.getTravelFareJust(), travel.getHotelJust(), travel.getAddTptJust())) {
            ot.setGroupApproval(true);
        } else {
            ot.setGroupApproval(false);
        }

        return ot;
    }

    public TravelAndEntertainmentVo convertOverseaTravelToTravelAndEntertainmentVo(
            String login, OverseaTravel ot) {
        if (ot != null) {
            TravelAndEntertainmentVo vo = new TravelAndEntertainmentVo();
            vo.setID(ot.getID());
            vo.setOTRefNo(ot.getOTRefNo());
            vo.setMasterOT(ot.getMasterOT());
            vo.setMasterTE(fetchMasterTE(login, ot.getMasterOT()));
            vo.setRequester(ot.getRequester());
            vo.setRequesterVo(fetchCurrentUserByLogin(ot.getRequester()));
            vo.setReqDate(ot.getReqDate());
            vo.setCreatedBy(ot.getCreatedBy());
            vo.setCreatorVo(fetchStaffInfoByLogin(ot.getCreatedBy()));
            vo.setPosition(ot.getPosition());
            vo.setDepartment(ot.getDepartment());
            vo.setLocalCcy(ot.getLocalCcy());
            vo.setTravelClass(ot.getTravelClass());
            vo.setBalance(ot.getBalance() == null ? BigDecimal.ZERO : ot.getBalance());
            vo.setFormStatus(ot.getFormStatus());
            vo.setJoinEvent(ot.getJoinEvent());
            vo.setHoldReason(ot.getHoldReason());
            vo.setAddRemark(
                    ot.getAddRemark() == null ? "" : new String(ot.getAddRemark(), StandardCharsets.UTF_8));
            vo.setOthrExpDesc(
                    ot.getOthrExpDesc() == null
                            ? ""
                            : new String(ot.getOthrExpDesc(), StandardCharsets.UTF_8));

            if (ot.getDepartment() != null) {
                DepartmentVo dept = fetchDepartmentById(ot.getDepartment());
                if (dept != null) {
                    vo.setDepartmentText(dept.getDeptName());
                }
            }
            if (ot.getCoverDuty() != null) {
                vo.setCoverDutyVo(fetchStaffInfoByLogin(ot.getCoverDuty()));
            }
            vo.setApprovers(extractApproversFromOverseaTravel(ot));
            vo.setSalesApproverVo(extractSalesApproverFromOverseaTravel(ot));
            vo.setCeoApproverVo(extractCEOApproverFromOverseaTravel(ot));
            vo.setTravelPlans(extractTravelPlansFromOverseaTravel(ot));
            vo.setJoinEvents(fetchJoiningEventsByTEID(ot.getID()));
            vo.setFormStatusVo(
                    fetchGenericCodesOfApprovalStatus().stream()
                            .filter(s -> s.getCodeValue().equals(ot.getFormStatus()))
                            .findFirst()
                            .orElse(null));
            vo.setRelatedTEs(fetchRelatedTE(login, ot.getID()));


            List<TEJustification> teJusts = getTEJustifications(ot.getID());
            teJusts.stream().forEach(j -> {
                if (StringUtils.equals(Constant.JUST_TYPE_ADD_TRPT, j.getType())) {
                    vo.setAddTptJust(j.getJustification());
                } else if (StringUtils.equals(Constant.JUST_TYPE_HOTEL, j.getType())) {
                    vo.setHotelJust(j.getJustification());
                } else if (StringUtils.equals(Constant.JUST_TYPE_TRAVEL_FARE, j.getType())) {
                    vo.setTravelFareJust(j.getJustification());
                }
            });
            vo.setGroupApproval(ot.getGroupApproval());
            vo.setGroupApproverVo(extractGroupApproverFromOverseaTravel(ot));
            vo.setEventLogVos(fetchEventLogsByTeId(ot.getID()));
            return vo;
        }
        return null;
    }

    @Transactional
    public void createTEJustifications(
            String login, Integer teId, String travelFareJust, String hotelJust, String addTptJust) {
        createTEJustification(login, teId, Constant.JUST_TYPE_TRAVEL_FARE, travelFareJust);
        createTEJustification(login, teId, Constant.JUST_TYPE_HOTEL, hotelJust);
        createTEJustification(login, teId, Constant.JUST_TYPE_ADD_TRPT, addTptJust);
    }

    @Transactional
    public void createTEJustification(String login, Integer teId, String type, String justification) {
        if (StringUtils.isNotBlank(justification)) {
            TEJustificationMapper mapper = sqlSession.getMapper(TEJustificationMapper.class);
            Date now = Calendar.getInstance().getTime();

            TEJustification teJust = new TEJustification();
            teJust.setTEID(teId);
            teJust.setType(type);
            teJust.setJustification(justification);
            teJust.setCreateBy(login);
            teJust.setCreateDate(now);
            teJust.setUpdateBy(login);
            teJust.setUpdateDate(now);

            log.debug("insert TE Justification: {}", teJust);
            mapper.insert(teJust);
        }
    }


    @Transactional
    public void updateTEJustification(String login, Integer teId, String travelFareJust,
                                      String hotelJust, String addTptJust) {
        log.debug(
                "updateTEJustification, login={}, teId={}, travelFareJust={}, hotelJust={}, addTptJust={}",
                login, teId, travelFareJust, hotelJust, addTptJust);
        TEJustificationMapper mapper = sqlSession.getMapper(TEJustificationMapper.class);
        List<TEJustification> teJustifications = getTEJustifications(teId);

        updateOrDeleteTEJustification(login, teId, Constant.JUST_TYPE_TRAVEL_FARE, travelFareJust,
                mapper, teJustifications);
        updateOrDeleteTEJustification(login, teId, Constant.JUST_TYPE_HOTEL, hotelJust, mapper,
                teJustifications);
        updateOrDeleteTEJustification(login, teId, Constant.JUST_TYPE_ADD_TRPT, addTptJust, mapper,
                teJustifications);
    }

    private void updateOrDeleteTEJustification(String login, Integer teId, String type, String just,
                                               TEJustificationMapper mapper, List<TEJustification> teJustifications) {
        Optional<TEJustification> teJustOpt = teJustifications.stream()
                .filter(j -> StringUtils.equals(type, j.getType())).findFirst();

        if (teJustOpt.isPresent()) {
            TEJustification teJust = teJustOpt.get();
            if (StringUtils.isNotBlank(just)) {
                Date now = Calendar.getInstance().getTime();
                teJust.setJustification(just);
                teJust.setUpdateBy(login);
                teJust.setUpdateDate(now);

                mapper.updateByPrimaryKey(teJust);
            } else {
                mapper.deleteByPrimaryKey(teJust.getID());
            }
        } else {
            createTEJustification(login, teId, type, just);
        }
    }

    public List<TEJustification> getTEJustifications(Integer teId) {
        TEJustificationMapper mapper = sqlSession.getMapper(TEJustificationMapper.class);
        return
                mapper.selectMany(
                        select(TEJustificationDynamicSqlSupport.TEJustification.allColumns())
                                .from(TEJustificationDynamicSqlSupport.TEJustification)
                                .where(TEJustificationDynamicSqlSupport.TEID, isEqualTo(teId))
                                .build()
                                .render(RenderingStrategies.MYBATIS3));
    }

    public List<RelatedTravelAndEntertainmentVo> fetchDirectSubTEsByMasterId(
            String login, Integer masterId) {
        if (login == null || masterId == null) {
            return Collections.emptyList();
        }
        return getOverseaTravelMapper()
                .selectMany(
                        select(
                                overseaTravel.ID,
                                overseaTravel.OTRefNo,
                                overseaTravel.masterOT,
                                overseaTravel.localCcy,
                                overseaTravel.balance,
                                overseaTravel.formStatus)
                                .from(overseaTravel)
                                .where(overseaTravel.masterOT, isEqualTo(masterId))
                                .build()
                                .render(RenderingStrategies.MYBATIS3))
                .stream()
                .map(
                        o -> {
                            RelatedTravelAndEntertainmentVo vo = new RelatedTravelAndEntertainmentVo();
                            vo.setId(o.getID());
                            vo.setRefNo(o.getOTRefNo());
                            vo.setMasterId(o.getMasterOT());
                            vo.setBalance(o.getBalance());
                            vo.setCurrency(o.getLocalCcy());
                            vo.setStatus(fetchGenericCodesOfApprovalStatusByCodeValue(o.getFormStatus()));
                            return vo;
                        })
                .collect(Collectors.toList());
    }

    public ApproverVo getApproverFromStaffInfo(String login) {
        StaffInfoVo approver = fetchStaffInfoByLogin(login);
        if (approver != null) {
            ApproverVo vo = new ApproverVo();
            BeanUtils.copyProperties(approver, vo);
            return vo;
        }
        return null;
    }

    public List<ApproverVo> extractApproversFromOverseaTravel(OverseaTravel ot) {
        if (ot == null) {
            return null;
        }
        List<ApproverVo> list = new ArrayList<>();

        if (ot.getApprover1() != null && !ot.getApprover1().isEmpty()) {
            StaffInfoVo approver = fetchStaffInfoByLogin(ot.getApprover1());
            if (approver != null) {
                ApproverVo vo = new ApproverVo();
                BeanUtils.copyProperties(approver, vo);
                if (ot.getStatus1() != null) {
                    vo.setApprovalStatus(
                            fetchGenericCodesOfApprovalStatus().stream()
                                    .filter(s -> s.getCodeValue().equals(ot.getStatus1()))
                                    .findFirst()
                                    .orElse(null));
                    if (ot.getDate1() != null) {
                        vo.setActionDateTime(ot.getDate1());
                    }
                }
                list.add(vo);
            }
        }

        if (ot.getApprover2() != null && !ot.getApprover2().isEmpty()) {
            StaffInfoVo approver = fetchStaffInfoByLogin(ot.getApprover2());
            if (approver != null) {
                ApproverVo vo = new ApproverVo();
                BeanUtils.copyProperties(approver, vo);
                if (ot.getStatus2() != null) {
                    vo.setApprovalStatus(
                            fetchGenericCodesOfApprovalStatus().stream()
                                    .filter(s -> s.getCodeValue().equals(ot.getStatus2()))
                                    .findFirst()
                                    .orElse(null));
                    if (ot.getDate2() != null) {
                        vo.setActionDateTime(ot.getDate2());
                    }
                }
                list.add(vo);
            }
        }

        if (ot.getApprover3() != null && !ot.getApprover3().isEmpty()) {
            StaffInfoVo approver = fetchStaffInfoByLogin(ot.getApprover3());
            if (approver != null) {
                ApproverVo vo = new ApproverVo();
                BeanUtils.copyProperties(approver, vo);
                if (ot.getStatus3() != null) {
                    vo.setApprovalStatus(
                            fetchGenericCodesOfApprovalStatus().stream()
                                    .filter(s -> s.getCodeValue().equals(ot.getStatus3()))
                                    .findFirst()
                                    .orElse(null));
                    if (ot.getDate3() != null) {
                        vo.setActionDateTime(ot.getDate3());
                    }
                }
                list.add(vo);
            }
        }

        return list;
    }

    public ApproverVo extractSalesApproverFromOverseaTravel(OverseaTravel ot) {
        if (ot == null) {
            return null;
        }
        if (ot.getSalesApprover() != null && !ot.getSalesApprover().isEmpty()) {
            StaffInfoVo approver = fetchStaffInfoByLogin(ot.getSalesApprover());
            if (approver != null) {
                ApproverVo vo = new ApproverVo();
                BeanUtils.copyProperties(approver, vo);
                if (ot.getStatus4() != null) {
                    vo.setApprovalStatus(
                            fetchGenericCodesOfApprovalStatus().stream()
                                    .filter(s -> s.getCodeValue().equals(ot.getStatus4()))
                                    .findFirst()
                                    .orElse(null));
                    if (ot.getDate4() != null) {
                        vo.setActionDateTime(ot.getDate4());
                    }
                }
                return vo;
            }
        }
        return null;
    }

    public ApproverVo extractGroupApproverFromOverseaTravel(OverseaTravel ot) {
        if (ot == null) {
            return null;
        }
        if (ot.getGroupAppr() != null && !ot.getGroupAppr().isEmpty()) {
            StaffInfoVo approver = fetchStaffInfoByLogin(ot.getGroupAppr());
            if (approver != null) {
                ApproverVo vo = new ApproverVo();
                BeanUtils.copyProperties(approver, vo);
                if (ot.getGroupApprStatus() != null) {
                    vo.setApprovalStatus(
                            fetchGenericCodesOfApprovalStatus().stream()
                                    .filter(s -> s.getCodeValue().equals(ot.getGroupApprStatus()))
                                    .findFirst()
                                    .orElse(null));
                    if (ot.getGroupApprDate() != null) {
                        vo.setActionDateTime(DateFormatUtils.format(ot.getGroupApprDate(), Constant.JSON_DATETIME_FORMAT));
                    }
                }
                return vo;
            }
        }
        return null;
    }

    public ApproverVo extractCEOApproverFromOverseaTravel(OverseaTravel ot) {
        if (ot == null) {
            return null;
        }
        if (ot.getCEO() != null && !ot.getCEO().isEmpty()) {
            StaffInfoVo approver = fetchStaffInfoByLogin(ot.getCEO());
            if (approver != null) {
                ApproverVo vo = new ApproverVo();
                BeanUtils.copyProperties(approver, vo);
                if (ot.getStatus6() != null) {
                    vo.setApprovalStatus(
                            fetchGenericCodesOfApprovalStatus().stream()
                                    .filter(s -> s.getCodeValue().equals(ot.getStatus6()))
                                    .findFirst()
                                    .orElse(null));
                    if (ot.getDate6() != null) {
                        vo.setActionDateTime(ot.getDate6());
                    }
                }
                return vo;
            }
        } else if (ot.getBUCFO() != null && !ot.getBUCFO().isEmpty()) {
            StaffInfoVo approver = fetchStaffInfoByLogin(ot.getBUCFO());
            if (approver != null) {
                ApproverVo vo = new ApproverVo();
                BeanUtils.copyProperties(approver, vo);
                if (ot.getStatus5() != null) {
                    vo.setApprovalStatus(
                            fetchGenericCodesOfApprovalStatus().stream()
                                    .filter(s -> s.getCodeValue().equals(ot.getStatus5()))
                                    .findFirst()
                                    .orElse(null));
                    if (ot.getDate5() != null) {
                        vo.setActionDateTime(ot.getDate5());
                    }
                }
                return vo;
            }
        }
        return null;
    }

    public List<TravelPlanVo> extractTravelPlansFromOverseaTravel(OverseaTravel ot) {
        if (ot == null) {
            return null;
        }

        List<JoinEventVo> events = fetchJoiningEventsByTEID(ot.getID());

        List<TravelPlanVo> list = new ArrayList<>();

        if (ot.getDest1() != null && !ot.getDest1().isEmpty()) {
            TravelPlanVo plan1 = new TravelPlanVo();
            plan1.setDest(ot.getDest1());
            fetchAllCountries().stream()
                    .filter(c -> c.getID().equalsIgnoreCase(ot.getDest1()))
                    .findFirst()
                    .ifPresent(country1 -> plan1.setDestText(country1.getCountryName()));
            plan1.setAirFare(ot.getAirFare1().floatValue());
            plan1.setCity(ot.getCity1());
            plan1.setCityName(ot.getCity1());
            plan1.setContact(ot.getContact1());
            plan1.setDailyRegularExpense(ot.getSelfMealExp1().floatValue());
            plan1.setEntertainment(ot.getEntertainment1().floatValue());
            plan1.setFlightHour(ot.getFlight1().floatValue());
            plan1.setFrom(ot.getDateFrm1());
            plan1.setHotelAndTax(ot.getHotelCh1().floatValue());
            plan1.setOtherExpense(ot.getOtherTrvlExp1().floatValue());
            plan1.setOtherTravelFare(ot.getInlandExp1().floatValue());
            plan1.setReason(ot.getReason1());
            plan1.setRecreationalExpense(ot.getRecreatExp1().floatValue());
            plan1.setTo(ot.getDateTo1());
            plan1.setTotalCost(
                    ot.getHotelCh1().floatValue()
                            + ot.getAirFare1().floatValue()
                            + ot.getEntertainment1().floatValue()
                            + ot.getInlandExp1().floatValue()
                            + ot.getRecreatExp1().floatValue()
                            + ot.getSelfMealExp1().floatValue()
                            + ot.getOtherTrvlExp1().floatValue());
            plan1.setDateRange(Arrays.asList(ot.getDateFrm1(), ot.getDateTo1()));
            plan1.setEvent(
                    events.stream()
                            .filter(e -> e != null && e.getTravelPlan() == 1)
                            .findFirst()
                            .orElse(null));
            plan1.setHotelStar(ot.getHotelStar1());
            list.add(plan1);
        }

        if (ot.getDest2() != null && !ot.getDest2().isEmpty()) {
            TravelPlanVo plan2 = new TravelPlanVo();
            plan2.setDest(ot.getDest2());
            CountryVo country2 =
                    fetchAllCountries().stream()
                            .filter(c -> c.getID().equalsIgnoreCase(ot.getDest2()))
                            .findFirst()
                            .orElse(null);
            if (country2 != null) {
                plan2.setDestText(country2.getCountryName());
            }
            plan2.setAirFare(ot.getAirFare2().floatValue());
            plan2.setCity(ot.getCity2());
            plan2.setCityName(ot.getCity2());
            plan2.setContact(ot.getContact2());
            plan2.setDailyRegularExpense(ot.getSelfMealExp2().floatValue());
            plan2.setEntertainment(ot.getEntertainment2().floatValue());
            plan2.setFlightHour(ot.getFlight2().floatValue());
            plan2.setFrom(ot.getDateFrm2());
            plan2.setHotelAndTax(ot.getHotelCh2().floatValue());
            plan2.setOtherExpense(ot.getOtherTrvlExp2().floatValue());
            plan2.setOtherTravelFare(ot.getInlandExp2().floatValue());
            plan2.setReason(ot.getReason2());
            plan2.setRecreationalExpense(ot.getRecreatExp2().floatValue());
            plan2.setTo(ot.getDateTo2());
            plan2.setTotalCost(
                    ot.getHotelCh2().floatValue()
                            + ot.getAirFare2().floatValue()
                            + ot.getEntertainment2().floatValue()
                            + ot.getInlandExp2().floatValue()
                            + ot.getRecreatExp2().floatValue()
                            + ot.getSelfMealExp2().floatValue()
                            + ot.getOtherTrvlExp2().floatValue());
            plan2.setDateRange(Arrays.asList(ot.getDateFrm2(), ot.getDateTo2()));
            plan2.setEvent(
                    events.stream()
                            .filter(e -> e != null && e.getTravelPlan() == 2)
                            .findFirst()
                            .orElse(null));
            plan2.setHotelStar(ot.getHotelStar2());
            list.add(plan2);
        }

        if (ot.getDest3() != null && !ot.getDest3().isEmpty()) {
            TravelPlanVo plan3 = new TravelPlanVo();
            plan3.setDest(ot.getDest3());
            CountryVo country3 =
                    fetchAllCountries().stream()
                            .filter(c -> c.getID().equalsIgnoreCase(ot.getDest3()))
                            .findFirst()
                            .orElse(null);
            if (country3 != null) {
                plan3.setDestText(country3.getCountryName());
            }
            plan3.setAirFare(ot.getAirFare3().floatValue());
            plan3.setCity(ot.getCity3());
            plan3.setCityName(ot.getCity3());
            plan3.setContact(ot.getContact3());
            plan3.setDailyRegularExpense(ot.getSelfMealExp3().floatValue());
            plan3.setEntertainment(ot.getEntertainment3().floatValue());
            plan3.setFlightHour(ot.getFlight3().floatValue());
            plan3.setFrom(ot.getDateFrm3());
            plan3.setHotelAndTax(ot.getHotelCh3().floatValue());
            plan3.setOtherExpense(ot.getOtherTrvlExp3().floatValue());
            plan3.setOtherTravelFare(ot.getInlandExp3().floatValue());
            plan3.setReason(ot.getReason3());
            plan3.setRecreationalExpense(ot.getRecreatExp3().floatValue());
            plan3.setTo(ot.getDateTo3());
            plan3.setTotalCost(
                    ot.getHotelCh3().floatValue()
                            + ot.getAirFare3().floatValue()
                            + ot.getEntertainment3().floatValue()
                            + ot.getInlandExp3().floatValue()
                            + ot.getRecreatExp3().floatValue()
                            + ot.getSelfMealExp3().floatValue()
                            + ot.getOtherTrvlExp3().floatValue());
            plan3.setDateRange(Arrays.asList(ot.getDateFrm3(), ot.getDateTo3()));
            plan3.setEvent(
                    events.stream()
                            .filter(e -> e != null && e.getTravelPlan() == 3)
                            .findFirst()
                            .orElse(null));
            plan3.setHotelStar(ot.getHotelStar3());
            list.add(plan3);
        }
        return list;
    }

    @Cacheable("approvalStatusCodesByValue")
    public GenericCodeVo fetchGenericCodesOfApprovalStatusByCodeValue(String codeValue) {
        if (codeValue == null || codeValue.isEmpty()) {
            return null;
        }
        GenericCodeMapper mapper = sqlSession.getMapper(GenericCodeMapper.class);
        return mapper.select(s -> s
                        .where(GenericCodeDynamicSqlSupport.codeType, isEqualTo(GENERIC_CODE_TYPE_TE_STATUS))
                        .and(GenericCodeDynamicSqlSupport.codeCat, isEqualTo(GENERIC_CODE_CAT_TE_STATUS))
                        .and(GenericCodeDynamicSqlSupport.codeValue, isEqualTo(codeValue)))
                .stream()
                .map(
                        code -> {
                            GenericCodeVo vo = new GenericCodeVo();
                            BeanUtils.copyProperties(code, vo);
                            return vo;
                        })
                .collect(Collectors.toList())
                .stream()
                .findFirst()
                .orElse(null);
    }

    @Cacheable("cityByCode")
    public CityVo fetchCityByCode(String code) {
        if (code == null || code.isEmpty()) {
            return null;
        }
        CityMapper mapper = sqlSession.getMapper(CityMapper.class);
        return mapper.select(s -> s.where(CityDynamicSqlSupport.cityCode, isEqualTo(code))
                ).stream()
                .map(
                        city -> {
                            CityVo vo = new CityVo();
                            BeanUtils.copyProperties(city, vo);
                            return vo;
                        })
                .collect(Collectors.toList())
                .stream()
                .findFirst()
                .orElse(null);
    }

    @Cacheable("staffRegionsByParentRegionIds")
    public List<StaffRegionVo> fetchSubStaffRegionsByParentRegionIds(List<String> regionIds) {
        StaffRegionMapper mapper = sqlSession.getMapper(StaffRegionMapper.class);
        List<StaffRegionVo> list =
                mapper.select(s -> s.where(staffRegion.regionParent, isIn(regionIds))
                        ).stream()
                        .map(
                                r -> {
                                    StaffRegionVo vo = new StaffRegionVo();
                                    BeanUtils.copyProperties(r, vo);
                                    return vo;
                                })
                        .collect(Collectors.toList());
        if (list.size() > 0) {
            list.addAll(
                    fetchSubStaffRegionsByParentRegionIds(
                            list.stream().map(StaffRegionVo::getID).collect(Collectors.toList())));
        } else {
            Set<String> set = new HashSet<>();
            list.removeIf(r -> !set.add(r.getID()));
        }
        return list;
    }

    @Cacheable("event")
    public EventVo fetchEventById(String login, int id) {
        EventManagementEventMapper mapper = sqlSession.getMapper(EventManagementEventMapper.class);
        EventManagementEvent event = mapper.selectByPrimaryKey(id).orElse(null);
        if (event != null) {
            EventVo vo = new EventVo();
            BeanUtils.copyProperties(event, vo);
            return vo;
        }
        return null;
    }

    private Date addYear(Date date, int years) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        c.add(Calendar.YEAR, years);
        return c.getTime();
    }

    private Date subtractYear(Date date, int years) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        c.add(Calendar.YEAR, years);
        return c.getTime();
    }

    public JoinEvent createJoinEventForTEId(
            String login, Integer eventId, String otherEventName, String joinCode, String joinReason, int teId, int planIndex) {
        if (eventId != null) {
            EventVo event = fetchEventById(login, eventId);
            if (event != null) {
                JoinEventMapper mapper = sqlSession.getMapper(JoinEventMapper.class);
                JoinEvent joinEvent = new JoinEvent();
                joinEvent.setCreateBy(login);
                joinEvent.setCreateDate(new Date());
                joinEvent.setEventID(eventId);

                joinEvent.setEventName(event.getName());
                joinEvent.setJoinReasonCode(joinCode);
                joinEvent.setJoinReasonText(joinReason);
                joinEvent.setTEID(teId);
                joinEvent.setTravelPlan(planIndex);
                joinEvent.setUpdateBy(login);
                joinEvent.setUpdateDate(new Date());
                if (mapper.insert(joinEvent) == 1) {
                    return joinEvent;
                }
            }
        } else {
            JoinEventMapper mapper = sqlSession.getMapper(JoinEventMapper.class);
            JoinEvent joinEvent = new JoinEvent();
            joinEvent.setCreateBy(login);
            joinEvent.setCreateDate(new Date());
            joinEvent.setEventID(null);
            joinEvent.setEventName(otherEventName);
            joinEvent.setJoinReasonCode(joinCode);
            joinEvent.setJoinReasonText(joinReason);
            joinEvent.setTEID(teId);
            joinEvent.setTravelPlan(planIndex);
            joinEvent.setUpdateBy(login);
            joinEvent.setUpdateDate(new Date());
            if (mapper.insert(joinEvent) == 1) {
                return joinEvent;
            }
        }

        return null;
    }

    public void deleteJoinEventsForTEId(String login, int teId) {
        JoinEventMapper mapper = sqlSession.getMapper(JoinEventMapper.class);
        mapper.delete(d -> d.where(joinEvent.TEID, isEqualTo(teId)));
    }

    public OverseaTravel preUpdateTE(
            String login, Integer id, TravelAndEntertainmentVo te, String action)
            throws NotFoundException, UnauthorizedException {
        OverseaTravel ot = getOverseaTravelMapper().selectByPrimaryKey(id).orElse(null);
        if (ot == null) {
            throw new NotFoundException("the requested resource is not found");
        }
        if (ot.getRequester() == null
                || !ot.getRequester().equalsIgnoreCase(login)
                || ot.getCreatedBy() == null && !ot.getCreatedBy().equalsIgnoreCase(login)) {
            throw new UnauthorizedException(
                    String.format("You are not authorized to %s this T&E.", action));
        }
        return ot;
    }

    public List<String> getAvailableActionsOnTE(String login, TravelAndEntertainmentVo te) {
        if (te == null) {
            return Arrays.asList(TE_ACTION_PRINT, TE_ACTION_EXIT);
        }

        List<String> actions = new ArrayList<>();
        actions.add(TE_ACTION_PRINT);
        actions.add(TE_ACTION_EXIT);
        if (te.getFormStatus() != null && te.getFormStatus().equalsIgnoreCase(STATUS_DENIED)
                || te.getFormStatus().equalsIgnoreCase(STATUS_CANCELLED)
                || te.getFormStatus().equalsIgnoreCase(STATUS_APPROVED)) {
            return actions;
        }

        if (te.getRequester() != null && te.getRequester().equalsIgnoreCase(login)) {
            if (te.getFormStatus() != null) {
                if (te.getFormStatus().equalsIgnoreCase(STATUS_SAVED)) {
                    actions.add(TE_ACTION_SAVE);
                    actions.add(TE_ACTION_UPDATE);
                    actions.add(TE_ACTION_SUBMIT);
                } else if (te.getFormStatus().equalsIgnoreCase(STATUS_AWAITING_APPROVAL)) {
                    actions.add(TE_ACTION_CANCEL);
                } else if (te.getFormStatus().equalsIgnoreCase(STATUS_ON_HOLD)) {
                    actions.add(TE_ACTION_CANCEL);
                }
            }
        }
        if (te.getApprovers() != null && te.getApprovers().size() > 0) {
            if (te.getApprovers().stream()
                    .anyMatch(
                            a -> a.getLoginName().equalsIgnoreCase(login) && a.getApprovalStatus() != null)) {
            }
            return actions;
        }
        return actions;
    }

    private boolean isApproverNull(String str) {
        return str == null || str.isEmpty() || str.equals("0");
    }

    private boolean isStatusNull(String str) {
        return str == null || str.isEmpty() || str.equals("0");
    }

    private List<String> getPendingApproversFromOverseaTravel(OverseaTravel ot) {
        if (ot == null) {
            return Collections.emptyList();
        }
        List<String> list = new ArrayList<>();
        if (!isApproverNull(ot.getApprover1())
                && !isStatusNull(ot.getStatus1())
                && (ot.getStatus1().equals(STATUS_AWAITING_APPROVAL)
                || ot.getStatus1().equals(STATUS_ON_HOLD))) {
            list.add(ot.getApprover1());
        } else {
            list.add(null);
        }
        if (!isApproverNull(ot.getApprover2())
                && !isStatusNull(ot.getStatus2())
                && (ot.getStatus2().equals(STATUS_AWAITING_APPROVAL)
                || ot.getStatus2().equals(STATUS_ON_HOLD))) {
            list.add(ot.getApprover2());
        } else {
            list.add(null);
        }
        if (!isApproverNull(ot.getApprover3())
                && !isStatusNull(ot.getStatus3())
                && (ot.getStatus3().equals(STATUS_AWAITING_APPROVAL)
                || ot.getStatus3().equals(STATUS_ON_HOLD))) {
            list.add(ot.getApprover3());
        } else {
            list.add(null);
        }
        return list;
    }

    private String getSalesApproverFromOverseaTravel(OverseaTravel ot) {
        if (!isApproverNull(ot.getSalesApprover())
                && StringUtils.equalsAny(ot.getStatus4(), STATUS_AWAITING_APPROVAL, STATUS_DEFAULT, STATUS_ON_HOLD)) {
            return ot.getSalesApprover();
        }
        return null;
    }

    private String getBUCFOApproverFromOverseaTravel(OverseaTravel ot) {
        if (!isApproverNull(ot.getBUCFO())
                && StringUtils.equalsAny(ot.getStatus5(), STATUS_AWAITING_APPROVAL, STATUS_DEFAULT, STATUS_ON_HOLD)) {
            return ot.getBUCFO();
        }
        return null;
    }

    private String getCEOApproverFromOverseaTravel(OverseaTravel ot) {
        if (!isApproverNull(ot.getCEO())
                && StringUtils.equalsAny(ot.getStatus6(), STATUS_AWAITING_APPROVAL, STATUS_DEFAULT, STATUS_ON_HOLD)) {
            return ot.getCEO();
        }
        return null;
    }

    private String getPendingSalesApproverFromOverseaTravel(OverseaTravel ot) {
        if (!isApproverNull(ot.getSalesApprover())
                && !isStatusNull(ot.getStatus4())
                && (ot.getStatus4().equals(STATUS_AWAITING_APPROVAL)
                || ot.getStatus4().equals(STATUS_ON_HOLD))) {
            return ot.getSalesApprover();
        }
        return null;
    }

    private String getPendingBUCFOApproverFromOverseaTravel(OverseaTravel ot) {
        if (!isApproverNull(ot.getBUCFO())
                && !isStatusNull(ot.getStatus5())
                && (ot.getStatus5().equals(STATUS_AWAITING_APPROVAL)
                || ot.getStatus5().equals(STATUS_ON_HOLD))) {
            return ot.getBUCFO();
        }
        return null;
    }

    private String getPendingCEOApproverFromOverseaTravel(OverseaTravel ot) {
        if (!isApproverNull(ot.getCEO())
                && !isStatusNull(ot.getStatus6())
                && (ot.getStatus6().equals(STATUS_AWAITING_APPROVAL)
                || ot.getStatus6().equals(STATUS_ON_HOLD))) {
            return ot.getCEO();
        }
        return null;
    }

    private Boolean isPendingGroupApprovalFromOverseaTravel(OverseaTravel ot) {
        if (ot.getGroupApproval() != null
                && ot.getGroupApproval()
                && !isStatusNull(ot.getGroupApprStatus())
                && (ot.getGroupApprStatus().equals(STATUS_AWAITING_APPROVAL))) {
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    private boolean areApproversApproved(OverseaTravel ot) {
        return (!isApproverNull(ot.getApprover1())
                && !isStatusNull(ot.getStatus1())
                && ot.getStatus1().equals(STATUS_APPROVED)
                || isApproverNull(ot.getApprover1()))
                && (!isApproverNull(ot.getApprover2())
                && !isStatusNull(ot.getStatus2())
                && ot.getStatus2().equals(STATUS_APPROVED)
                || isApproverNull(ot.getApprover2()))
                && (!isApproverNull(ot.getApprover3())
                && !isStatusNull(ot.getStatus3())
                && ot.getStatus3().equals(STATUS_APPROVED)
                || isApproverNull(ot.getApprover3()));
    }

    private boolean isSalesApproved(OverseaTravel ot) {
        return isApproverNull(ot.getSalesApprover()) || (!isStatusNull(ot.getStatus4()) && ot
                .getStatus4().equals(STATUS_APPROVED));
    }

    private boolean isCEOApproved(OverseaTravel ot) {
        return (isApproverNull(ot.getBUCFO()) || (!isStatusNull(ot.getStatus5()) && ot.getStatus5()
                .equals(STATUS_APPROVED)))
                && (isApproverNull(ot.getCEO()) || (!isStatusNull(ot.getStatus6()) && ot.getStatus6()
                .equals(STATUS_APPROVED)));
    }

    private boolean isGroupApprovedOrNotRequired(OverseaTravel ot) {
        return (ot.getGroupApproval() == null || !ot.getGroupApproval()) || StringUtils.equals(ot.getGroupApprStatus(), STATUS_APPROVED);
    }

    @Transactional
    BRBudget createBR(String login, TravelAndEntertainmentVo te)
            throws NotFoundException, UnauthorizedException {
        log.debug("creating BR for {}", te.getOTRefNo());
        StaffInfoVo requester = fetchStaffInfoByLogin(te.getRequester());
        if (requester == null) {
            throw new NotFoundException("requester not found");
        }

        String localCcy = te.getLocalCcy();
        if (StringUtils.isEmpty(localCcy)) {
            if (StringUtils.isNotBlank(requester.getPayCurr())) {
                OverseaTravel ot = new OverseaTravel();
                ot.setID(te.getID());
                ot.setLocalCcy(requester.getPayCurr());
                OverseaTravelMapper overseaTravelMapper = sqlSession.getMapper(OverseaTravelMapper.class);
                overseaTravelMapper.updateByPrimaryKeySelective(ot);

                log.debug("update {} localCcy to [{}]", te.getOTRefNo(), requester.getPayCurr());

                localCcy = requester.getPayCurr();
            }
        }

        ExchangeVo exchangeVo = fetchExchangeRate(localCcy, "USD");

        Vendor vendor = fetchVendor(requester.getLoginName());

        BRBudget br = initBrFromTe(te, exchangeVo);
        if (getBRBudgetMapper().insert(br) == 1) {
            log.debug("created BR ID: {}", br.getID());
            for (BRBudgetLine brLine : initBRBudgetLineFromTe(te, br, vendor, exchangeVo)) {
                getBRBudgetLineMapper().insert(brLine);
            }
            log.debug("BR lines created");
            for (PCActFlow actFlow : initPcActFlowsFromTe(te, br)) {
                getPCActFlowMapper().insert(actFlow);
            }
            log.debug("PCActFlows created");
        }

        return br;
    }

    String getProjectSponsorFromTe(TravelAndEntertainmentVo te) {
        if (te.getApprovers().size() > 0) {
            return te.getApprovers().get(0).getLoginName();
        }

        if (te.getSalesApproverVo() != null) {
            return te.getSalesApproverVo().getLoginName();
        }

        if (te.getCeoApproverVo() != null) {
            return te.getCeoApproverVo().getLoginName();
        }

        return "";
    }

    BRBudget initBrFromTe(TravelAndEntertainmentVo te, ExchangeVo exchangeVo) {
        Date now = Calendar.getInstance().getTime();
        BRBudget br = new BRBudget();
        br.setProjectNum(te.getOTRefNo());
        br.setProjectName(
                String.format("%s by %s", te.getOTRefNo(), te.getRequesterVo().getFullName()));
        br.setDescription("Auto-Created BR from TE");
        br.setJustification("For Budget Control");
        br.setImpactDesc("Cannot raise PR or EC");
        br.setRequestedOpEx(te.getBalance().multiply(exchangeVo.getRate()));
        br.setApprovedOpEx(te.getBalance().multiply(exchangeVo.getRate()));
        br.setSpentOpEx(BigDecimal.ZERO);
        br.setAllocatedOpEx(BigDecimal.ZERO);
        br.setCurrentStep(11);
        br.setBRStatus("Open");
        br.setProjectManager(te.getRequester());
        br.setProjectInitiator(te.getRequester());
        br.setProjectSponsor(getProjectSponsorFromTe(te));
        br.setCreateUser("insight");
        br.setCreateDate(now);
        br.setLastUpdUser("insight");
        br.setLastUpdDate(now);
        br.setMasterBR(0);
        br.setUrgentFlag(0);
        br.setIsEGGenerated(0);
        br.setOTNo(te.getID());
        return br;
    }

    List<BRBudgetLine> initBRBudgetLineFromTe(
            TravelAndEntertainmentVo te, BRBudget br, Vendor vendor, ExchangeVo exchange) {

        List<BRBudgetLine> brBudgetLines = new ArrayList<>();
        if (te.getTravelPlans() != null) {
            for (TravelPlanVo travelPlan : te.getTravelPlans()) {
                if (travelPlan.getHotelAndTax() != null
                        && BigDecimal.valueOf(travelPlan.getHotelAndTax()).compareTo(BigDecimal.ZERO) > 0) {
                    brBudgetLines.add(
                            initBRBudgetLineFromCost(
                                    te,
                                    travelPlan,
                                    br,
                                    exchange,
                                    vendor,
                                    BigDecimal.valueOf(travelPlan.getHotelAndTax())));
                }
                if (travelPlan.getAirFare() != null
                        && BigDecimal.valueOf(travelPlan.getAirFare()).compareTo(BigDecimal.ZERO) > 0) {
                    brBudgetLines.add(
                            initBRBudgetLineFromCost(
                                    te,
                                    travelPlan,
                                    br,
                                    exchange,
                                    vendor,
                                    BigDecimal.valueOf(travelPlan.getAirFare())));
                }
                if (travelPlan.getEntertainment() != null
                        && BigDecimal.valueOf(travelPlan.getEntertainment()).compareTo(BigDecimal.ZERO) > 0) {
                    brBudgetLines.add(
                            initBRBudgetLineFromCost(
                                    te,
                                    travelPlan,
                                    br,
                                    exchange,
                                    vendor,
                                    BigDecimal.valueOf(travelPlan.getEntertainment())));
                }
                if (travelPlan.getOtherTravelFare() != null
                        && BigDecimal.valueOf(travelPlan.getOtherTravelFare()).compareTo(BigDecimal.ZERO) > 0) {
                    brBudgetLines.add(
                            initBRBudgetLineFromCost(
                                    te,
                                    travelPlan,
                                    br,
                                    exchange,
                                    vendor,
                                    BigDecimal.valueOf(travelPlan.getOtherTravelFare())));
                }
                if (travelPlan.getRecreationalExpense() != null
                        && BigDecimal.valueOf(travelPlan.getRecreationalExpense()).compareTo(BigDecimal.ZERO)
                        > 0) {
                    brBudgetLines.add(
                            initBRBudgetLineFromCost(
                                    te,
                                    travelPlan,
                                    br,
                                    exchange,
                                    vendor,
                                    BigDecimal.valueOf(travelPlan.getRecreationalExpense())));
                }
                if (travelPlan.getDailyRegularExpense() != null
                        && BigDecimal.valueOf(travelPlan.getDailyRegularExpense()).compareTo(BigDecimal.ZERO)
                        > 0) {
                    brBudgetLines.add(
                            initBRBudgetLineFromCost(
                                    te,
                                    travelPlan,
                                    br,
                                    exchange,
                                    vendor,
                                    BigDecimal.valueOf(travelPlan.getDailyRegularExpense())));
                }
                if (travelPlan.getOtherExpense() != null
                        && BigDecimal.valueOf(travelPlan.getOtherExpense()).compareTo(BigDecimal.ZERO) > 0) {
                    brBudgetLines.add(
                            initBRBudgetLineFromCost(
                                    te,
                                    travelPlan,
                                    br,
                                    exchange,
                                    vendor,
                                    BigDecimal.valueOf(travelPlan.getOtherExpense())));
                }
            }
        }
        Integer lineNum = 1;
        for (BRBudgetLine brBudgetLine : brBudgetLines) {
            brBudgetLine.setLineNum(lineNum++);
        }

        return brBudgetLines;
    }

    BRBudgetLine initBRBudgetLineFromCost(TravelAndEntertainmentVo te, TravelPlanVo travelPlan,
                                          BRBudget br, ExchangeVo exchange, Vendor vendor, BigDecimal cost) {
        Date now = Calendar.getInstance().getTime();
        BRBudgetLine brBudgetLine = new BRBudgetLine();
        brBudgetLine.setBRID(br.getID());
        brBudgetLine.setOrderType("New_SERVIC");
        brBudgetLine.setBudgetType("Opex");
        brBudgetLine.setVendorCode(vendor != null ? vendor.getEpicorCode() : null);
        brBudgetLine.setCostType("SGA");
        brBudgetLine.setDescription(String
                .format("%s %s %s-%s", travelPlan.getDestText(), travelPlan.getCityName(),
                        travelPlan.getReason(), cost));
        brBudgetLine.setCurrency(te.getLocalCcy());
        brBudgetLine.setExRate_USD(exchange.getRate() != null ? exchange.getRate() : null);
        brBudgetLine.setUnitCost(cost);
        brBudgetLine.setUOM("EA");
        brBudgetLine.setQuantity(BigDecimal.ONE);
        brBudgetLine.setCreateUser("insight");
        brBudgetLine.setCreateDate(now);
        brBudgetLine.setLastUpdUser("insight");
        brBudgetLine.setLastUpdDate(now);
        return brBudgetLine;
    }

    private List<PCActFlow> initPcActFlowsFromTe(TravelAndEntertainmentVo te, BRBudget br) {

        PCActFlow actFlow1 = new PCActFlow();
        actFlow1.setLevelInd("BR");
        actFlow1.setReferenceID(br.getID());
        actFlow1.setSequence(1);
        actFlow1.setRole("Requester");
        actFlow1.setActionUser(te.getRequester());
        actFlow1.setStatusName("Save");
        actFlow1.setFilter1("BRR");

        PCActFlow actFlow3 = new PCActFlow();
        actFlow3.setLevelInd("BR");
        actFlow3.setReferenceID(br.getID());
        actFlow3.setSequence(3);
        actFlow3.setRole("Approver");
        actFlow3.setActionUser(getProjectSponsorFromTe(te));
        actFlow3.setStatusName("YES");
        actFlow3.setFilter1("BRA2");

        PCActFlow actFlow11 = new PCActFlow();
        actFlow11.setLevelInd("BR");
        actFlow11.setReferenceID(br.getID());
        actFlow11.setSequence(11);
        actFlow11.setRole("");

        PCActFlow actFlow19 = new PCActFlow();
        actFlow19.setLevelInd("BR");
        actFlow19.setReferenceID(br.getID());
        actFlow19.setSequence(19);
        actFlow19.setRole("");

        return Arrays.asList(actFlow1, actFlow3, actFlow11, actFlow19);
    }

    private Vendor fetchVendor(String loginName) {
        SelectStatementProvider selectStatement =
                select(vendor.allColumns())
                        .from(vendor)
                        .leftJoin(staffInfo, "staffInfo")
                        .on(vendor.ID, equalTo(staffInfo.vendorID))
                        .where(staffInfo.loginName, isEqualTo(loginName))
                        .limit(1)
                        .build()
                        .render(RenderingStrategies.MYBATIS3);

        return getVendorMapper().selectOne(selectStatement).orElse(null);
    }

    private BRBudgetMapper getBRBudgetMapper() {
        if (brBudgetMapper == null) {
            brBudgetMapper = sqlSession.getMapper(BRBudgetMapper.class);
        }
        return brBudgetMapper;
    }

    private VendorMapper getVendorMapper() {
        if (vendorMapper == null) {
            vendorMapper = sqlSession.getMapper(VendorMapper.class);
        }
        return vendorMapper;
    }

    private BRBudgetLineMapper getBRBudgetLineMapper() {
        if (brBudgetLineMapper == null) {
            brBudgetLineMapper = sqlSession.getMapper(BRBudgetLineMapper.class);
        }
        return brBudgetLineMapper;
    }

    private PCActFlowMapper getPCActFlowMapper() {
        if (pcActFlowMapper == null) {
            pcActFlowMapper = sqlSession.getMapper(PCActFlowMapper.class);
        }
        return pcActFlowMapper;
    }

    //to check
    @Override
    public Boolean isPrereleaseUser(String username) {
        return fetchGroupsByLogin(username).stream().anyMatch(g -> StringUtils.equals(g.getID(), Constant.USER_GROUP_ID_TEPR));
    }

    @Override
    public List<EventLogVo> fetchEventLogsByTeId(Integer teId) {
        EventLogVoMapper teEventLogMapper = sqlSession.getMapper(EventLogVoMapper.class);
        return teEventLogMapper.fetchEventLogVoByTeId(teId);
    }

    @Override
    @Transactional
    public Integer createActionEventLog(String currentUser, Integer teId, String action) {
        TEEventLog eventLog = new TEEventLog();
        eventLog.setReferenceID(teId);
        eventLog.setDescription(action);
        eventLog.setLogDate(Calendar.getInstance().getTime());
        eventLog.setLogUser(currentUser);
        eventLog.setDocType("ACTION");
        eventLog.setHidden(false);
        TEEventLogMapper eventLogMapper = sqlSession.getMapper(TEEventLogMapper.class);
        eventLogMapper.insert(eventLog);
        return eventLog.getID();
    }

    @Override
    @Transactional
    public Integer createStatusEventLog(String currentUser, Integer teId, String newStatus) {
        TEEventLog eventLog = new TEEventLog();
        eventLog.setReferenceID(teId);
        eventLog.setDescription(String.format("TE Status > %s", newStatus));
        eventLog.setLogDate(Calendar.getInstance().getTime());
        eventLog.setLogUser(currentUser);
        eventLog.setDocType("STATUS");
        eventLog.setHidden(false);
        TEEventLogMapper eventLogMapper = sqlSession.getMapper(TEEventLogMapper.class);
        eventLogMapper.insert(eventLog);
        return eventLog.getID();
    }

    @Override
    @Transactional
    public Integer createHoldReasonEventLog(String currentUser, Integer teId, String reason) {
        TEEventLog eventLog = new TEEventLog();
        eventLog.setReferenceID(teId);
        eventLog.setDescription(reason);
        eventLog.setLogDate(Calendar.getInstance().getTime());
        eventLog.setLogUser(currentUser);
        eventLog.setDocType("HOLD_REASON");
        eventLog.setHidden(false);
        TEEventLogMapper eventLogMapper = sqlSession.getMapper(TEEventLogMapper.class);
        eventLogMapper.insert(eventLog);
        return eventLog.getID();
    }

    @Override
    @Transactional
    public EventLogVo createAttachmentEventLog(String currentUser, Integer teId, String desc,
                                               String attachmentPath, String originalFileName) {
        TEEventLog eventLog = new TEEventLog();
        eventLog.setReferenceID(teId);
        eventLog.setDescription(desc);
        eventLog.setLogDate(Calendar.getInstance().getTime());
        eventLog.setLogUser(currentUser);
        eventLog.setDocType("ATTACHMENT");
        eventLog.setAttachment(attachmentPath);
        eventLog.setOriginalFile(originalFileName);
        eventLog.setHidden(false);
        TEEventLogMapper eventLogMapper = sqlSession.getMapper(TEEventLogMapper.class);
        eventLogMapper.insert(eventLog);
        EventLogVoMapper teEventLogMapper = sqlSession.getMapper(EventLogVoMapper.class);
        return teEventLogMapper.fetchEventLogVoById(eventLog.getID());
    }

    @Override
    @Transactional
    public EventLogVo createEventLog(String currentUser, Integer teId, String desc) {
        TEEventLog eventLog = new TEEventLog();
        eventLog.setReferenceID(teId);
        eventLog.setDescription(desc);
        eventLog.setLogDate(Calendar.getInstance().getTime());
        eventLog.setLogUser(currentUser);
        eventLog.setDocType("COMMENTS");
        eventLog.setAttachment(null);
        eventLog.setOriginalFile(null);
        eventLog.setHidden(false);
        TEEventLogMapper eventLogMapper = sqlSession.getMapper(TEEventLogMapper.class);
        eventLogMapper.insert(eventLog);
        EventLogVoMapper teEventLogMapper = sqlSession.getMapper(EventLogVoMapper.class);
        return teEventLogMapper.fetchEventLogVoById(eventLog.getID());
    }

    @Override
    public String saveAttachment(String fileName, InputStream inputStream) throws AppException {
        log.debug("saveAttachment, fileName = {}", fileName);
        String newFileName = UUID.randomUUID().toString().replace("-", "");
        String ext = FilenameUtils.getExtension(fileName);
        Calendar now = Calendar.getInstance();
        DecimalFormat formatter = new DecimalFormat("00");
        String relativePath =
                new StringJoiner("/")
                        .add(formatter.format(now.get(Calendar.YEAR)))
                        .add(formatter.format(now.get(Calendar.MONTH) + 1))
                        .add(newFileName + FilenameUtils.EXTENSION_SEPARATOR + ext)
                        .toString();

        log.debug("generated relative path = {}", fileName);
        String targetPath = new StringJoiner("/").add(gsPath).add(relativePath).toString();
        log.debug("target path = {}", targetPath);
        WritableResource resource = (WritableResource) resourceLoader.getResource(targetPath);
        log.debug("resource exist = {}", resource.exists());

        try (OutputStream os = resource.getOutputStream()) {
            log.debug("file [{}], upload start", targetPath);
            StreamUtils.copy(inputStream, os);
            log.debug("file [{}], upload finished", targetPath);
        } catch (IOException e) {
            log.error("failed to upload file", e);
            throw new AppException("failed to save attachment");
        }

        return relativePath;
    }

    @Override
    public AttachmentVo getAttachment(Integer eventLogId) throws NotFoundException {
        TEEventLogMapper eventLogMapper = sqlSession.getMapper(TEEventLogMapper.class);
        TEEventLog eventLog = eventLogMapper.selectByPrimaryKey(eventLogId).orElse(null);
        if (eventLog == null || StringUtils.isBlank(eventLog.getAttachment())) {
            log.error("failed to find attachment with event log id = {}", eventLogId);
            throw new NotFoundException("failed to find event log");
        }
        String targetPath = new StringJoiner("/").add(gsPath).add(eventLog.getAttachment()).toString();
        log.debug("target path = {}", targetPath);
        GoogleStorageResource resource = (GoogleStorageResource) resourceLoader.getResource(targetPath);
        if (resource.exists()) {
            log.debug(resource.getBlobName());
            AttachmentVo attachmentVo = new AttachmentVo();
            attachmentVo.setOriginalFileName(eventLog.getOriginalFile());
            attachmentVo.setResource(resource);
            return attachmentVo;
        } else {
            log.error("attachment doesn't exist, path = {}", targetPath);
            throw new NotFoundException("attachment doesn't exist");
        }
    }

    @Override
    @Cacheable("smts")
    public List<String> fetchAllSmts() {
        StaffInfoMapper mapper = sqlSession.getMapper(StaffInfoMapper.class);

        return mapper.select(s -> s.leftJoin(staffGroup)
                        .on(StaffInfoDynamicSqlSupport.loginName, equalTo(StaffGroupDynamicSqlSupport.loginName))
                        .where(StaffGroupDynamicSqlSupport.groupID, isEqualTo(USER_GROUP_ID_SMT))
                        .and(
                                StaffInfoDynamicSqlSupport.dateQuit,
                                isNull(),
                                or(StaffInfoDynamicSqlSupport.dateQuit, isGreaterThan(new Date())))
                ).stream()
                .map(StaffInfo::getLoginName)
                .collect(Collectors.toList());
    }


}
