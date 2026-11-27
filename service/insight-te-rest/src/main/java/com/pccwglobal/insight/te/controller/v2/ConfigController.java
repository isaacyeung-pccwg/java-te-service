package com.pccwglobal.insight.te.controller.v2;

import com.pccwglobal.insight.te.common.vo.ConfigVo;

import com.pccwglobal.insight.te.common.vo.CurrentUserVo;
import com.pccwglobal.insight.te.jdbc.service.TravelAndEntertainmentService;
import com.pccwglobal.insight.te.service.InsightSsoService;
import com.pccwglobal.insight.te.service.WebServiceService;
import javax.servlet.http.HttpServletRequest;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller("ConfigController")
public class ConfigController {

  private static final Logger logger = LoggerFactory.getLogger(ConfigController.class);

  private TravelAndEntertainmentService service;
  private WebServiceService webService;

  private InsightSsoService sso;

  @Autowired
  public ConfigController(TravelAndEntertainmentService service, WebServiceService webService, InsightSsoService sso) {
    this.service = service;
    this.sso = sso;
    this.webService = webService;
  }

  @RequestMapping(
      value = "/config",
      produces = {MediaType.APPLICATION_JSON_VALUE},
      method = RequestMethod.GET)
  public ResponseEntity<ConfigVo> getConfig(HttpServletRequest request) {
    String username = request.getHeader("username");
    ConfigVo config = new ConfigVo();
    config.setUsername(username);
    config.setAvailableCountryList(service.fetchAllCountries());
    config.setAvailableTEStatusList(service.fetchGenericCodesOfApprovalStatus(username));
    config.setAvailableSalesRegionList(service.fetchAllSalesRegions());
    config.setAvailableStaffRegionList(service.fetchAllStaffRegions());
    config.setAvailableApproverList(service.fetchApprovers(username));
    config.setAvailableSalesHeadList(service.fetchSalesApprovers(username));
    config.setAvailableJoinEventReasonList(service.fetchGenericCodesOfJoinEventReason());
    config.setAvailableEventsList(service.fetchAvailableEventsOfRecentYears(username, 1));
    config.setAllRecentEventsList(service.fetchAllEventsOfRecentYears(username, 3));
    config.setCeoApprover(service.fetchCEOApprover(username));
    config.setAllStaffs(service.fetchPeopleByPartialMatch(username, ""));
    config.setSmts(service.fetchAllSmts());

    return new ResponseEntity<>(config, HttpStatus.OK);
  }

  @RequestMapping(
      value = "/currentUser",
      produces = {MediaType.APPLICATION_JSON_VALUE},
      method = RequestMethod.GET)
  public ResponseEntity<CurrentUserVo> getCurrentUser(HttpServletRequest request) {
    String username = request.getHeader("username");
    logger.debug("TE Current User : {}", username);
    CurrentUserVo vo = service.fetchCurrentUserByLogin(username);
    
    vo.setRoles(sso.getRolesOfLogin(username));
    
    return new ResponseEntity<>(vo, HttpStatus.OK);
  }
}
