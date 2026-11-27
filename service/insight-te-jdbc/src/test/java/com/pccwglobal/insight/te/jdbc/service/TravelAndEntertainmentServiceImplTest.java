package com.pccwglobal.insight.te.jdbc.service;

import com.pccwglobal.insight.te.common.exception.UnauthorizedException;
import com.pccwglobal.insight.te.common.vo.*;
import com.pccwglobal.insight.te.common.vo.QueryCriteria.QueryCriteriaBuilder;
import com.pccwglobal.insight.te.jdbc.mapper.ApproveOverseaTravelMapper;
import org.apache.ibatis.session.SqlSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.mockito.Mock;
import org.mybatis.spring.boot.test.autoconfigure.AutoConfigureMybatis;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ResourceLoader;
import org.springframework.test.util.ReflectionTestUtils;
import org.thymeleaf.ITemplateEngine;

import java.text.ParseException;
import java.util.Collections;
import java.util.List;

import static com.pccwglobal.insight.te.common.constant.Constant.*;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@AutoConfigureMybatis
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@TestMethodOrder(MethodOrderer.Alphanumeric.class)
class TravelAndEntertainmentServiceImplTest {

  private NotificationServiceImpl notificationService;

  @Mock
  private EmailService emailService;

  private TravelAndEntertainmentService service;

  @Autowired private SqlSession sqlSession;

  @Autowired private ITemplateEngine templateEngine;

  @Autowired private ReportService reportService;

  @Autowired private ResourceLoader resourceLoader;

  @Autowired private ApproveOverseaTravelMapper approveOverseaTravelMapper;

  @BeforeEach
  void setUp() {
    notificationService = new NotificationServiceImpl(sqlSession, templateEngine, emailService, reportService);
    ReflectionTestUtils.setField(
        notificationService, "appUrlPrefix", "http://localhost:8080/Insight-2.0-te-ui/#/te/");

    service = new TravelAndEntertainmentServiceImpl(sqlSession, notificationService, resourceLoader, approveOverseaTravelMapper);
  }

  @Test
  void fetchActionItemsForUser() throws ParseException {

    // To test with non existing user with criteria null
    SearchResultVo result = service.fetchActionItemsForUser("test", null);
    assertNotNull(result);
    assertEquals(0, result.getTotalCount());
    assertEquals(0, result.getData().size());

    // To test with existing user with criteria null
    SearchResultVo result1 =
        service.fetchActionItemsForUser(
            "klaw", QueryCriteriaBuilder.aQueryCriteria().withFormStatus(STATUS_SAVED).build());
    assertNotNull(result1);
    assertEquals(0, result1.getTotalCount());
    assertEquals(0, result1.getData().size());

    // To test with existing user and criteria with fromdate and todate parameters
    SearchResultVo result2 =
        service.fetchActionItemsForUser(
            "QCRequester1",
            QueryCriteriaBuilder.aQueryCriteria()
                .withApproverLogin("123")
                .withDateFrom("2019-09-30")
                .withDateTo("2019-10-02")
                .build());
    assertNotNull(result2);
    assertEquals(0, result2.getTotalCount());
    assertEquals(0, result2.getData().size());

    // To test with existing user and criteria with reference number parameter.
    SearchResultVo result3 =
        service.fetchActionItemsForUser(
            "klaw", QueryCriteriaBuilder.aQueryCriteria().withRefNo("TE121471").build());
    assertNotNull(result3);
    assertEquals(0, result3.getTotalCount());
    assertEquals(0, result3.getData().size());

    // To test with existing user and criteria with reference number parameter value not in the
    // table
    SearchResultVo resultVo =
        service.fetchActionItemsForUser(
            "aleung2", QueryCriteriaBuilder.aQueryCriteria().withRefNo("123").build());
    assertNotNull(resultVo);
    assertEquals(0, resultVo.getTotalCount());
    assertEquals(0, resultVo.getData().size());

    // To test with existing user and criteria with country parameter.
    SearchResultVo resultVoCountry =
        service.fetchActionItemsForUser(
            "klaw", QueryCriteriaBuilder.aQueryCriteria().withCountryId("HKG").build());
    assertNotNull(resultVoCountry);
    assertEquals(0, resultVoCountry.getTotalCount());
    assertEquals(0, resultVoCountry.getData().size());

    //// To test with existing user and criteria with travel class parameter.
    SearchResultVo resultVoTravelClass =
        service.fetchActionItemsForUser(
            "QCRequester1",
            QueryCriteriaBuilder.aQueryCriteria()
                .withTravelClass("Economy")
                .withSortBy("dest1")
                .build());
    assertNotNull(resultVoTravelClass);
    assertEquals(0, resultVoTravelClass.getTotalCount());
    assertEquals(0, resultVoTravelClass.getData().size());

    SearchResultRecordVo previous = null;
    for (SearchResultRecordVo record : resultVoCountry.getData()) {
      if (previous == null) {
        previous = record;
      } else {
        assertTrue(
            previous
                    .getDestinationCountries()
                    .get(0)
                    .getID()
                    .compareToIgnoreCase(record.getDestinationCountries().get(0).getID())
                <= 0);
        previous = record;
      }
    }

    // To test with existing user and criteria with form status parameter.
    SearchResultVo resultVoFormStatus =
        service.fetchActionItemsForUser(
            "klaw", QueryCriteriaBuilder.aQueryCriteria().withFormStatus(STATUS_APPROVED).build());
    assertNotNull(resultVoFormStatus);
    assertEquals(0, resultVoFormStatus.getTotalCount());
    assertEquals(0, resultVoFormStatus.getData().size());

    // To test with existing user and criteria with multiple parameter i.e. form status, travel
    // class and country.
    SearchResultVo resultVoMultiple =
        service.fetchActionItemsForUser(
            "QCRequester1",
            QueryCriteriaBuilder.aQueryCriteria()
                .withFormStatus(STATUS_AWAITING_APPROVAL)
                .withTravelClass("Economy")
                .withCountryId("HKG")
                .build());
    assertNotNull(resultVoMultiple);
    assertEquals(0, resultVoMultiple.getTotalCount());
    assertEquals(0, resultVoMultiple.getData().size());
  }

  @Test
  void searchResultCanBeSortedByCountryName() {
    SearchResultVo result =
        service.fetchActionItemsForUser(
            "QCRequester1",
            QueryCriteriaBuilder.aQueryCriteria().withSortBy("country.countryName").build());
    assertNotNull(result);
    assertEquals(0, result.getTotalCount());
  }

  @Test
  void searchResultCanBeSortedByStatusDescription() {
    SearchResultVo result =
        service.fetchActionItemsForUser(
            "QCRequester1",
            QueryCriteriaBuilder.aQueryCriteria().withSortBy("gc.Description").build());
    assertNotNull(result);
    assertEquals(0, result.getTotalCount());
  }

  @Test
  void fetchTECreatedByUser() throws ParseException {

    // To test with non existing user and criteria null.
    SearchResultVo result = service.fetchTECreatedByUser("test", null);
    assertNotNull(result);
    assertEquals(0, result.getTotalCount());
    assertEquals(0, result.getData().size());

    // To test with existing user and criteria null.
    SearchResultVo result2 = service.fetchTECreatedByUser("klaw", null);
    assertNotNull(result2);
    assertEquals(1, result2.getTotalCount());
    assertEquals(1, result2.getData().size());

    // This is expected as approver is not one of the filters taken care of by this method
    SearchResultVo result3 =
        service.fetchTECreatedByUser(
            "klaw",
            QueryCriteria.QueryCriteriaBuilder.aQueryCriteria()
                .withDateFrom("2019-10-11")
                .withDateTo("2019-10-30")
                .build());
    assertNotNull(result3);
    assertEquals(1, result3.getTotalCount());
    assertEquals(1, result3.getData().size());

    // To test with existing user and criteria with reference number parameter not in the table.
    SearchResultVo result4 =
        service.fetchTECreatedByUser(
            "klaw", QueryCriteria.QueryCriteriaBuilder.aQueryCriteria().withRefNo("123").build());
    assertNotNull(result4);
    assertEquals(0, result4.getTotalCount());
    assertEquals(0, result4.getData().size());

    // To test with existing user and criteria with reference number parameter.
    SearchResultVo result5 =
        service.fetchTECreatedByUser(
            "aleung2",
            QueryCriteria.QueryCriteriaBuilder.aQueryCriteria().withRefNo("TE121470").build());
    assertNotNull(result4);
    assertEquals(1, result5.getTotalCount());
    assertEquals(1, result5.getData().size());

    // To test with existing user and criteria with country parameter.
    SearchResultVo resultVoCountry1 =
        service.fetchTECreatedByUser(
            "klaw",
            QueryCriteria.QueryCriteriaBuilder.aQueryCriteria().withCountryId("HKG").build());
    assertNotNull(resultVoCountry1);
    assertEquals(1, resultVoCountry1.getTotalCount());
    assertEquals(1, resultVoCountry1.getData().size());

    // To test with existing user and criteria with form status parameter.
    SearchResultVo resultVoFormStatus1 =
        service.fetchTECreatedByUser(
            "klaw",
            QueryCriteria.QueryCriteriaBuilder.aQueryCriteria()
                .withFormStatus(STATUS_APPROVED)
                .build());
    assertNotNull(resultVoFormStatus1);
    assertEquals(0, resultVoFormStatus1.getTotalCount());
    assertEquals(0, resultVoFormStatus1.getData().size());

    // To test with existing user and criteria with multiple parameter i.e. form status, travel
    // class, country.
    SearchResultVo resultVoMultiple =
        service.fetchActionItemsForUser(
            "QCRequester1",
            QueryCriteria.QueryCriteriaBuilder.aQueryCriteria()
                .withFormStatus(STATUS_CANCELLED)
                .withTravelClass("Economy")
                .withCountryId("HKG")
                .withSortBy("dest1")
                .build());
    assertNotNull(resultVoMultiple);
    assertEquals(0, resultVoMultiple.getTotalCount());
    assertEquals(0, resultVoMultiple.getData().size());
  }

