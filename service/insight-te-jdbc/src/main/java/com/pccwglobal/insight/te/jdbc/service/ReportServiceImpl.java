package com.pccwglobal.insight.te.jdbc.service;

import static com.pccwglobal.insight.te.common.constant.Constant.STATUS_APPROVED;

import com.pccwglobal.insight.te.common.vo.TravelAndEntertainmentVo;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Writer;
import javax.validation.constraints.NotNull;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Document.OutputSettings.Syntax;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.thymeleaf.ITemplateEngine;
import org.thymeleaf.context.Context;
import org.thymeleaf.util.StringUtils;
import org.xhtmlrenderer.pdf.ITextRenderer;

@Service
public class ReportServiceImpl implements ReportService {

  private final Logger log = LoggerFactory.getLogger(this.getClass());

  private ITemplateEngine template;

  @Autowired
  public ReportServiceImpl(ITemplateEngine template) {
    this.template = template;
  }

  @Override
  public ByteArrayOutputStream getPdfOutput(String reportName, String login, TravelAndEntertainmentVo te)
      throws Exception {
    try {
      ByteArrayOutputStream baos = new ByteArrayOutputStream();
      Writer writer = new PrintWriter(baos);
      getHtmlOutput(reportName, login, te, writer);

      return getByteArrayOutputStream(baos);
    } catch (Exception ex) {
      log.error(ex.getMessage(), ex);
      return null;
    }
  }

  @NotNull
  private ByteArrayOutputStream getByteArrayOutputStream(ByteArrayOutputStream baos)
      throws IOException {
    ByteArrayInputStream input = new ByteArrayInputStream(baos.toByteArray());
    final Document document = Jsoup.parse(input, null, "");
    document.outputSettings().syntax(Syntax.xml);

    ITextRenderer renderer = new ITextRenderer();
    renderer.setDocumentFromString(document.html());
    renderer.layout();

    ByteArrayOutputStream output = new ByteArrayOutputStream();
    renderer.createPDF(output);
    return output;
  }

  private String replaceLineBreakToBr(String text) {
    if (text != null) {
      return text.replace("\r", "").replace("\n", "<br />");
    }

    return null;
  }

  private void preprocessTe(TravelAndEntertainmentVo te) {
    te.setTravelFareJust(replaceLineBreakToBr(te.getTravelFareJust()));
    te.setHotelJust(replaceLineBreakToBr(te.getHotelJust()));
    te.setAddTptJust(replaceLineBreakToBr(te.getAddTptJust()));
    te.setAddRemark(replaceLineBreakToBr(te.getAddRemark()));
    te.setOthrExpDesc(replaceLineBreakToBr(te.getOthrExpDesc()));
  }

  private Context prepareTemplateContext(TravelAndEntertainmentVo te) {
    Context context = new Context();
    double relatedTotal =
        te.getRelatedTEs().stream()
            .mapToDouble(
                t ->
                    t.getStatus() != null
                            && t.getStatus().getCodeValue().equalsIgnoreCase(STATUS_APPROVED)
                        ? t.getBalance().doubleValue()
                        : 0)
            .sum();

    preprocessTe(te);
    te.getRelatedTEs().removeIf(t -> t.getId().equals(te.getID()));
    context.setVariable("te", te);
    context.setVariable("relatedTotalBlance", relatedTotal);
    context.setVariable(
        "grandTotal",
        te.getMasterTE() != null
            ? te.getMasterTE().getBalance() != null
                ? te.getMasterTE().getBalance().doubleValue() + relatedTotal
                : 0.00 + relatedTotal
            : te.getBalance() != null
                ? te.getBalance().doubleValue() + relatedTotal
                : relatedTotal);
    return context;
  }

  @Override
  public ByteArrayOutputStream getPdfOutputByRefNo(String reportName, String login, TravelAndEntertainmentVo te)
      throws Exception {
    try {
      ByteArrayOutputStream baos = new ByteArrayOutputStream();
      Writer writer = new PrintWriter(baos);
      getHtmlOutputByRefNo(reportName, login, te, writer);

      return getByteArrayOutputStream(baos);
    } catch (Exception ex) {
      log.error(ex.getMessage(), ex);
      return null;
    }
  }

  @Override
  public void getHtmlOutput(String reportName, String login, TravelAndEntertainmentVo te, Writer writer) {
    try {
//      TravelAndEntertainmentVo te = teService.fetchTEById(login, teId);
      template.process(reportName, prepareTemplateContext(te), writer);
    } catch (Exception ex) {
      log.error(ex.getMessage(), ex);
    }
  }

  @Override
  public void getHtmlOutputByRefNo(String reportName, String login, TravelAndEntertainmentVo te, Writer writer) {
    try {
//      TravelAndEntertainmentVo te = teService.fetchTEByRefNo(login, refNo);
      template.process(reportName, prepareTemplateContext(te), writer);
    } catch (Exception ex) {
      log.error(ex.getMessage(), ex);
    }
  }
}
