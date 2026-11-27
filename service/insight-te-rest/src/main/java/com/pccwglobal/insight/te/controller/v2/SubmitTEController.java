package com.pccwglobal.insight.te.controller.v2;

import com.pccwglobal.insight.te.common.vo.TravelAndEntertainmentVo;
import com.pccwglobal.insight.te.jdbc.service.TravelAndEntertainmentService;
import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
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
public class SubmitTEController {

  private final Logger log = LoggerFactory.getLogger(this.getClass());

  private TravelAndEntertainmentService service;

  @Autowired
  public SubmitTEController(TravelAndEntertainmentService service) {
    this.service = service;
  }

  @RequestMapping(
      value = "/submitTE/{id}",
      produces = {MediaType.APPLICATION_JSON_VALUE},
      method = RequestMethod.POST)
  public ResponseEntity<TravelAndEntertainmentVo> submitTeById(
      @PathVariable("id") Integer id,
      @Valid @RequestBody TravelAndEntertainmentVo te,
      HttpServletRequest request)
      throws Exception {

    String currentUsername = request.getHeader("username");
    TravelAndEntertainmentVo travel = service.submitTE(currentUsername, id, te);
    if (travel == null) {
      throw new Exception("Unexpected empty response from creating TE");
    }
    return new ResponseEntity<>(travel, HttpStatus.OK);
  }
}