  @Test
  void fetchTEPendingApprovalByUser() throws ParseException {

    // To test with existing user who is not an approver and criteria null.
    SearchResultVo result = service.fetchTEPendingApprovalByUser("klaw", null);
    assertNotNull(result);
    assertEquals(0, result.getTotalCount());
    assertEquals(0, result.getData().size());

    // To test with existing user who is an approver and criteria null.
    SearchResultVo result1 = service.fetchTEPendingApprovalByUser("QCApprover1", null);
    assertNotNull(result1);
    assertEquals(6, result1.getTotalCount());
    assertEquals(6, result1.getData().size());

    // To test with existing user who is an approver and criteria with country parameter.
    SearchResultVo result2 =
        service.fetchTEPendingApprovalByUser(
            "QCApprover1",
            QueryCriteria.QueryCriteriaBuilder.aQueryCriteria().withCountryId("HKG").build());
    assertNotNull(result2);
    assertEquals(4, result2.getTotalCount());
    assertEquals(4, result2.getData().size());

    // To test with existing user who is an approver and criteria with travel class parameter.
    SearchResultVo resultVoTravelClass2 =
        service.fetchTEPendingApprovalByUser(
            "QCApprover1",
            QueryCriteria.QueryCriteriaBuilder.aQueryCriteria().withTravelClass("First").build());
    assertNotNull(resultVoTravelClass2);
    assertEquals(0, resultVoTravelClass2.getTotalCount());
    assertEquals(0, resultVoTravelClass2.getData().size());

    // To test with existing user who is an approver and criteria with form status parameter.
    SearchResultVo resultVoFormStatus2 =
        service.fetchTEPendingApprovalByUser(
            "QCApprover1",
            QueryCriteria.QueryCriteriaBuilder.aQueryCriteria()
                .withFormStatus(STATUS_APPROVED)
                .build());
    assertNotNull(resultVoFormStatus2);
    assertEquals(0, resultVoFormStatus2.getTotalCount());
    assertEquals(0, resultVoFormStatus2.getData().size());

    // To test with existing user who is an approver and criteria with multiple parameters i.e.
    // approver login, travel class.
    SearchResultVo resultVoMultiple1 =
        service.fetchTEPendingApprovalByUser(
            "QCApprover1",
            QueryCriteria.QueryCriteriaBuilder.aQueryCriteria()
                .withSalesApproverLogin("QCApprover1")
                .withCountryId("CHN")
                .build());

    assertNotNull(resultVoMultiple1);
    assertEquals(1, resultVoMultiple1.getTotalCount());
    assertEquals(1, resultVoMultiple1.getData().size());

    // To test with existing user who is an approver and criteria with multiple parameters i.e.
    // approver login, travel class,form status.
    SearchResultVo resultVoMultiple2 =
        service.fetchTEPendingApprovalByUser(
            "QCApprover1",
            QueryCriteria.QueryCriteriaBuilder.aQueryCriteria()
                .withApproverLogin("QCApprover1")
                .withTravelClass("Economy")
                .withFormStatus(STATUS_SAVED)
                .build());

    assertNotNull(resultVoMultiple2);
    assertEquals(0, resultVoMultiple2.getTotalCount());
    assertEquals(0, resultVoMultiple2.getData().size());

    SearchResultVo resultVoRegion =
        service.fetchTEPendingApprovalByUser(
            "QCApprover1",
            QueryCriteria.QueryCriteriaBuilder.aQueryCriteria().withRegion("HTM").build());

    assertNotNull(resultVoRegion);
    assertEquals(6, resultVoRegion.getTotalCount());
    assertEquals(6, resultVoRegion.getData().size());

    // To test with existing user who is an approver and criteria with multiple parameters i.e.
    // fromdate, todate, and salesapproverlogin.
    SearchResultVo resultVoMultiple6 =
        service.fetchTEOfAnyUser(
            "QCApprover1",
            QueryCriteria.QueryCriteriaBuilder.aQueryCriteria()
                .withDateFrom("2018-08-01")
                .withDateTo("2018-11-05")
                .build());

    assertNotNull(resultVoMultiple6);
    assertEquals(4, resultVoMultiple6.getTotalCount());
    assertEquals(4, resultVoMultiple6.getData().size());
  }

  @Test
  void fetchTEOfAnyUser() throws ParseException {

    // To test with existing user and criteria with another requester login parameter.
    SearchResultVo result =
        service.fetchTEOfAnyUser(
            "klaw",
            QueryCriteria.QueryCriteriaBuilder.aQueryCriteria()
                .withRequesterLogin("QCRequester1")
                .build());
    assertNotNull(result);
    assertEquals(10, result.getTotalCount());
    assertEquals(10, result.getData().size());

    // To test with existing user and criteria with country parameter.
    SearchResultVo resultVoCountry2 =
        service.fetchTEOfAnyUser(
            "klaw",
            QueryCriteria.QueryCriteriaBuilder.aQueryCriteria().withCountryId("HKG").build());
    assertNotNull(resultVoCountry2);
    assertEquals(8, resultVoCountry2.getTotalCount());
    assertEquals(8, resultVoCountry2.getData().size());

    // To test with existing user and criteria with travel class parameter.
    SearchResultVo resultVoTravelClass3 =
        service.fetchTEOfAnyUser(
            "QCRequester1",
            QueryCriteria.QueryCriteriaBuilder.aQueryCriteria().withTravelClass("Economy").build());
    assertNotNull(resultVoTravelClass3);
    assertEquals(12, resultVoTravelClass3.getTotalCount());
    assertEquals(12, resultVoTravelClass3.getData().size());

    // To test with existing user and criteria with form status parameter.
    SearchResultVo resultVoFormStatus3 =
        service.fetchTEOfAnyUser(
            "klaw",
            QueryCriteria.QueryCriteriaBuilder.aQueryCriteria()
                .withFormStatus(STATUS_AWAITING_APPROVAL)
                .build());
    assertNotNull(resultVoFormStatus3);
    assertEquals(6, resultVoFormStatus3.getTotalCount());
    assertEquals(6, resultVoFormStatus3.getData().size());

    // To test with existing user and criteria with multiple parameters i.e. travel class, country.
    SearchResultVo resultVoMultiple3 =
        service.fetchTEOfAnyUser(
            "klaw",
            QueryCriteria.QueryCriteriaBuilder.aQueryCriteria()
                .withTravelClass("Economy")
                .withCountryId("HKG")
                .build());

    // To test with existing user and criteria with multiple parameters i.e. approver login, form
    // status.
    assertNotNull(resultVoMultiple3);
    assertEquals(8, resultVoMultiple3.getTotalCount());
    assertEquals(8, resultVoMultiple3.getData().size());

    SearchResultVo resultVoMultiple4 =
        service.fetchTEOfAnyUser(
            "QCApprover1",
            QueryCriteria.QueryCriteriaBuilder.aQueryCriteria()
                .withApproverLogin("QCApprover1")
                .withFormStatus(STATUS_AWAITING_APPROVAL)
                .build());

    // To test with existing user and criteria with multiple parameters i.e. fromdate, todate,
    // country.
    assertNotNull(resultVoMultiple4);
    assertEquals(5, resultVoMultiple4.getTotalCount());
    assertEquals(5, resultVoMultiple4.getData().size());

    SearchResultVo resultVoMultiple5 =
        service.fetchTEOfAnyUser(
            "QCRequester1",
            QueryCriteria.QueryCriteriaBuilder.aQueryCriteria()
                .withDateFrom("2018-08-01")
                .withDateTo("2018-11-05")
                .withCountryId("HKG")
                .build());

    assertNotNull(resultVoMultiple5);
    assertEquals(2, resultVoMultiple5.getTotalCount());
    assertEquals(2, resultVoMultiple5.getData().size());
  }

