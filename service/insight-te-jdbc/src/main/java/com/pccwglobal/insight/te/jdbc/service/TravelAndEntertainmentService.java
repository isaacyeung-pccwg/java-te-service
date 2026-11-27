package com.pccwglobal.insight.te.jdbc.service;

import com.pccwglobal.insight.te.common.exception.AppException;
import com.pccwglobal.insight.te.common.exception.NotFoundException;
import com.pccwglobal.insight.te.common.exception.UnauthorizedException;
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
import com.pccwglobal.insight.te.common.vo.SearchResultVo;
import com.pccwglobal.insight.te.common.vo.StaffInfoVo;
import com.pccwglobal.insight.te.common.vo.StaffRegionVo;
import com.pccwglobal.insight.te.common.vo.TitleVo;
import com.pccwglobal.insight.te.common.vo.TravelAndEntertainmentVo;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import org.springframework.lang.NonNull;
import org.springframework.transaction.annotation.Transactional;

public interface TravelAndEntertainmentService {

  SearchResultVo fetchActionItemsForUser(String login, QueryCriteria criteria);

  SearchResultVo fetchTECreatedByUser(String login, QueryCriteria criteria);

  SearchResultVo fetchTEPendingApprovalByUser(String login, QueryCriteria criteria);

  SearchResultVo fetchTEOfAnyUser(String login, QueryCriteria criteria);

  TravelAndEntertainmentVo fetchTEById(String login, int id);

  TravelAndEntertainmentVo fetchTEByRefNo(String login, String refNo);

  List<RelatedTravelAndEntertainmentVo> fetchRelatedTE(String login, Integer masterId);

  RelatedTravelAndEntertainmentVo fetchMasterTE(String login, Integer masterId);

  List<ApproverVo> fetchApprovers(String login);

  List<SalesApproverVo> fetchSalesApprovers(String login);

  StaffInfoVo fetchStaffInfoByLogin(String login);

  List<StaffInfoVo> fetchStaffInfosByLogin(List<String> logins);

  CompanyEntityVo fetchCompanyEntityByCode(String companyCode);

  CountryVo fetchCountryById(@NonNull String id);

  List<GenericCodeVo> fetchGenericCodes(
      String codeType, String codeCat, String filterCode, String codeSubCat);

  List<GenericCodeVo> fetchGenericCodesOfJoinEventReason();

  List<GenericCodeVo> fetchGenericCodesOfApprovalStatus(String username);

  List<GenericCodeVo> fetchGenericCodesOfApprovalStatus();

  List<CountryVo> fetchAllCountries();

  List<CityVo> fetchAllCities();

  List<SalesRegionVo> fetchAllSalesRegions();

  List<StaffRegionVo> fetchAllStaffRegions();

  List<StaffRegionVo> fetchStaffRegionsByType(String type);

  List<EventVo> fetchAvailableEventsOfRecentYears(String login, int years);

  List<EventVo> fetchAllEventsOfRecentYears(String login, int years);

  List<JoinEventVo> fetchJoiningEventsByTEID(int teId);

  TitleVo fetchTitleById(@NonNull String id);

  DepartmentVo fetchDepartmentById(String id);

  CurrentUserVo fetchCurrentUserByLogin(String login);

  List<GroupVo> fetchGroupsByLogin(String login);

  List<StaffInfoVo> fetchPeopleByPartialMatch(String login, String search);

  List<RelatedTravelAndEntertainmentVo> fetchDirectSubTEsByMasterId(String login, Integer masterId);

  GenericCodeVo fetchGenericCodesOfApprovalStatusByCodeValue(String codeValue);

  CityVo fetchCityByCode(String code);

  List<ReportingLevelVo> fetchReportingLevelsByRegionID(String login, String regionId);

  List<ReportingLevelVo> fetchReportingLevelsByStaffRegionType(String login, String type);

  TravelAndEntertainmentVo createTE(String login, TravelAndEntertainmentVo te) throws Exception;

  TravelAndEntertainmentVo updateTE(String login, Integer id, TravelAndEntertainmentVo travel)
      throws Exception;

  TravelAndEntertainmentVo submitTE(String login, Integer id, TravelAndEntertainmentVo te)
      throws Exception;

  TravelAndEntertainmentVo cancelTE(String login, Integer id)
      throws NotFoundException, UnauthorizedException;

  TravelAndEntertainmentVo approveTE(String login, Integer id)
      throws NotFoundException, UnauthorizedException;

  TravelAndEntertainmentVo holdTE(String login, Integer id, String reason) throws Exception;

  TravelAndEntertainmentVo denyTE(String login, Integer id) throws Exception;

  ApproverVo fetchCEOApprover(String login);
  
  ExchangeVo fetchExchangeRate(String from, String to);

  List<ApproverVo> fetchGroupApprovers();

  //to check
  Boolean isPrereleaseUser(String username);

  List<EventLogVo> fetchEventLogsByTeId(Integer teId);

  Integer createActionEventLog(String currentUser, Integer teId, String action);

  Integer createStatusEventLog(String currentUser, Integer teId, String newStatus);

  Integer createHoldReasonEventLog(String currentUser, Integer teId, String reason);

  EventLogVo createAttachmentEventLog(String currentUser, Integer teId, String desc,
      String attachmentPath, String originalFileName);

  @Transactional
  EventLogVo createEventLog(String currentUser, Integer teId, String desc);

  String saveAttachment(String fileName, InputStream inputStream) throws IOException, AppException;

  AttachmentVo getAttachment(Integer eventLogId) throws NotFoundException;

  List<String> fetchAllSmts();
}
