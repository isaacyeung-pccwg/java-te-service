package com.pccwglobal.insight.te.controller.v2;

import com.pccwglobal.insight.te.common.vo.QueryCriteria;
import com.pccwglobal.insight.te.common.vo.SearchResultVo;
import com.pccwglobal.insight.te.jdbc.service.TravelAndEntertainmentService;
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
public class ActionItemsController {

  private final Logger log = LoggerFactory.getLogger(this.getClass());

  private TravelAndEntertainmentService service;

  @Autowired
  public ActionItemsController(TravelAndEntertainmentService service) {
    this.service = service;
  }
  
  @RequestMapping(
      value = "/actionItems",
      produces = {MediaType.APPLICATION_JSON_VALUE},
      method = RequestMethod.GET)
  public ResponseEntity<SearchResultVo> getActionItems(
      @Valid
      @RequestParam(value = "offset", defaultValue = "0", required = false)
          Integer offset,
      @Valid
      @RequestParam(value = "limit", defaultValue = "25", required = false)
          Integer limit,
      @RequestParam(value = "from_date", required = false) String fromDate,
      @RequestParam(value = "to_date", required = false) String toDate,
      @Valid @RequestParam(value = "formStatus", required = false)
          String formStatus,
      @Valid @RequestParam(value = "otRefNo", required = false)
          String otRefNo,
      @Valid @RequestParam(value = "region", required = false) String region,
      @Valid @RequestParam(value = "requester", required = false)
          String requester,
      @Valid @RequestParam(value = "approver", required = false)
          String approver,
      @Valid @RequestParam(value = "country", required = false)
          String country,
      @Valid @RequestParam(value = "salesApprover", required = false)
          String salesApprover,
      @Valid @RequestParam(value = "travelClass", required = false)
          String travelClass,
      @Valid @RequestParam(value = "sort_by", required = false) String sortBy,
      @Valid @RequestParam(value = "sort_direction", required = false)
          String sortDirection,
      HttpServletRequest request) {

    String currentUsername = request.getHeader("username");

    QueryCriteria query = new QueryCriteria();
    if (otRefNo != null && !otRefNo.isEmpty()) {
      query.setRefNo(otRefNo);
    }
    if (country != null && !country.isEmpty()) {
      query.setCountryId(country);
    }
    if (formStatus != null && !formStatus.isEmpty()) {
      query.setFormStatus(formStatus);
    }
    if (travelClass != null && !travelClass.isEmpty()) {
      query.setTravelClass(travelClass);
    }
    if (fromDate != null && toDate != null) {
      query.setDateFrom(fromDate);
      query.setDateTo(toDate);
    }
    if (approver != null && !approver.isEmpty()) {
      query.setApproverLogin(approver);
    }
    if (region != null && !region.isEmpty()) {
      query.setRegion(region);
    }
    if (sortBy != null && !sortBy.isEmpty()) {
      query.setSortBy(sortBy);
    }
    if (sortDirection != null && !sortDirection.isEmpty()) {
      query.setSortDirection(sortDirection);
    }
    query.setOffset(offset);
    query.setLimit(limit);

    SearchResultVo result = service.fetchActionItemsForUser(currentUsername, query);

    return new ResponseEntity<>(result, HttpStatus.OK);
  }
}
