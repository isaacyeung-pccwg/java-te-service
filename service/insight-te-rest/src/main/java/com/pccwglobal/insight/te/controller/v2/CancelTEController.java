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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CancelTEController {

  private final Logger log = LoggerFactory.getLogger(this.getClass());

  private TravelAndEntertainmentService service;

  @Autowired
  public CancelTEController(TravelAndEntertainmentService service) {
    this.service = service;
  }

  @RequestMapping(
      value = "/cancelRequest/{id}",
      produces = {MediaType.APPLICATION_JSON_VALUE},
      method = RequestMethod.POST)
  public ResponseEntity<TravelAndEntertainmentVo> cancelTEById(
      @PathVariable("id") Integer id, HttpServletRequest request)
      throws NotFoundException, UnauthorizedException {

    String currentUsername = request.getHeader("username");    

    try {
    	TravelAndEntertainmentVo te = service.cancelTE(currentUsername, id);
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
