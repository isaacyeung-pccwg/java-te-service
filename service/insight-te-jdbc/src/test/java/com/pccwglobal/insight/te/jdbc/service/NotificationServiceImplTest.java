package com.pccwglobal.insight.te.jdbc.service;

import static com.pccwglobal.insight.te.common.constant.Constant.STATUS_APPROVED;
import static com.pccwglobal.insight.te.common.constant.Constant.STATUS_AWAITING_APPROVAL;
import static com.pccwglobal.insight.te.common.constant.Constant.STATUS_DENIED;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import com.pccwglobal.insight.te.common.email.EmailRequest;
import com.pccwglobal.insight.te.common.vo.ApproverVo;
import com.pccwglobal.insight.te.common.vo.CurrentUserVo;
import com.pccwglobal.insight.te.common.vo.GenericCodeVo;
import com.pccwglobal.insight.te.common.vo.SalesApproverVo;
import com.pccwglobal.insight.te.common.vo.StaffInfoVo;
import com.pccwglobal.insight.te.common.vo.TravelAndEntertainmentVo;
import com.pccwglobal.insight.te.common.vo.TravelPlanVo;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.time.DateUtils;
import org.apache.ibatis.session.SqlSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;
import org.springframework.test.util.ReflectionTestUtils;
import org.thymeleaf.ITemplateEngine;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
@TestMethodOrder(MethodOrderer.Alphanumeric.class)
class NotificationServiceImplTest {

  private NotificationServiceImpl notificationService;

  @Mock private EmailService emailService;

  @Autowired private ITemplateEngine templateEngine;

  @Autowired private ReportService reportService;

  @Autowired private SqlSession sqlSession;

