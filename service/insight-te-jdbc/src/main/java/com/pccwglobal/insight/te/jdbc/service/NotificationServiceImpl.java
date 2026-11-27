package com.pccwglobal.insight.te.jdbc.service;

import com.pccwglobal.insight.te.common.constant.Constant;
import com.pccwglobal.insight.te.common.email.Attachment;
import com.pccwglobal.insight.te.common.email.EmailRequest;
import com.pccwglobal.insight.te.common.email.EmailRequest.EmailRequestBuilder;
import com.pccwglobal.insight.te.common.email.Recipient;
import com.pccwglobal.insight.te.common.vo.*;
import com.pccwglobal.insight.te.jdbc.mapper.GenericCodeDynamicSqlSupport;
import com.pccwglobal.insight.te.jdbc.mapper.GenericCodeMapper;
import org.apache.ibatis.session.SqlSession;
import org.mybatis.dynamic.sql.render.RenderingStrategies;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.thymeleaf.ITemplateEngine;
import org.thymeleaf.context.Context;

import javax.mail.Message.RecipientType;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.*;
import java.util.stream.Collectors;

import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;
import static org.mybatis.dynamic.sql.select.SelectDSL.select;

@Service
public class NotificationServiceImpl implements NotificationService {

  private Logger log = LoggerFactory.getLogger(getClass());

  private final SqlSession sqlSession;

  private final ITemplateEngine templateEngine;

  private final EmailService emailService;

  private final ReportService reportService;

  @Value("${appUrlPrefix: http://localhost:8080/Insight-2.0-te-ui/#/te/}")
  private String appUrlPrefix;

  @Value("${mailfrom: insight-no-reply-local@pccwglobal.com}")
  private String mailFrom;

  private static final String SUBJECT_PENDING_APPROVAL =
      "Employee Travel and Entertainment Application : %s is waiting for your approval";
  private static final String SUBJECT_STATUS_UPDATE =
      "Your Travel and Entertainment Application : %s is %s";
  private static final String SUBJECT_PENDING_GROUP_APPROVAL =
      "PCCW Global - Employee Travel and Entertainment Application : %s is waiting for your approval";

  private static final String TEMPLATE_EMAIL_APPROVER = "email_approver";
  private static final String TEMPLATE_EMAIL_REQUESTER = "email_requester";
  private static final String TEMPLATE_EMAIL_GROUP_APPROVER = "email_group_approver";
  private static final String TEMPLATE_EMAIL_REQUESTER_GROUP_APPROVAL = "email_requester_group_approval";

  @Autowired
  public NotificationServiceImpl(SqlSession sqlSession,
      ITemplateEngine templateEngine, EmailService emailService,
      ReportService reportService) {
    this.sqlSession = sqlSession;
    this.templateEngine = templateEngine;
    this.emailService = emailService;
    this.reportService = reportService;
  }

  public String renderEmailContent(
      String template, CurrentUserVo currentUser, TravelAndEntertainmentVo te, String newStatus) {
    Context context = new Context();
    context.setVariable("appUrlPrefix", appUrlPrefix);
    context.setVariable("currentUser", currentUser);
    context.setVariable("te", te);
    context.setVariable("newStatus", newStatus.toLowerCase());

    return templateEngine.process(template, context);
  }

  public String renderEmailContentForGroupApproval(
      String template, CurrentUserVo currentUser, TravelAndEntertainmentVo te) {
    Context context = new Context();
    context.setVariable("currentUser", currentUser);
    context.setVariable("te", te);

    return templateEngine.process(template, context);
  }

  public void sendEmail(
      CurrentUserVo currentUser,
      String subject,
      List<String> emailAddresses,
      String template,
      TravelAndEntertainmentVo te,
      String newStatus) {
    if (emailAddresses == null || emailAddresses.size() == 0) {
      return;
    }

    for (String address : emailAddresses) {
      Recipient recipient = new Recipient(RecipientType.TO, address);

      EmailRequest email =
          EmailRequestBuilder.anEmailRequest()
              .withSubject(subject)
              .withFrom(mailFrom)
              .withRecipients(Collections.singletonList(recipient))
              .withText(renderEmailContent(template, currentUser, te, newStatus))
              .build();
      emailService.sendEmail(email);
    }
  }