  // To test method to fetch te by id
  @Test
  void fetchTEById() {
    TravelAndEntertainmentVo travelAndEntertainmentVo = service.fetchTEById("QCRequester1", 121513);
    assertNotNull(travelAndEntertainmentVo);
  }

  // To test the method to fetch TE based on requester login and reference no.
  @Test
  void fetchTEByRefNo() {
    TravelAndEntertainmentVo te = service.fetchTEByRefNo("QCRequester1", "TE121380");
    assertNotNull(te);
  }

  // To test the method to get Oversea Travel's ID and Reference No if MasterOT is equal to refNo.
  @Test
  void getFetchRelatedTEInfo() {
    Integer Id = 1;
    List<RelatedTravelAndEntertainmentVo> list = service.fetchRelatedTE("", Id);

    assertNotNull(list);
    assertEquals(1, list.size());
  }

  // To test the method to fetch Approvers
  @Test
  void fetchApprovers() {
    List<ApproverVo> approverVos = service.fetchApprovers("QCApprover1");

    assertNotNull(approverVos);
    assertEquals(2, approverVos.size());
  }

  // To test the method to fetch all Sales Approvers based on login
  @Test
  void testFetchSalesApprovers() {
    List<SalesApproverVo> salesApproverVos = service.fetchSalesApprovers("ronnie");

    assertNotNull(salesApproverVos);
    assertEquals(2, salesApproverVos.size());
  }

  // To test the method to fetch all CEO Approvers based om login
  @Test
  void fetchCEOApprover() {
    ApproverVo approverVo = service.fetchCEOApprover("marc");
    assertNotNull(approverVo);
  }

  // To test the method to get staff information by Login.
  @Test
  void getFetchStaffInfosByLogin() {
    List<StaffInfoVo> staffInfoVo =
        service.fetchStaffInfosByLogin(Collections.singletonList("klaw"));

    assertNotNull(staffInfoVo);
    assertEquals(1, staffInfoVo.size());
  }

  // To Test the method to get company entity by code
  @Test
  void fetchCompanyEntityByCode() {
    CompanyEntityVo companyEntityVo = service.fetchCompanyEntityByCode("005");
    assertNotNull(companyEntityVo);
  }

  // To test the method to get the generic code based on different parameter.
  @Test
  void getGenericCodes() {
    List<GenericCodeVo> codes = service.fetchGenericCodes(null, null, null, null);
    assertNotNull(codes);
    assertEquals(12, codes.size());
  }

  // To test the method to get generic code based on join event reason.
  @Test
  void getGenericCodesOfJoinEventReason() {
    List<GenericCodeVo> genericCodeVos = service.fetchGenericCodesOfJoinEventReason();

    assertNotNull(genericCodeVos);
    assertEquals(5, genericCodeVos.size());
  }

  // To test the method to get generic code based on approval status.
  @Test
  void getGenericCodesOfApprovalStatus() {
    List<GenericCodeVo> genericCodeVos1 = service.fetchGenericCodesOfApprovalStatus();

    assertNotNull(genericCodeVos1);
    assertEquals(7, genericCodeVos1.size());
  }

  // To test the method to get all countries.
  @Test
  void getCountries() {
    List<CountryVo> countries = service.fetchAllCountries();
    assertNotNull(countries);
    assertEquals(241, countries.size());
  }

  // To test the method to get all cities.
  @Test
  void getCities() {
    List<CityVo> cities = service.fetchAllCities();
    assertNotNull(cities);
    assertEquals(67, cities.size());
  }

  // To test the method to get all sales regions
  @Test
  void getSalesRegion() {
    List<SalesRegionVo> salesRegionVos = service.fetchAllSalesRegions();

    assertNotNull(salesRegionVos);
    assertEquals(12, salesRegionVos.size());
  }

  // To test the method to get all regions.
  @Test
  void getStaffRegions() {
    List<StaffRegionVo> regions = service.fetchAllStaffRegions();
    assertNotNull(regions);
    assertEquals(6, regions.size());
  }

  // To test method to get staff region by type
  @Test
  void fetchStaffRegionsByType() {
    List<StaffRegionVo> staffRegionVos = service.fetchStaffRegionsByType("BTNA");

    assertNotNull(staffRegionVos);
    assertEquals(1, staffRegionVos.size());
  }

  // To test the method to fetch event based on login
//  @Test
  void fetchAvailableEventsOfRecentYears() {
    List<EventVo> list = service.fetchAvailableEventsOfRecentYears("klaw", 1);
    assertNotNull(list);
//    assertEquals(1, list.size());
  }

  // To test the method to fetch event based on TEID.
  @Test
  void fetchJoiningEventsByTEID() {
    List<JoinEventVo> joinEventVos = service.fetchJoiningEventsByTEID(108955);

    assertNotNull(joinEventVos);
    assertEquals(3, joinEventVos.size());
  }

  // To test the method to fetch title by ID.
  @Test
  void testFetchTitleById() {
    TitleVo titleVo = service.fetchTitleById("01S");
    assertNotNull(titleVo);
  }

  // To test the method to fetch department by ID.
  @Test
  void testFetchDepartmentById() {
    DepartmentVo departmentVo = service.fetchDepartmentById("IT");
    assertNotNull(departmentVo);
  }

  // To test the method to fetch current user by login.
  @Test
  void testFetchCurrentUserByLogin() {
    CurrentUserVo currentUserVo = service.fetchCurrentUserByLogin("klaw");
    assertNotNull(currentUserVo);
  }

  // To test the method to fetch group by login
  @Test
  void fetchGroupsByLogin() {
    List<GroupVo> groupVos = service.fetchGroupsByLogin("QCRequester1");

    assertNotNull(groupVos);
    assertEquals(4, groupVos.size());
  }

  // To test the method to fetch TE by masterID
  @Test
  void fetchDirectSubTEsByMasterId() {
    List<RelatedTravelAndEntertainmentVo> relatedTravelAndEntertainmentVos =
        service.fetchDirectSubTEsByMasterId("QCRequester1", 121490);

    assertNotNull(relatedTravelAndEntertainmentVos);
    assertEquals(1, relatedTravelAndEntertainmentVos.size());
  }

  // To test the method to fetch generic code approval status by Code value
  @Test
  void fetchGenericCodesOfApprovalStatusByCodeValue() {
    GenericCodeVo genericCodeVo = service.fetchGenericCodesOfApprovalStatusByCodeValue("A");

    assertNotNull(genericCodeVo);
  }

  // To test city by code
  @Test
  void fetchCityByCode() {
    CityVo cityVo = service.fetchCityByCode("BAL");

    assertNotNull(cityVo);
  }

  // To test the method to fetch reporting level by staff Region Type
  @Test
  void fetchReportingLevelsByRegionID() {
    List<ReportingLevelVo> reportingLevelVos =
        service.fetchReportingLevelsByRegionID("QCRequester1", "ACT");

    assertNotNull(reportingLevelVos);
    assertEquals(1, reportingLevelVos.size());
  }

  // To test the method to fetch reporting level by staff Region Type
  @Test
  void fetchReportingLevelsByStaffRegionType() {
    List<ReportingLevelVo> reportingLevelVos =
        service.fetchReportingLevelsByStaffRegionType("QCRequester1", "ACT");

    assertNotNull(reportingLevelVos);
    assertEquals(2, reportingLevelVos.size());
  }