  private TravelAndEntertainmentVo getTE() throws ParseException {
    TravelAndEntertainmentVo te = new TravelAndEntertainmentVo();

    String masterOTId = "";
    Date reqDate = DateUtils.parseDate("2020-01-20", "yyyy-MM-dd");
    String createdBy_ = "QCRequester";
    String requestor = "QCRequester";
    String position = "Team Leader";
    String department = "FIN";
    String localCcy = "HKD";
    String travelClass = "First";
    Date datefrom1 = DateUtils.parseDate("2020-01-20", "yyyy-MM-dd");
    Date dateto1 = DateUtils.parseDate("2020-01-20", "yyyy-MM-dd");
    String dest1 = "CHN";
    String city1 = "Shenzhen";
    Double flight1 = 2.50;
    String reason1 = "no reason";
    String contact1 = "Choa";
    Double hotelch1 = 5678.90;
    Double airfare1 = 900.00;
    Double entertainment1 = 1000.00;
    Double inlandexp1 = 0.00;
    Double recreatexp1 = 0.00;
    Double selfmealexp1 = 0.00;
    Double othertravlexp1 = 0.00;
    Date datefrom2 = DateUtils.parseDate("2020-01-20", "yyyy-MM-dd");
    Date dateto2 = DateUtils.parseDate("2020-01-20", "yyyy-MM-dd");
    String dest2 = "CHN";
    String city2 = "Shenzhen";
    Double flight2 = 2.50;
    String reason2 = "no reason";
    String contact2 = "Choa";
    Double hotelch2 = 0.00;
    Double airfare2 = 0.00;
    Double entertainment2 = 0.00;
    Double inlandexp2 = 0.00;
    Double recreatexp2 = 0.00;
    Double selfmealexp2 = 0.00;
    Double othertravlexp2 = 0.00;
    Date datefrom3 = DateUtils.parseDate("2020-01-20", "yyyy-MM-dd");
    Date dateto3 = DateUtils.parseDate("2020-01-20", "yyyy-MM-dd");
    String dest3 = "CHN";
    String city3 = "Shenzhen";
    Double flight3 = 2.50;
    String reason3 = "no reason";
    String contact3 = "Choa";
    Double hotelch3 = 0.00;
    Double airfare3 = 0.00;
    Double entertainment3 = 0.00;
    Double inlandexp3 = 0.00;
    Double recreatexp3 = 0.00;
    Double selfmealexp3 = 0.00;
    Double othertravlexp3 = 0.00;
    String coverDuty = "deepak";
    Short noofapprovers = 2;
    String apporver1 = "John Doe";
    Date date1 = new Date();
    String status1 = STATUS_APPROVED;
    String apporver2 = "John Doe";
    Date date2 = new Date();
    String status2 = STATUS_DENIED;
    String apporver3 = "John Doe";
    Date date3 = new Date();
    String status3 = STATUS_AWAITING_APPROVAL;
    String salesApporver = "John Doe";
    Date date4 = new Date();
    String status4 = STATUS_APPROVED;
    String bucfo = "John Doe";
    Date date5 = new Date();
    String status5 = STATUS_APPROVED;
    String ceo = "John Doe";
    Date date6 = new Date();
    String status6 = STATUS_APPROVED;
    String processedBy = "Joe";
    Date processDate = new Date();
    String processStatus = "0";
    String formStatus = STATUS_APPROVED;
    Integer appr1 = 0;
    Integer apprn = 0;
    Integer proc1 = 0;
    Integer procn = 0;
    String holdReason = "none";
    String otherExpenseDesc = "test";
    String addRemark = "Test";

    te.setReqDate(reqDate);
    te.setCreatedBy(createdBy_);
    te.setRequester(requestor);
    CurrentUserVo requesterVo = new CurrentUserVo();
    requesterVo.setLoginName(requestor);
    requesterVo.setStaffNameFirst("requesterFirst");
    requesterVo.setStaffNameLast("requesterLast");
    requesterVo.setStaffNickname("requesterNick");
    te.setRequesterVo(requesterVo);
    te.setPosition(position);
    te.setDepartment(department);
    te.setLocalCcy(localCcy);
    te.setTravelClass(travelClass);
    te.setID(100);
    te.setOTRefNo("TE000100");

    DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
    List<TravelPlanVo> list = new ArrayList<TravelPlanVo>();

    TravelPlanVo travelPlanVo1 = new TravelPlanVo();

    travelPlanVo1.setFrom(df.format(datefrom1));
    travelPlanVo1.setTo(df.format(dateto1));
    travelPlanVo1.setDest(dest1);
    travelPlanVo1.setCity(city1);
    travelPlanVo1.setFlightHour(flight1.floatValue());
    travelPlanVo1.setReason(reason1);
    travelPlanVo1.setContact(contact1);
    travelPlanVo1.setHotelAndTax(hotelch1.floatValue());
    travelPlanVo1.setAirFare(airfare1.floatValue());
    travelPlanVo1.setEntertainment(entertainment1.floatValue());
    travelPlanVo1.setRecreationalExpense(recreatexp1.floatValue());
    travelPlanVo1.setDailyRegularExpense(selfmealexp1.floatValue());
    travelPlanVo1.setOtherExpense(othertravlexp1.floatValue());
    travelPlanVo1.setOtherTravelFare(inlandexp1.floatValue());
    travelPlanVo1.setTotalCost(9999.20f);

    list.add(travelPlanVo1);

    TravelPlanVo travelPlanVo2 = new TravelPlanVo();
    travelPlanVo2.setFrom(df.format(datefrom2));
    travelPlanVo2.setTo(df.format(dateto2));
    travelPlanVo2.setDest(dest2);
    travelPlanVo2.setCity(city2);
    travelPlanVo2.setFlightHour(flight2.floatValue());
    travelPlanVo2.setReason(reason2);
    travelPlanVo2.setContact(contact2);
    travelPlanVo2.setHotelAndTax(hotelch2.floatValue());
    travelPlanVo2.setAirFare(airfare2.floatValue());
    travelPlanVo2.setEntertainment(entertainment2.floatValue());
    travelPlanVo2.setRecreationalExpense(recreatexp2.floatValue());
    travelPlanVo2.setDailyRegularExpense(selfmealexp2.floatValue());
    travelPlanVo2.setOtherExpense(othertravlexp2.floatValue());
    travelPlanVo2.setOtherTravelFare(inlandexp2.floatValue());
    travelPlanVo2.setTotalCost(9999.20f);

    list.add(travelPlanVo2);

    TravelPlanVo travelPlanVo3 = new TravelPlanVo();
    travelPlanVo3.setFrom(df.format(datefrom3));
    travelPlanVo3.setTo(df.format(dateto3));
    travelPlanVo3.setDest(dest3);
    travelPlanVo3.setCity(city3);
    travelPlanVo3.setFlightHour(flight3.floatValue());
    travelPlanVo3.setReason(reason3);
    travelPlanVo3.setContact(contact3);
    travelPlanVo3.setHotelAndTax(hotelch3.floatValue());
    travelPlanVo3.setAirFare(airfare3.floatValue());
    travelPlanVo3.setEntertainment(entertainment3.floatValue());
    travelPlanVo3.setRecreationalExpense(recreatexp3.floatValue());
    travelPlanVo3.setDailyRegularExpense(selfmealexp3.floatValue());
    travelPlanVo3.setOtherExpense(othertravlexp3.floatValue());
    travelPlanVo3.setOtherTravelFare(inlandexp3.floatValue());
    travelPlanVo3.setTotalCost(9999.20f);

    list.add(travelPlanVo3);

    te.setTravelPlans(list);

    te.setOthrExpDesc(otherExpenseDesc);
    te.setCoverDuty(coverDuty);
    StaffInfoVo cover = new StaffInfoVo();
    cover.setLoginName(coverDuty);
    cover.setStaffNameFirst("coverdutyFirst");
    cover.setStaffNameLast("coverDutyLast");
    cover.setStaffNickname("coverDutyNick");
    te.setCoverDutyVo(cover);
    te.setAddRemark(addRemark);
    te.setBalance(BigDecimal.valueOf(12345.00));

    List<ApproverVo> approverVoList = new ArrayList<ApproverVo>();
    GenericCodeVo genericCodeVo = new GenericCodeVo();
    DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    ApproverVo approverVo1 = new ApproverVo();
    approverVo1.setLoginName(apporver1);
    approverVo1.setActionDateTime(dateFormat.format(date1));
    approverVo1.setApprovalStatus(genericCodeVo.withCodeValue(status1));

    approverVoList.add(approverVo1);

    ApproverVo approverVo2 = new ApproverVo();
    approverVo2.setLoginName(apporver2);
    approverVo2.setActionDateTime(dateFormat.format(date2));
    approverVo2.setApprovalStatus(genericCodeVo.withCodeValue(status2));

    approverVoList.add(approverVo2);

    ApproverVo approverVo3 = new ApproverVo();
    approverVo3.setLoginName(apporver3);
    approverVo3.setActionDateTime(dateFormat.format(date3));
    approverVo3.setApprovalStatus(genericCodeVo.withCodeValue(status3));

    approverVoList.add(approverVo3);

    te.setApprovers(approverVoList);

    SalesApproverVo salesApproverVo = new SalesApproverVo();

    salesApproverVo.setLoginName(salesApporver);
    salesApproverVo.setActionDateTime(dateFormat.format(date4));
    salesApproverVo.setApprovalStatus(genericCodeVo.withCodeValue(status4));

    te.setSalesApproverVo(salesApproverVo);

    te.setBUCFO(bucfo);

    ApproverVo ceoAp = new ApproverVo();

    ceoAp.setLoginName(ceo);
    ceoAp.setActionDateTime(dateFormat.format(date6));
    ceoAp.setApprovalStatus(genericCodeVo.withCodeValue(status6));

    te.setCeoApproverVo(ceoAp);

    te.setFormStatus(formStatus);
    te.setHoldReason(holdReason);
    return te;
  }