  public void sendEmailToGroup(
      CurrentUserVo currentUser,
      String subject,
      String template,
      TravelAndEntertainmentVo te,
      List<Attachment> attachments
  ) {

    List<String> emailAddresses = getGroupRecipients();

    if (emailAddresses == null || emailAddresses.size() == 0) {
      return;
    }

    log.debug("emailAddresses = {}", emailAddresses);

    List<String> ccList = new ArrayList<>();
    ccList.add(te.getRequesterVo().getEmail());
    ccList.addAll(te.getApprovers().stream().map(a -> a.getEmail()).collect(Collectors.toSet()));
    ccList.add(te.getSalesApproverVo().getEmail());
    ccList.add(te.getCeoApproverVo().getEmail());

    log.debug("ccList = {}", ccList);

    Collection<Recipient> recipients = new HashSet<>();

    recipients.addAll(emailAddresses.stream().map(address -> new Recipient(RecipientType.TO, address)).collect(
        Collectors.toList()));
    recipients.addAll(ccList.stream().map(cc -> new Recipient(RecipientType.CC, cc)).collect(
        Collectors.toList()));

    EmailRequest email =
        EmailRequestBuilder.anEmailRequest()
            .withSubject(subject)
            .withFrom(mailFrom)
            .withRecipients(recipients)
            .withAttachments(attachments)
            .withText(renderEmailContentForGroupApproval(template, currentUser, te))
            .build();
    emailService.sendEmail(email);
  }

  @Override
  public void notifyApprover(
      CurrentUserVo currentUser,
      TravelAndEntertainmentVo te,
      ApproverVo approver,
      GenericCodeVo newStatus) {
    notifyApprovers(currentUser, te, Collections.singletonList(approver), newStatus);
  }

  @Override
  public void notifyApprovers(
      CurrentUserVo currentUser,
      TravelAndEntertainmentVo te,
      List<ApproverVo> approvers,
      GenericCodeVo newStatus) {
    String subject = String.format(SUBJECT_PENDING_APPROVAL, te.getOTRefNo());

    sendEmail(
        currentUser,
        subject,
        approvers.stream().map(StaffInfoVo::getEmail).collect(Collectors.toList()),
        TEMPLATE_EMAIL_APPROVER,
        te,
        newStatus.getDescription());
  }

  @Override
  public void notifyRequesterForStatusChange(
      CurrentUserVo currentUser, CurrentUserVo requesterVo, TravelAndEntertainmentVo te, String action) {
    String subject =
        String.format(SUBJECT_STATUS_UPDATE, te.getOTRefNo(), action);

    sendEmail(
        currentUser,
        subject,
        Collections.singletonList(requesterVo.getEmail()),
        TEMPLATE_EMAIL_REQUESTER,
        te,
        action);
  }

  @Override
  public void notifyGroupApproval(CurrentUserVo currentUser, TravelAndEntertainmentVo te) {
    try {
      String subject =
          String.format(SUBJECT_PENDING_GROUP_APPROVAL, te.getOTRefNo());

      InputStream input =
          new ByteArrayInputStream(
              reportService
                  .getPdfOutputByRefNo("travelReport_preRelease", currentUser.getLoginName(),
                      te)
                  .toByteArray());

      sendEmailToGroup(currentUser, subject,
          TEMPLATE_EMAIL_GROUP_APPROVER, te,
          Collections.singletonList(new Attachment(te.getOTRefNo() + ".pdf", input)));

    } catch (Exception e) {
      log.error("failed to get pdf out", e);
    }
  }

  public List<String> getGroupRecipients() {
    GenericCodeMapper mapper = sqlSession.getMapper(GenericCodeMapper.class);
    return mapper.selectMany(select(GenericCodeDynamicSqlSupport.genericCode.allColumns())
        .from(GenericCodeDynamicSqlSupport.genericCode)
        .where(GenericCodeDynamicSqlSupport.codeType, isEqualTo(
            Constant.CODE_TYPE_TE))
        .and(GenericCodeDynamicSqlSupport.codeCat, isEqualTo(Constant.CODE_CAT_GROUP_EMAIL))
        .and(GenericCodeDynamicSqlSupport.activeFlag, isEqualTo(1)).build().render(
            RenderingStrategies.MYBATIS3)).stream().map(gc -> gc.getCodeValue())
        .collect(Collectors.toList());
  }

  @Override
  public void notifyRequesterForGroupApprovalStatusChange(
      CurrentUserVo currentUser, CurrentUserVo requesterVo, TravelAndEntertainmentVo te, String action) {
    String subject =
        String.format(SUBJECT_STATUS_UPDATE, te.getOTRefNo(), action);

    sendEmail(
        currentUser,
        subject,
        Collections.singletonList(requesterVo.getEmail()),
        TEMPLATE_EMAIL_REQUESTER_GROUP_APPROVAL,
        te,
        action);
  }
}
