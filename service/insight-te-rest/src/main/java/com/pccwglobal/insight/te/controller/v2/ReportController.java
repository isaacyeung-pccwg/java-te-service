package com.pccwglobal.insight.te.controller.v2;

import com.pccwglobal.insight.te.common.vo.TravelAndEntertainmentVo;
import com.pccwglobal.insight.te.jdbc.service.ReportService;
import com.pccwglobal.insight.te.jdbc.service.TravelAndEntertainmentService;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import javax.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/report")
public class ReportController {

  @Autowired
  ReportService reportService;

  @Autowired
  TravelAndEntertainmentService teService;
  
  private final Logger log = LoggerFactory.getLogger(this.getClass());

  @RequestMapping(
      value = "/TE{refNo}.pdf",
      method = RequestMethod.GET,
      produces = {MediaType.APPLICATION_PDF_VALUE})
  public ResponseEntity<InputStreamResource> getPdfReport(
      @PathVariable(value = "refNo") String refNo, HttpServletRequest request) throws Exception {
    String currentUsername = request.getHeader("username");

    if (StringUtils.isBlank(currentUsername)) {
      return new ResponseEntity<>(HttpStatus.FORBIDDEN);
    }

    Boolean isPreReleaseUser = teService.isPrereleaseUser(currentUsername);
    final String reportName = isPreReleaseUser ? "travelReport_preRelease" : "travelReport";
    TravelAndEntertainmentVo te = teService.fetchTEByRefNo(currentUsername, "TE" + refNo);

    InputStream input =
        new ByteArrayInputStream(
            reportService
                .getPdfOutputByRefNo(reportName, currentUsername, te)
                .toByteArray());

    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_PDF);
    headers.setCacheControl("must-revalidate, post-check=0, pre-check=0");
    return new ResponseEntity<>(new InputStreamResource(input), HttpStatus.OK);
  }
}