  private CurrentUserVo getCurrentUser() {
    CurrentUserVo user = new CurrentUserVo();
    user.setLoginName("test");
    user.setStaffNameFirst("firstname");
    user.setStaffNameLast("lastname");
    user.setStaffNickname("nickname");
    return user;
  }

  private GenericCodeVo getStatusAwaitingApproval() {
    GenericCodeVo status = new GenericCodeVo();
    status.setCodeValue("W");
    status.setDescription("AWAITING APPROVAL");
    return status;
  }

  private GenericCodeVo getStatusApproved() {
    GenericCodeVo status = new GenericCodeVo();
    status.setCodeValue("A");
    status.setDescription("APPROVED");
    return status;
  }

  private String getResourceFileContent(String path) throws IOException {
    return new String(Files.readAllBytes((new ClassPathResource(path).getFile()).toPath()));
  }

  @BeforeEach
  void setUp() {
    notificationService = new NotificationServiceImpl(sqlSession, templateEngine, emailService, reportService);
    ReflectionTestUtils.setField(
        notificationService, "appUrlPrefix", "http://localhost:8080/Insight-2.0-te-ui/#/te/");
  }

//  @Test
  void testNotifyApprovers() throws ParseException {
    ArgumentCaptor<EmailRequest> captor = ArgumentCaptor.forClass(EmailRequest.class);
    notificationService.notifyApprovers(
        getCurrentUser(), getTE(), getTE().getApprovers(), getStatusAwaitingApproval());
    verify(emailService, times(3)).sendEmail(captor.capture());
    assertAll(
        "",
        () -> assertNotNull(captor.getValue()),
        () ->
            assertEquals(
                getResourceFileContent("test/email_approver_1.html"), captor.getValue().getText()));
  }

//  @Test
  void testNotifyRequester() throws ParseException {
    ArgumentCaptor<EmailRequest> captor = ArgumentCaptor.forClass(EmailRequest.class);
    notificationService.notifyRequesterForStatusChange(getCurrentUser(),
        getCurrentUser(), getTE(), "Approved");
    verify(emailService, times(1)).sendEmail(captor.capture());
    assertAll(
        "",
        () -> assertNotNull(captor.getValue()),
        () ->
            assertEquals(
                getResourceFileContent("test/email_requester_1.html"),
                captor.getValue().getText()));
  }

  @Test
  void testAbc() {
    BigDecimal val = new BigDecimal(847.0745);
    System.out.println(val.setScale(2, BigDecimal.ROUND_HALF_UP).toString());
  }
}