  // To Test the Save TE function

//  @Test
//  void createTE() throws Exception {
//    TravelAndEntertainmentVo travelAndEntertainmentVo = new TravelAndEntertainmentVo();
//
//    String masterOTId = "";
//    Date reqDate = new Date();
//    String createdBy_ = "QCRequester2";
//    String requestor = "QCRequester2";
//    String position = "Team Leader";
//    String department = "FIN";
//    String localCcy = "HKD";
//    String travelClass = "First";
//    Date datefrom1 = new Date();
//    Date dateto1 = new Date();
//    String dest1 = "CHN";
//    String city1 = "Shenzhen";
//    Double flight1 = 2.50;
//    String reason1 = "no reason";
//    String contact1 = "Choa";
//    Double hotelch1 = 0.00;
//    Double airfare1 = 0.00;
//    Double entertainment1 = 0.00;
//    Double inlandexp1 = 0.00;
//    Double recreatexp1 = 0.00;
//    Double selfmealexp1 = 0.00;
//    Double othertravlexp1 = 0.00;
//    Date datefrom2 = new Date();
//    Date dateto2 = new Date();
//    String dest2 = "CHN";
//    String city2 = "Shenzhen";
//    Double flight2 = 2.50;
//    String reason2 = "no reason";
//    String contact2 = "Choa";
//    Double hotelch2 = 0.00;
//    Double airfare2 = 0.00;
//    Double entertainment2 = 0.00;
//    Double inlandexp2 = 0.00;
//    Double recreatexp2 = 0.00;
//    Double selfmealexp2 = 0.00;
//    Double othertravlexp2 = 0.00;
//    Date datefrom3 = new Date();
//    Date dateto3 = new Date();
//    String dest3 = "CHN";
//    String city3 = "Shenzhen";
//    Double flight3 = 2.50;
//    String reason3 = "no reason";
//    String contact3 = "Choa";
//    Double hotelch3 = 0.00;
//    Double airfare3 = 0.00;
//    Double entertainment3 = 0.00;
//    Double inlandexp3 = 0.00;
//    Double recreatexp3 = 0.00;
//    Double selfmealexp3 = 0.00;
//    Double othertravlexp3 = 0.00;
//    String coverDuty = "deepak";
//    Short noofapprovers = 2;
//    String apporver1 = "John Doe";
//    Date date1 = new Date();
//    String status1 = STATUS_APPROVED;
//    String apporver2 = "John Doe";
//    Date date2 = new Date();
//    String status2 = STATUS_DENIED;
//    String apporver3 = "John Doe";
//    Date date3 = new Date();
//    String status3 = STATUS_AWAITING_APPROVAL;
//    String salesApporver = "John Doe";
//    Date date4 = new Date();
//    String status4 = STATUS_APPROVED;
//    String bucfo = "John Doe";
//    Date date5 = new Date();
//    String status5 = STATUS_APPROVED;
//    String ceo = "John Doe";
//    Date date6 = new Date();
//    String status6 = STATUS_APPROVED;
//    String processedBy = "Joe";
//    Date processDate = new Date();
//    String processStatus = "0";
//    String formStatus = STATUS_APPROVED;
//    Integer appr1 = 0;
//    Integer apprn = 0;
//    Integer proc1 = 0;
//    Integer procn = 0;
//    String holdReason = "none";
//    String otherExpenseDesc = "test";
//    String addRemark = "Test";
//
//    travelAndEntertainmentVo.setReqDate(reqDate);
//    travelAndEntertainmentVo.setCreatedBy(createdBy_);
//    travelAndEntertainmentVo.setRequester(requestor);
//    travelAndEntertainmentVo.setPosition(position);
//    travelAndEntertainmentVo.setDepartment(department);
//    travelAndEntertainmentVo.setLocalCcy(localCcy);
//    travelAndEntertainmentVo.setTravelClass(travelClass);
//
//    DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
//    List<TravelPlanVo> list = new ArrayList<TravelPlanVo>();
//
//    TravelPlanVo travelPlanVo1 = new TravelPlanVo();
//
//    travelPlanVo1.setFrom(df.format(datefrom1));
//    travelPlanVo1.setTo(df.format(dateto1));
//    travelPlanVo1.setDest(dest1);
//    travelPlanVo1.setCity(city1);
//    travelPlanVo1.setFlightHour(flight1.floatValue());
//    travelPlanVo1.setReason(reason1);
//    travelPlanVo1.setContact(contact1);
//    travelPlanVo1.setHotelAndTax(hotelch1.floatValue());
//    travelPlanVo1.setAirFare(airfare1.floatValue());
//    travelPlanVo1.setEntertainment(entertainment1.floatValue());
//    travelPlanVo1.setRecreationalExpense(recreatexp1.floatValue());
//    travelPlanVo1.setDailyRegularExpense(selfmealexp1.floatValue());
//    travelPlanVo1.setOtherExpense(othertravlexp1.floatValue());
//    travelPlanVo1.setOtherTravelFare(inlandexp1.floatValue());
//
//    list.add(travelPlanVo1);
//
//    TravelPlanVo travelPlanVo2 = new TravelPlanVo();
//    travelPlanVo2.setFrom(df.format(datefrom2));
//    travelPlanVo2.setTo(df.format(dateto2));
//    travelPlanVo2.setDest(dest2);
//    travelPlanVo2.setCity(city2);
//    travelPlanVo2.setFlightHour(flight2.floatValue());
//    travelPlanVo2.setReason(reason2);
//    travelPlanVo2.setContact(contact2);
//    travelPlanVo2.setHotelAndTax(hotelch2.floatValue());
//    travelPlanVo2.setAirFare(airfare2.floatValue());
//    travelPlanVo2.setEntertainment(entertainment2.floatValue());
//    travelPlanVo2.setRecreationalExpense(recreatexp2.floatValue());
//    travelPlanVo2.setDailyRegularExpense(selfmealexp2.floatValue());
//    travelPlanVo2.setOtherExpense(othertravlexp2.floatValue());
//    travelPlanVo2.setOtherTravelFare(inlandexp2.floatValue());
//
//    list.add(travelPlanVo2);
//
//    TravelPlanVo travelPlanVo3 = new TravelPlanVo();
//    travelPlanVo3.setFrom(df.format(datefrom3));
//    travelPlanVo3.setTo(df.format(dateto3));
//    travelPlanVo3.setDest(dest3);
//    travelPlanVo3.setCity(city3);
//    travelPlanVo3.setFlightHour(flight3.floatValue());
//    travelPlanVo3.setReason(reason3);
//    travelPlanVo3.setContact(contact3);
//    travelPlanVo3.setHotelAndTax(hotelch3.floatValue());
//    travelPlanVo3.setAirFare(airfare3.floatValue());
//    travelPlanVo3.setEntertainment(entertainment3.floatValue());
//    travelPlanVo3.setRecreationalExpense(recreatexp3.floatValue());
//    travelPlanVo3.setDailyRegularExpense(selfmealexp3.floatValue());
//    travelPlanVo3.setOtherExpense(othertravlexp3.floatValue());
//    travelPlanVo3.setOtherTravelFare(inlandexp3.floatValue());
//
//    list.add(travelPlanVo3);
//
//    travelAndEntertainmentVo.setTravelPlans(list);
//
//    travelAndEntertainmentVo.setOthrExpDesc(otherExpenseDesc);
//    travelAndEntertainmentVo.setCoverDuty(coverDuty);
//    travelAndEntertainmentVo.setAddRemark(addRemark);
//
//    List<ApproverVo> approverVoList = new ArrayList<ApproverVo>();
//    GenericCodeVo genericCodeVo = new GenericCodeVo();
//    DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//
//    ApproverVo approverVo1 = new ApproverVo();
//    approverVo1.setLoginName(apporver1);
//    approverVo1.setActionDateTime(dateFormat.format(date1));
//    approverVo1.setApprovalStatus(genericCodeVo.withCodeValue(status1));
//
//    approverVoList.add(approverVo1);
//
//    ApproverVo approverVo2 = new ApproverVo();
//    approverVo2.setLoginName(apporver2);
//    approverVo2.setActionDateTime(dateFormat.format(date2));
//    approverVo2.setApprovalStatus(genericCodeVo.withCodeValue(status2));
//
//    approverVoList.add(approverVo2);
//
//    ApproverVo approverVo3 = new ApproverVo();
//    approverVo3.setLoginName(apporver3);
//    approverVo3.setActionDateTime(dateFormat.format(date3));
//    approverVo3.setApprovalStatus(genericCodeVo.withCodeValue(status3));
//
//    approverVoList.add(approverVo3);
//
//    travelAndEntertainmentVo.setApprovers(approverVoList);
//
//    SalesApproverVo salesApproverVo = new SalesApproverVo();
//
//    salesApproverVo.setLoginName(salesApporver);
//    salesApproverVo.setActionDateTime(dateFormat.format(date4));
//    salesApproverVo.setApprovalStatus(genericCodeVo.withCodeValue(status4));
//
//    travelAndEntertainmentVo.setSalesApproverVo(salesApproverVo);
//
//    travelAndEntertainmentVo.setBUCFO(bucfo);
//
//    ApproverVo ceoAp = new ApproverVo();
//
//    ceoAp.setLoginName(ceo);
//    ceoAp.setActionDateTime(dateFormat.format(date6));
//    ceoAp.setApprovalStatus(genericCodeVo.withCodeValue(status6));
//
//    travelAndEntertainmentVo.setCeoApproverVo(ceoAp);
//
//    travelAndEntertainmentVo.setFormStatus(formStatus);
//    travelAndEntertainmentVo.setHoldReason(holdReason);
//
//    TravelAndEntertainmentVo travelAndEntertainmentVo1 =
//        service.createTE("QCRequester2", travelAndEntertainmentVo);
//
//    assertNotNull(travelAndEntertainmentVo1);
//  }

