package com.pccwglobal.insight.te.controller.v2;

import com.pccwglobal.insight.te.jdbc.mapper.WebService;
import com.pccwglobal.insight.te.service.WebServiceService;
import com.pccwglobal.insight.te.jdbc.mapper.WebServiceDynamicSqlSupport;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SecurityController {

  private final Logger logger = LoggerFactory.getLogger(this.getClass());

  private WebServiceService service;

  @Autowired
  public SecurityController(WebServiceService service) {
    this.service = service;
  }

  @RequestMapping(
      value = "/authCheck/{username}",
      produces = {MediaType.APPLICATION_JSON_VALUE},      
      method = RequestMethod.POST)
  
  public ResponseEntity<List<WebService>> authCheck(
		  @PathVariable("username") String username, HttpServletRequest request)
      throws Exception {
	  
	logger.info("Auth Checking...");

    String currentUsername = request.getHeader("username");
    List<WebService> webServiceList = service.getWebServiceListByUser(currentUsername);
    if (webServiceList == null) {
      throw new Exception("Unexpected empty response from creating TE");
    }
    return new ResponseEntity<List<WebService>>(webServiceList, HttpStatus.OK);
  }
}
