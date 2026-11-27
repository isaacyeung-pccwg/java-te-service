package com.pccwglobal.insight.te.jdbc.service;

import com.pccwglobal.insight.te.common.vo.TravelAndEntertainmentVo;
import java.io.ByteArrayOutputStream;
import java.io.Writer;

public interface ReportService {

  ByteArrayOutputStream getPdfOutput(String reportName, String login, TravelAndEntertainmentVo te) throws Exception;

  ByteArrayOutputStream getPdfOutputByRefNo(String reportName, String login, TravelAndEntertainmentVo te)
      throws Exception;

  void getHtmlOutput(String reportName, String login, TravelAndEntertainmentVo te, Writer writer);

  void getHtmlOutputByRefNo(String reportName, String login, TravelAndEntertainmentVo te, Writer writer);
}