  // To test update te
//  @Test
//  void updateTE() throws Exception {
//
//    TravelAndEntertainmentVo travel = service.fetchTEByRefNo("QCRequester1", "TE121377");
//    DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//
//    String position = "01S";
//    String department = "FIN";
//    String localCcy = "AUD";
//    String travelClass = "First";
//    Date datefrom1 = new Date();
//    Date dateto1 = new Date();
//    String dest1 = "AUS";
//    String city1 = "Brisbane";
//    Double flight1 = 9.00;
//    String reason1 = "no reason";
//    String contact1 = "Choa";
//    Double hotelch1 = 0.00;
//    Double airfare1 = 0.00;
//    Double entertainment1 = 0.00;
//    Double inlandexp1 = 0.00;
//    Double recreatexp1 = 0.00;
//    Double selfmealexp1 = 0.00;
//    Double othertravlexp1 = 0.00;
//    Date datefrom2 = new Date();
//    Date dateto2 = new Date();
//    String dest2 = "CHN";
//    String city2 = "Shenzhen";
//    Double flight2 = 2.50;
//    String reason2 = "no reason";
//    String contact2 = "Choa";
//    Double hotelch2 = 0.00;
//    Double airfare2 = 0.00;
//    Double entertainment2 = 0.00;
//    Double inlandexp2 = 0.00;
//    Double recreatexp2 = 0.00;
//    Double selfmealexp2 = 0.00;
//    Double othertravlexp2 = 0.00;
//    Date datefrom3 = new Date();
//    Date dateto3 = new Date();
//    String dest3 = "CHN";
//    String city3 = "Shenzhen";
//    Double flight3 = 2.50;
//    String reason3 = "no reason";
//    String contact3 = "Choa";
//    Double hotelch3 = 0.00;
//    Double airfare3 = 0.00;
//    Double entertainment3 = 0.00;
//    Double inlandexp3 = 0.00;
//    Double recreatexp3 = 0.00;
//    Double selfmealexp3 = 0.00;
//    Double othertravlexp3 = 0.00;
//    String coverDuty = "deepak";
//    Short noofapprovers = 2;
//    String apporver1 = "frederickc";
//    Date date1 = dateFormat.parse("2020-07-03 12:12:12");
//    String status1 = STATUS_APPROVED;
//    String apporver2 = "frederickc";
//    Date date2 = dateFormat.parse("2020-07-03 12:12:12");
//    String status2 = STATUS_DENIED;
//    String apporver3 = "frederickc";
//    Date date3 = dateFormat.parse("2020-07-03 12:12:12");
//    String status3 = STATUS_AWAITING_APPROVAL;
//    String salesApporver = "frederickc";
//    Date date4 = dateFormat.parse("2020-07-03 12:12:12");
//    String status4 = STATUS_APPROVED;
//    String bucfo = "marc";
//    Date date5 = dateFormat.parse("2020-07-03 12:12:12");
//    String status5 = STATUS_APPROVED;
//    String ceo = "marc";
//    Date date6 = dateFormat.parse("2020-07-03 12:12:12");
//    String status6 = STATUS_APPROVED;
//    String processedBy = "frederickc";
//    Date dateprocessed = dateFormat.parse("2020-07-03 12:12:12");
//    String processStatus = "0";
//    String formStatus = STATUS_APPROVED;
//    Integer appr1 = 0;
//    Integer apprn = 0;
//    Integer proc1 = 0;
//    Integer procn = 0;
//    String holdReason = "";
//    String otherExpenseDesc = "test";
//    String addRemark = "Test";
//
//    DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
//
//    travel.setPosition(position);
//    travel.setDepartment(department);
//    travel.setLocalCcy(localCcy);
//    travel.setTravelClass(travelClass);
//
//    List<TravelPlanVo> list = new ArrayList<TravelPlanVo>();
//
//    TravelPlanVo travelPlanVo1 = new TravelPlanVo();
//
//    travelPlanVo1.setFrom(df.format(datefrom1));
//    travelPlanVo1.setTo(df.format(dateto1));
//    travelPlanVo1.setDest(dest1);
//    travelPlanVo1.setCity(city1);
//    travelPlanVo1.setFlightHour(flight1.floatValue());
//    travelPlanVo1.setReason(reason1);
//    travelPlanVo1.setContact(contact1);
//    travelPlanVo1.setHotelAndTax(hotelch1.floatValue());
//    travelPlanVo1.setAirFare(airfare1.floatValue());
//    travelPlanVo1.setEntertainment(entertainment1.floatValue());
//    travelPlanVo1.setRecreationalExpense(recreatexp1.floatValue());
//    travelPlanVo1.setDailyRegularExpense(selfmealexp1.floatValue());
//    travelPlanVo1.setOtherExpense(othertravlexp1.floatValue());
//    travelPlanVo1.setOtherTravelFare(inlandexp1.floatValue());
//
//    list.add(travelPlanVo1);
//
//    TravelPlanVo travelPlanVo2 = new TravelPlanVo();
//    travelPlanVo2.setFrom(df.format(datefrom2));
//    travelPlanVo2.setTo(df.format(dateto2));
//    travelPlanVo2.setDest(dest2);
//    travelPlanVo2.setCity(city2);
//    travelPlanVo2.setFlightHour(flight2.floatValue());
//    travelPlanVo2.setReason(reason2);
//    travelPlanVo2.setContact(contact2);
//    travelPlanVo2.setHotelAndTax(hotelch2.floatValue());
//    travelPlanVo2.setAirFare(airfare2.floatValue());
//    travelPlanVo2.setEntertainment(entertainment2.floatValue());
//    travelPlanVo2.setRecreationalExpense(recreatexp2.floatValue());
//    travelPlanVo2.setDailyRegularExpense(selfmealexp2.floatValue());
//    travelPlanVo2.setOtherExpense(othertravlexp2.floatValue());
//    travelPlanVo2.setOtherTravelFare(inlandexp2.floatValue());
//
//    list.add(travelPlanVo2);
//
//    TravelPlanVo travelPlanVo3 = new TravelPlanVo();
//    travelPlanVo3.setFrom(df.format(datefrom3));
//    travelPlanVo3.setTo(df.format(dateto3));
//    travelPlanVo3.setDest(dest3);
//    travelPlanVo3.setCity(city3);
//    travelPlanVo3.setFlightHour(flight3.floatValue());
//    travelPlanVo3.setReason(reason3);
//    travelPlanVo3.setContact(contact3);
//    travelPlanVo3.setHotelAndTax(hotelch3.floatValue());
//    travelPlanVo3.setAirFare(airfare3.floatValue());
//    travelPlanVo3.setEntertainment(entertainment3.floatValue());
//    travelPlanVo3.setRecreationalExpense(recreatexp3.floatValue());
//    travelPlanVo3.setDailyRegularExpense(selfmealexp3.floatValue());
//    travelPlanVo3.setOtherExpense(othertravlexp3.floatValue());
//    travelPlanVo3.setOtherTravelFare(inlandexp3.floatValue());
//
//    list.add(travelPlanVo3);
//
//    travel.setTravelPlans(list);
//
//    travel.setOthrExpDesc(otherExpenseDesc);
//    travel.setAddRemark(addRemark);
//
//    List<ApproverVo> approverVoList = new ArrayList<ApproverVo>();
//    GenericCodeVo genericCodeVo = new GenericCodeVo();
//
//    ApproverVo approverVo1 = new ApproverVo();
//    approverVo1.setLoginName(apporver1);
//    approverVo1.setActionDateTime(dateFormat.format(date1));
//    approverVo1.setApprovalStatus(genericCodeVo.withCodeValue(status1));
//
//    approverVoList.add(approverVo1);
//
//    ApproverVo approverVo2 = new ApproverVo();
//    approverVo2.setLoginName(apporver2);
//    approverVo2.setActionDateTime(dateFormat.format(date2));
//    approverVo2.setApprovalStatus(genericCodeVo.withCodeValue(status2));
//
//    approverVoList.add(approverVo2);
//
//    ApproverVo approverVo3 = new ApproverVo();
//    approverVo3.setLoginName(apporver3);
//    approverVo3.setActionDateTime(dateFormat.format(date3));
//    approverVo3.setApprovalStatus(genericCodeVo.withCodeValue(status3));
//
//    approverVoList.add(approverVo3);
//
//    travel.setApprovers(approverVoList);
//
//    SalesApproverVo salesApproverVo = new SalesApproverVo();
//
//    salesApproverVo.setLoginName(salesApporver);
//    salesApproverVo.setActionDateTime(dateFormat.format(date4));
//    salesApproverVo.setApprovalStatus(genericCodeVo.withCodeValue(status4));
//
//    travel.setSalesApproverVo(salesApproverVo);
//
//    travel.setBUCFO(bucfo);
//
//    ApproverVo ceoAp = new ApproverVo();
//
//    ceoAp.setLoginName(ceo);
//    ceoAp.setActionDateTime(dateFormat.format(date6));
//    ceoAp.setApprovalStatus(genericCodeVo.withCodeValue(status6));
//
//    travel.setFormStatus(formStatus);
//    travel.setHoldReason(holdReason);
//
//    TravelAndEntertainmentVo travelAndEntertainmentVo =
//        service.updateTE("QCRequester1", 121377, travel);
//
//    assertEquals(travel.getPosition(), travelAndEntertainmentVo.getPosition());
//    assertEquals(travel.getDepartment(), travelAndEntertainmentVo.getDepartment());
//    assertEquals(travel.getTravelClass(), travelAndEntertainmentVo.getTravelClass());
//    assertEquals(travel.getLocalCcy(), travelAndEntertainmentVo.getLocalCcy());
//
//    // testing first travel plan
//    assertEquals(
//        travel.getTravelPlans().get(0).getFrom(),
//        travelAndEntertainmentVo.getTravelPlans().get(0).getFrom());
//    assertEquals(
//        travel.getTravelPlans().get(0).getTo(),
//        travelAndEntertainmentVo.getTravelPlans().get(0).getTo());
//    assertEquals(
//        travel.getTravelPlans().get(0).getDest(),
//        travelAndEntertainmentVo.getTravelPlans().get(0).getDest());
//    assertEquals(
//        travel.getTravelPlans().get(0).getCity(),
//        travelAndEntertainmentVo.getTravelPlans().get(0).getCity());
//    assertEquals(
//        travel.getTravelPlans().get(0).getFlightHour(),
//        travelAndEntertainmentVo.getTravelPlans().get(0).getFlightHour());
//    assertEquals(
//        travel.getTravelPlans().get(0).getReason(),
//        travelAndEntertainmentVo.getTravelPlans().get(0).getReason());
//    assertEquals(
//        travel.getTravelPlans().get(0).getContact(),
//        travelAndEntertainmentVo.getTravelPlans().get(0).getContact());
//    assertEquals(
//        travel.getTravelPlans().get(0).getHotelAndTax(),
//        travelAndEntertainmentVo.getTravelPlans().get(0).getHotelAndTax());
//    assertEquals(
//        travel.getTravelPlans().get(0).getAirFare(),
//        travelAndEntertainmentVo.getTravelPlans().get(0).getAirFare());
//    assertEquals(
//        travel.getTravelPlans().get(0).getEntertainment(),
//        travelAndEntertainmentVo.getTravelPlans().get(0).getEntertainment());
//    assertEquals(
//        travel.getTravelPlans().get(0).getOtherExpense(),
//        travelAndEntertainmentVo.getTravelPlans().get(0).getOtherExpense());
//    assertEquals(
//        travel.getTravelPlans().get(0).getRecreationalExpense(),
//        travelAndEntertainmentVo.getTravelPlans().get(0).getRecreationalExpense());
//    assertEquals(
//        travel.getTravelPlans().get(0).getOtherTravelFare(),
//        travelAndEntertainmentVo.getTravelPlans().get(0).getOtherTravelFare());
//    assertEquals(
//        travel.getTravelPlans().get(0).getDailyRegularExpense(),
//        travelAndEntertainmentVo.getTravelPlans().get(0).getDailyRegularExpense());
//
//    // testing second travel plan
//    assertEquals(
//        travel.getTravelPlans().get(1).getFrom(),
//        travelAndEntertainmentVo.getTravelPlans().get(1).getFrom());
//    assertEquals(
//        travel.getTravelPlans().get(1).getTo(),
//        travelAndEntertainmentVo.getTravelPlans().get(1).getTo());
//    assertEquals(
//        travel.getTravelPlans().get(1).getDest(),
//        travelAndEntertainmentVo.getTravelPlans().get(1).getDest());
//    assertEquals(
//        travel.getTravelPlans().get(1).getCity(),
//        travelAndEntertainmentVo.getTravelPlans().get(1).getCity());
//    assertEquals(
//        travel.getTravelPlans().get(1).getFlightHour(),
//        travelAndEntertainmentVo.getTravelPlans().get(1).getFlightHour());
//    assertEquals(
//        travel.getTravelPlans().get(1).getReason(),
//        travelAndEntertainmentVo.getTravelPlans().get(1).getReason());
//    assertEquals(
//        travel.getTravelPlans().get(1).getContact(),
//        travelAndEntertainmentVo.getTravelPlans().get(1).getContact());
//    assertEquals(
//        travel.getTravelPlans().get(1).getHotelAndTax(),
//        travelAndEntertainmentVo.getTravelPlans().get(1).getHotelAndTax());
//    assertEquals(
//        travel.getTravelPlans().get(1).getAirFare(),
//        travelAndEntertainmentVo.getTravelPlans().get(1).getAirFare());
//    assertEquals(
//        travel.getTravelPlans().get(1).getEntertainment(),
//        travelAndEntertainmentVo.getTravelPlans().get(1).getEntertainment());
//    assertEquals(
//        travel.getTravelPlans().get(1).getOtherExpense(),
//        travelAndEntertainmentVo.getTravelPlans().get(1).getOtherExpense());
//    assertEquals(
//        travel.getTravelPlans().get(1).getRecreationalExpense(),
//        travelAndEntertainmentVo.getTravelPlans().get(1).getRecreationalExpense());
//    assertEquals(
//        travel.getTravelPlans().get(1).getOtherTravelFare(),
//        travelAndEntertainmentVo.getTravelPlans().get(1).getOtherTravelFare());
//    assertEquals(
//        travel.getTravelPlans().get(1).getDailyRegularExpense(),
//        travelAndEntertainmentVo.getTravelPlans().get(1).getDailyRegularExpense());
//
//    // testing third travel plan
//    assertEquals(
//        travel.getTravelPlans().get(2).getFrom(),
//        travelAndEntertainmentVo.getTravelPlans().get(2).getFrom());
//    assertEquals(
//        travel.getTravelPlans().get(2).getTo(),
//        travelAndEntertainmentVo.getTravelPlans().get(2).getTo());
//    assertEquals(
//        travel.getTravelPlans().get(2).getDest(),
//        travelAndEntertainmentVo.getTravelPlans().get(2).getDest());
//    assertEquals(
//        travel.getTravelPlans().get(2).getCity(),
//        travelAndEntertainmentVo.getTravelPlans().get(2).getCity());
//    assertEquals(
//        travel.getTravelPlans().get(2).getFlightHour(),
//        travelAndEntertainmentVo.getTravelPlans().get(2).getFlightHour());
//    assertEquals(
//        travel.getTravelPlans().get(2).getReason(),
//        travelAndEntertainmentVo.getTravelPlans().get(2).getReason());
//    assertEquals(
//        travel.getTravelPlans().get(2).getContact(),
//        travelAndEntertainmentVo.getTravelPlans().get(2).getContact());
//    assertEquals(
//        travel.getTravelPlans().get(2).getHotelAndTax(),
//        travelAndEntertainmentVo.getTravelPlans().get(2).getHotelAndTax());
//    assertEquals(
//        travel.getTravelPlans().get(2).getAirFare(),
//        travelAndEntertainmentVo.getTravelPlans().get(2).getAirFare());
//    assertEquals(
//        travel.getTravelPlans().get(2).getEntertainment(),
//        travelAndEntertainmentVo.getTravelPlans().get(2).getEntertainment());
//    assertEquals(
//        travel.getTravelPlans().get(2).getOtherExpense(),
//        travelAndEntertainmentVo.getTravelPlans().get(2).getOtherExpense());
//    assertEquals(
//        travel.getTravelPlans().get(2).getRecreationalExpense(),
//        travelAndEntertainmentVo.getTravelPlans().get(2).getRecreationalExpense());
//    assertEquals(
//        travel.getTravelPlans().get(2).getOtherTravelFare(),
//        travelAndEntertainmentVo.getTravelPlans().get(2).getOtherTravelFare());
//    assertEquals(
//        travel.getTravelPlans().get(2).getDailyRegularExpense(),
//        travelAndEntertainmentVo.getTravelPlans().get(2).getDailyRegularExpense());
//
//    assertEquals(travel.getOthrExpDesc(), travelAndEntertainmentVo.getOthrExpDesc());
//    assertEquals(travel.getAddRemark(), travelAndEntertainmentVo.getAddRemark());
//
//    // testing first approver
//    assertEquals(
//        travel.getApprovers().get(0).getLoginName(),
//        travelAndEntertainmentVo.getApprovers().get(0).getLoginName());
//
//    // testing second approver
//    assertEquals(
//        travel.getApprovers().get(1).getLoginName(),
//        travelAndEntertainmentVo.getApprovers().get(1).getLoginName());
//
//    // testing third approver
//    assertEquals(
//        travel.getApprovers().get(2).getLoginName(),
//        travelAndEntertainmentVo.getApprovers().get(2).getLoginName());
//
//    // testing sales approver
//    assertEquals(
//        travel.getSalesApproverVo().getLoginName(),
//        travelAndEntertainmentVo.getSalesApproverVo().getLoginName());
//
//    // testing ceo approver
//    assertEquals(
//        travel.getCeoApproverVo().getLoginName(),
//        travelAndEntertainmentVo.getCeoApproverVo().getLoginName());
//
//    assertEquals(travel.getHoldReason(), travelAndEntertainmentVo.getHoldReason());
//  }

