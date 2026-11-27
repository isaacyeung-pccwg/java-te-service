package com.pccwglobal.insight.te.controller.v2;

import com.pccwglobal.insight.te.common.exception.NotFoundException;
import com.pccwglobal.insight.te.common.exception.UnauthorizedException;
import com.pccwglobal.insight.te.common.vo.TravelAndEntertainmentVo;
import com.pccwglobal.insight.te.jdbc.service.TravelAndEntertainmentService;
import javax.servlet.http.HttpServletRequest;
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
public class HoldTEController {

  private final Logger log = LoggerFactory.getLogger(this.getClass());

  private TravelAndEntertainmentService service;

  @Autowired
  public HoldTEController(TravelAndEntertainmentService service) {
    this.service = service;
  }

  @RequestMapping(
      value = "/holdRequest/{id}",
      consumes = {MediaType.APPLICATION_JSON_VALUE},
      produces = {MediaType.APPLICATION_JSON_VALUE},
      method = RequestMethod.POST)
  public ResponseEntity<TravelAndEntertainmentVo> holdTEById(
      @PathVariable("id") Integer id,
      @RequestBody String reason,
      HttpServletRequest request) throws Exception {

    String currentUsername = request.getHeader("username");
    reason = reason.substring(1, reason.length() - 1);
    
    try {
    	TravelAndEntertainmentVo te = service.holdTE(currentUsername, id, reason);
    	return new ResponseEntity<>(te, HttpStatus.OK);
   } catch (UnauthorizedException ue) {
   		log.error("UnauthorizedException of TE [" + id + "] :" + ue.getMessage());
   		return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
   } catch (NotFoundException nfe) {
   		log.error("UnauthorizedException of TE [" + id + "] :" + nfe.getMessage());
   		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
   }
  }
}
