package com.pccwglobal.insight.te.controller.v2;

import com.pccwglobal.insight.te.common.vo.ApiError;
import com.pccwglobal.insight.te.common.vo.RelatedTravelAndEntertainmentVo;
import com.pccwglobal.insight.te.common.vo.TravelAndEntertainmentVo;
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
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TeRequestController {

  private final Logger log = LoggerFactory.getLogger(this.getClass());

  private TravelAndEntertainmentService service;

  @Autowired
  public TeRequestController(TravelAndEntertainmentService service) {
    this.service = service;
  }

  @RequestMapping(
      value = "/teRequests/{id}",
      produces = {MediaType.APPLICATION_JSON_VALUE},
      method = RequestMethod.GET)
  public ResponseEntity<TravelAndEntertainmentVo> getTEById(
      @PathVariable(name = "id") Integer id,
      HttpServletRequest request) {
    String currentUsername = request.getHeader("username");
    TravelAndEntertainmentVo te = service.fetchTEById(currentUsername, id);
    if (te != null) {
      return new ResponseEntity<TravelAndEntertainmentVo>(te, HttpStatus.OK);
    } else {
      return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
  }

  @RequestMapping(
      value = "/relatedTE/{id}",
      produces = {MediaType.APPLICATION_JSON_VALUE},
      method = RequestMethod.GET)
  public ResponseEntity<List<RelatedTravelAndEntertainmentVo>> getRelatedTEOfMasterId(
      @PathVariable("id") int id,
      HttpServletRequest request) {
    String currentUsername = request.getHeader("username");
    List<RelatedTravelAndEntertainmentVo> result = service.fetchRelatedTE(currentUsername, id);
    return new ResponseEntity<List<RelatedTravelAndEntertainmentVo>>(result, HttpStatus.OK);
  }

  @RequestMapping(
      value = "/teRequests",
      consumes = {MediaType.APPLICATION_JSON_VALUE},
      method = RequestMethod.POST)
  public ResponseEntity<TravelAndEntertainmentVo> createTE(
      @Valid @RequestBody TravelAndEntertainmentVo te,
      HttpServletRequest request)
      throws Exception {
    log.debug("createTE with post body {}", te);
    String currentUsername = request.getHeader("username");
    TravelAndEntertainmentVo newTE = service.createTE(currentUsername, te);
    if (newTE == null) {
      throw new Exception("Unexpected empty response from creating TE");
    }
    return new ResponseEntity<TravelAndEntertainmentVo>(newTE, HttpStatus.OK);
  }

  @RequestMapping(
      value = "/teRequests/{id}",
      produces = {MediaType.APPLICATION_JSON_VALUE},
      consumes = {MediaType.APPLICATION_JSON_VALUE},
      method = RequestMethod.PUT)
  @CrossOrigin(origins = "*")
  public ResponseEntity<TravelAndEntertainmentVo> updateTEById(
      @PathVariable(name = "id") Integer id,
      @Valid @RequestBody TravelAndEntertainmentVo te,
      HttpServletRequest request)
      throws Exception {
    // String accept = request.getHeader(HttpHeaders.ACCEPT);
    String currentUsername = request.getHeader("username");
    TravelAndEntertainmentVo newTE = service.updateTE(currentUsername, id, te);
    if (newTE == null) {
      throw new Exception("Unexpected empty response from saving TE");
    }
    return new ResponseEntity<TravelAndEntertainmentVo>(newTE, HttpStatus.OK);
  }
}