  // Testing Submit TE
//  @Test
//  void submitTE() throws Exception {
//    TravelAndEntertainmentVo travelAndEntertainmentVo = new TravelAndEntertainmentVo();
//
//    String masterOTId = "";
//    Date reqDate = new Date();
//    String createdBy_ = "QCRequester2";
//    String requester = "QCRequester2";
//    String position = "Team Leader";
//    String department = "FIN";
//    String localCcy = "HKD";
//    String travelClass = "First";
//    Date datefrom1 = new Date();
//    Date dateto1 = new Date();
//    String dest1 = "CHN";
//    String city1 = "Shenzhen";
//    Double flight1 = 2.50;
//    String reason1 = "no reason";
//    String contact1 = "Choa";
//    Double hotelch1 = 0.00;
//    Double airfare1 = 0.00;
//    Double entertainment1 = 0.00;
//    Double inlandexp1 = 0.00;
//    Double recreatexp1 = 0.00;
//    Double selfmealexp1 = 0.00;
//    Double othertravlexp1 = 0.00;
//    Date datefrom2 = new Date();
//    Date dateto2 = new Date();
//    String dest2 = "CHN";
//    String city2 = "Shenzhen";
//    Double flight2 = 2.50;
//    String reason2 = "no reason";
//    String contact2 = "Choa";
//    Double hotelch2 = 0.00;
//    Double airfare2 = 0.00;
//    Double entertainment2 = 0.00;
//    Double inlandexp2 = 0.00;
//    Double recreatexp2 = 0.00;
//    Double selfmealexp2 = 0.00;
//    Double othertravlexp2 = 0.00;
//    Date datefrom3 = new Date();
//    Date dateto3 = new Date();
//    String dest3 = "CHN";
//    String city3 = "Shenzhen";
//    Double flight3 = 2.50;
//    String reason3 = "no reason";
//    String contact3 = "Choa";
//    Double hotelch3 = 0.00;
//    Double airfare3 = 0.00;
//    Double entertainment3 = 0.00;
//    Double inlandexp3 = 0.00;
//    Double recreatexp3 = 0.00;
//    Double selfmealexp3 = 0.00;
//    Double othertravlexp3 = 0.00;
//    String coverDuty = "deepak";
//    Short noofapprovers = 2;
//    String apporver1 = "John Doe";
//    Date date1 = new Date();
//    String status1 = STATUS_APPROVED;
//    String apporver2 = "John Doe";
//    Date date2 = new Date();
//    String status2 = STATUS_DENIED;
//    String apporver3 = "John Doe";
//    Date date3 = new Date();
//    String status3 = STATUS_AWAITING_APPROVAL;
//    String salesApporver = "John Doe";
//    Date date4 = new Date();
//    String status4 = STATUS_APPROVED;
//    String bucfo = "John Doe";
//    Date date5 = new Date();
//    String status5 = STATUS_APPROVED;
//    String ceo = "John Doe";
//    Date date6 = new Date();
//    String status6 = STATUS_APPROVED;
//    String processedBy = "Joe";
//    Date processDate = new Date();
//    String processStatus = "0";
//    String formStatus = STATUS_SAVED;
//    Integer appr1 = 0;
//    Integer apprn = 0;
//    Integer proc1 = 0;
//    Integer procn = 0;
//    String holdReason = "none";
//    String otherExpenseDesc = "test";
//    String addRemark = "Test";
//
//    travelAndEntertainmentVo.setReqDate(reqDate);
//    travelAndEntertainmentVo.setCreatedBy(createdBy_);
//    travelAndEntertainmentVo.setRequester(requester);
//    travelAndEntertainmentVo.setPosition(position);
//    travelAndEntertainmentVo.setDepartment(department);
//    travelAndEntertainmentVo.setLocalCcy(localCcy);
//    travelAndEntertainmentVo.setTravelClass(travelClass);
//
//    DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
//    List<TravelPlanVo> list = new ArrayList<TravelPlanVo>();
//
//    TravelPlanVo travelPlanVo1 = new TravelPlanVo();
//
//    travelPlanVo1.setFrom(df.format(datefrom1));
//    travelPlanVo1.setTo(df.format(dateto1));
//    travelPlanVo1.setDest(dest1);
//    travelPlanVo1.setCity(city1);
//    travelPlanVo1.setFlightHour(flight1.floatValue());
//    travelPlanVo1.setReason(reason1);
//    travelPlanVo1.setContact(contact1);
//    travelPlanVo1.setHotelAndTax(hotelch1.floatValue());
//    travelPlanVo1.setAirFare(airfare1.floatValue());
//    travelPlanVo1.setEntertainment(entertainment1.floatValue());
//    travelPlanVo1.setRecreationalExpense(recreatexp1.floatValue());
//    travelPlanVo1.setDailyRegularExpense(selfmealexp1.floatValue());
//    travelPlanVo1.setOtherExpense(othertravlexp1.floatValue());
//    travelPlanVo1.setOtherTravelFare(inlandexp1.floatValue());
//
//    list.add(travelPlanVo1);
//
//    TravelPlanVo travelPlanVo2 = new TravelPlanVo();
//    travelPlanVo2.setFrom(df.format(datefrom2));
//    travelPlanVo2.setTo(df.format(dateto2));
//    travelPlanVo2.setDest(dest2);
//    travelPlanVo2.setCity(city2);
//    travelPlanVo2.setFlightHour(flight2.floatValue());
//    travelPlanVo2.setReason(reason2);
//    travelPlanVo2.setContact(contact2);
//    travelPlanVo2.setHotelAndTax(hotelch2.floatValue());
//    travelPlanVo2.setAirFare(airfare2.floatValue());
//    travelPlanVo2.setEntertainment(entertainment2.floatValue());
//    travelPlanVo2.setRecreationalExpense(recreatexp2.floatValue());
//    travelPlanVo2.setDailyRegularExpense(selfmealexp2.floatValue());
//    travelPlanVo2.setOtherExpense(othertravlexp2.floatValue());
//    travelPlanVo2.setOtherTravelFare(inlandexp2.floatValue());
//
//    list.add(travelPlanVo2);
//
//    TravelPlanVo travelPlanVo3 = new TravelPlanVo();
//    travelPlanVo3.setFrom(df.format(datefrom3));
//    travelPlanVo3.setTo(df.format(dateto3));
//    travelPlanVo3.setDest(dest3);
//    travelPlanVo3.setCity(city3);
//    travelPlanVo3.setFlightHour(flight3.floatValue());
//    travelPlanVo3.setReason(reason3);
//    travelPlanVo3.setContact(contact3);
//    travelPlanVo3.setHotelAndTax(hotelch3.floatValue());
//    travelPlanVo3.setAirFare(airfare3.floatValue());
//    travelPlanVo3.setEntertainment(entertainment3.floatValue());
//    travelPlanVo3.setRecreationalExpense(recreatexp3.floatValue());
//    travelPlanVo3.setDailyRegularExpense(selfmealexp3.floatValue());
//    travelPlanVo3.setOtherExpense(othertravlexp3.floatValue());
//    travelPlanVo3.setOtherTravelFare(inlandexp3.floatValue());
//
//    list.add(travelPlanVo3);
//
//    travelAndEntertainmentVo.setTravelPlans(list);
//
//    travelAndEntertainmentVo.setOthrExpDesc(otherExpenseDesc);
//    travelAndEntertainmentVo.setCoverDuty(coverDuty);
//    travelAndEntertainmentVo.setAddRemark(addRemark);
//
//    List<ApproverVo> approverVoList = new ArrayList<ApproverVo>();
//    GenericCodeVo genericCodeVo = new GenericCodeVo();
//    DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//
//    ApproverVo approverVo1 = new ApproverVo();
//    approverVo1.setLoginName(apporver1);
//    approverVo1.setActionDateTime(dateFormat.format(date1));
//    approverVo1.setApprovalStatus(genericCodeVo.withCodeValue(status1));
//
//    approverVoList.add(approverVo1);
//
//    ApproverVo approverVo2 = new ApproverVo();
//    approverVo2.setLoginName(apporver2);
//    approverVo2.setActionDateTime(dateFormat.format(date2));
//    approverVo2.setApprovalStatus(genericCodeVo.withCodeValue(status2));
//
//    approverVoList.add(approverVo2);
//
//    ApproverVo approverVo3 = new ApproverVo();
//    approverVo3.setLoginName(apporver3);
//    approverVo3.setActionDateTime(dateFormat.format(date3));
//    approverVo3.setApprovalStatus(genericCodeVo.withCodeValue(status3));
//
//    approverVoList.add(approverVo3);
//
//    travelAndEntertainmentVo.setApprovers(approverVoList);
//
//    SalesApproverVo salesApproverVo = new SalesApproverVo();
//
//    salesApproverVo.setLoginName(salesApporver);
//    salesApproverVo.setActionDateTime(dateFormat.format(date4));
//    salesApproverVo.setApprovalStatus(genericCodeVo.withCodeValue(status4));
//
//    travelAndEntertainmentVo.setSalesApproverVo(salesApproverVo);
//
//    travelAndEntertainmentVo.setBUCFO(bucfo);
//
//    ApproverVo ceoAp = new ApproverVo();
//
//    ceoAp.setLoginName(ceo);
//    ceoAp.setActionDateTime(dateFormat.format(date6));
//    ceoAp.setApprovalStatus(genericCodeVo.withCodeValue(status6));
//
//    travelAndEntertainmentVo.setCeoApproverVo(ceoAp);
//
//    travelAndEntertainmentVo.setFormStatus(formStatus);
//    travelAndEntertainmentVo.setHoldReason(holdReason);
//
//    TravelAndEntertainmentVo travelAndEntertainmentVo1 =
//        service.createTE("QCRequester2", travelAndEntertainmentVo);
//
//    int travelId = travelAndEntertainmentVo1.getID();
//
//    TravelAndEntertainmentVo travelAndEntertainmentVo2 =
//        service.submitTE("QCRequester2", travelId, travelAndEntertainmentVo);
//
//    assertNotNull(travelAndEntertainmentVo2);
//  }

