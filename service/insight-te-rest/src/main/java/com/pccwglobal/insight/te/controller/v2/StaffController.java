package com.pccwglobal.insight.te.controller.v2;

import com.pccwglobal.insight.te.common.vo.StaffInfoVo;
import com.pccwglobal.insight.te.jdbc.service.TravelAndEntertainmentService;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StaffController {

  private final Logger log = LoggerFactory.getLogger(this.getClass());

  private TravelAndEntertainmentService service;

  @Autowired
  public StaffController(TravelAndEntertainmentService service) {
    this.service = service;
  }

  @RequestMapping(
      value = "/staffInfo",
      produces = {MediaType.APPLICATION_JSON_VALUE},
      method = RequestMethod.GET)
  public ResponseEntity<List<StaffInfoVo>> getStaffsByPartialMatch(
      @Valid
      @RequestParam(value = "search", defaultValue = "", required = false)
          String search,
      HttpServletRequest request) {

    String currentUsername = request.getHeader("username");
    List<StaffInfoVo> result = service.fetchPeopleByPartialMatch(currentUsername, search);
    return new ResponseEntity<>(result, HttpStatus.OK);
  }
}
