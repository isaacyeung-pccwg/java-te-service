package com.pccwglobal.insight.te.controller.v2;

import com.pccwglobal.insight.te.service.CacheService;
import javax.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller("CacheController")
@RequestMapping("cache")
public class CacheController {

  private static final Logger log = LoggerFactory.getLogger(CacheController.class);

  private CacheService service;

  @Autowired
  public CacheController(CacheService service) {
    this.service = service;
  }

  @RequestMapping(
      value = "/clearAll",
      produces = {MediaType.APPLICATION_JSON_VALUE},
      method = RequestMethod.POST)
  public ResponseEntity<Void> clearAllCache(HttpServletRequest request) {
    log.debug("clearing all cache manually");
    String username = request.getHeader("username");
    service.clearAllCache();
    return new ResponseEntity<>(HttpStatus.OK);
  }
}