  // to test cancel TE.
  @Test
  void cancelTE() throws Exception {

    TravelAndEntertainmentVo travelAndEntertainmentVo = service.cancelTE("QCRequester1", 121380);

    assertEquals("C", travelAndEntertainmentVo.getFormStatus());
  }

  @Test
  void x01HoldTE() throws Exception {
    TravelAndEntertainmentVo te = service.holdTE("QCApprover1", 4, "test");
    assertEquals(STATUS_ON_HOLD, te.getApprovers().get(0).getApprovalStatus().getCodeValue());
    assertNotNull(te.getApprovers().get(0).getActionDateTime());
    assertEquals(STATUS_ON_HOLD, te.getFormStatus());

    // sales approver should not be able to take action before managment approvers fully approved
    Exception exp =
        assertThrows(UnauthorizedException.class, () -> service.approveTE("QCApprover5", 4));

    TravelAndEntertainmentVo te2 = service.holdTE("QCApprover2", 4, "test2");
    assertEquals(STATUS_ON_HOLD, te2.getApprovers().get(1).getApprovalStatus().getCodeValue());
    assertNotNull(te2.getApprovers().get(1).getActionDateTime());
    assertEquals(STATUS_ON_HOLD, te2.getFormStatus());
  }

  @Test
  void x02ApproveTE() throws Exception {
    TravelAndEntertainmentVo te = service.approveTE("QCApprover1", 4);
    assertEquals(STATUS_APPROVED, te.getApprovers().get(0).getApprovalStatus().getCodeValue());
    assertNotNull(te.getApprovers().get(0).getActionDateTime());

    TravelAndEntertainmentVo te2 = service.approveTE("QCApprover2", 4);
    assertEquals(STATUS_APPROVED, te2.getApprovers().get(1).getApprovalStatus().getCodeValue());
    assertNotNull(te2.getApprovers().get(1).getActionDateTime());
    assertEquals(
        STATUS_AWAITING_APPROVAL, te2.getSalesApproverVo().getApprovalStatus().getCodeValue());

    TravelAndEntertainmentVo te3 = service.approveTE("frederickc", 4);
    assertEquals(STATUS_APPROVED, te3.getSalesApproverVo().getApprovalStatus().getCodeValue());
    assertNotNull(te3.getSalesApproverVo().getActionDateTime());
    assertEquals(
        STATUS_AWAITING_APPROVAL, te3.getCeoApproverVo().getApprovalStatus().getCodeValue());

    TravelAndEntertainmentVo te4 = service.approveTE("marc", 4);
    assertEquals(STATUS_APPROVED, te4.getCeoApproverVo().getApprovalStatus().getCodeValue());
    assertNotNull(te4.getCeoApproverVo().getActionDateTime());
    assertEquals(STATUS_APPROVED, te4.getFormStatus());

    assertThrows(UnauthorizedException.class, () -> service.approveTE("QCApprover1", 4));

    assertThrows(UnauthorizedException.class, () -> service.approveTE("QCApprover2", 4));

    assertThrows(UnauthorizedException.class, () -> service.approveTE("frederickc", 4));

    assertThrows(UnauthorizedException.class, () -> service.approveTE("marc", 4));
  }

  @Test
  void x02GroupApproveTE() throws Exception {
    TravelAndEntertainmentVo te = service.approveTE("QCApprover1", 11);
    assertEquals(STATUS_APPROVED, te.getApprovers().get(0).getApprovalStatus().getCodeValue());
    assertNotNull(te.getApprovers().get(0).getActionDateTime());

    TravelAndEntertainmentVo te2 = service.approveTE("QCApprover2", 11);
    assertEquals(STATUS_APPROVED, te2.getApprovers().get(1).getApprovalStatus().getCodeValue());
    assertNotNull(te2.getApprovers().get(1).getActionDateTime());
    assertEquals(
        STATUS_AWAITING_APPROVAL, te2.getSalesApproverVo().getApprovalStatus().getCodeValue());

    TravelAndEntertainmentVo te3 = service.approveTE("frederickc", 11);
    assertEquals(STATUS_APPROVED, te3.getSalesApproverVo().getApprovalStatus().getCodeValue());
    assertNotNull(te3.getSalesApproverVo().getActionDateTime());
    assertEquals(
        STATUS_AWAITING_APPROVAL, te3.getCeoApproverVo().getApprovalStatus().getCodeValue());

    TravelAndEntertainmentVo te4 = service.approveTE("marc", 11);
    assertEquals(STATUS_APPROVED, te4.getCeoApproverVo().getApprovalStatus().getCodeValue());
    assertNotNull(te4.getCeoApproverVo().getActionDateTime());
    assertEquals(STATUS_AWAITING_GROUP_APPROVAL, te4.getFormStatus());

    TravelAndEntertainmentVo te5 = service.approveTE("QCProcessor1", 11);
    assertEquals(STATUS_APPROVED, te5.getCeoApproverVo().getApprovalStatus().getCodeValue());
    assertNotNull(te5.getCeoApproverVo().getActionDateTime());
    assertEquals(STATUS_APPROVED, te5.getFormStatus());

    assertThrows(UnauthorizedException.class, () -> service.approveTE("QCApprover1", 11));

    assertThrows(UnauthorizedException.class, () -> service.approveTE("QCApprover2", 11));

    assertThrows(UnauthorizedException.class, () -> service.approveTE("frederickc", 11));

    assertThrows(UnauthorizedException.class, () -> service.approveTE("marc", 11));

    assertThrows(UnauthorizedException.class, () -> service.approveTE("QCProcessor1", 11));
  }

  @Test
  void x03DenyTE() throws Exception {
    TravelAndEntertainmentVo te = service.denyTE("QCApprover1", 121378);
    assertEquals(STATUS_DENIED, te.getApprovers().get(0).getApprovalStatus().getCodeValue());
    assertNotNull(te.getApprovers().get(0).getActionDateTime());

    assertThrows(UnauthorizedException.class, () -> service.approveTE("frederickc", 4));
  }
}
