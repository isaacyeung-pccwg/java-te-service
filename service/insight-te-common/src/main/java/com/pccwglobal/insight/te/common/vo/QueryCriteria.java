package com.pccwglobal.insight.te.common.vo;

public class QueryCriteria {

  private Integer offset;

  private Integer limit;

  private String dateFrom;
  private String dateTo;
  private String formStatus;
  private String refNo;
  private String region;
  private String requesterLogin;
  private String approverLogin;
  private String countryId;
  private String salesApproverLogin;
  private String travelClass;
  private String sortBy;
  private String sortDirection;
  private Integer eventId;
  private Integer teId;

  public Integer getOffset() {
    return offset;
  }

  public void setOffset(Integer offset) {
    this.offset = offset;
  }

  public Integer getLimit() {
    return limit;
  }

  public void setLimit(Integer limit) {
    this.limit = limit;
  }

  public String getDateFrom() {
    return dateFrom;
  }

  public void setDateFrom(String dateFrom) {
    this.dateFrom = dateFrom;
  }

  public String getDateTo() {
    return dateTo;
  }

  public void setDateTo(String dateTo) {
    this.dateTo = dateTo;
  }

  public String getFormStatus() {
    return formStatus;
  }

  public void setFormStatus(String formStatus) {
    this.formStatus = formStatus;
  }

  public String getRefNo() {
    return refNo;
  }

  public void setRefNo(String refNo) {
    this.refNo = refNo;
  }

  public String getRegion() {
    return region;
  }

  public void setRegion(String region) {
    this.region = region;
  }

  public String getRequesterLogin() {
    return requesterLogin;
  }

  public void setRequesterLogin(String requesterLogin) {
    this.requesterLogin = requesterLogin;
  }

  public String getApproverLogin() {
    return approverLogin;
  }

  public void setApproverLogin(String approverLogin) {
    this.approverLogin = approverLogin;
  }

  public String getCountryId() {
    return countryId;
  }

  public void setCountryId(String countryId) {
    this.countryId = countryId;
  }

  public String getSalesApproverLogin() {
    return salesApproverLogin;
  }

  public void setSalesApproverLogin(String salesApproverLogin) {
    this.salesApproverLogin = salesApproverLogin;
  }

  public String getTravelClass() {
    return travelClass;
  }

  public void setTravelClass(String travelClass) {
    this.travelClass = travelClass;
  }

  public String getSortBy() {
    return sortBy;
  }

  public void setSortBy(String sortBy) {
    this.sortBy = sortBy;
  }

  public String getSortDirection() {
    return sortDirection;
  }

  public void setSortDirection(String sortDirection) {
    this.sortDirection = sortDirection;
  }

  public Integer getEventId() {
    return eventId;
  }

  public void setEventId(Integer eventId) {
    this.eventId = eventId;
  }

  public Integer getTeId() {
    return teId;
  }

  public void setTeId(Integer teId) {
    this.teId = teId;
  }

  public static final class QueryCriteriaBuilder {

    private QueryCriteria queryCriteria;

    private QueryCriteriaBuilder() {
      queryCriteria = new QueryCriteria();
    }

    public static QueryCriteriaBuilder aQueryCriteria() {
      return new QueryCriteriaBuilder();
    }

    public QueryCriteriaBuilder withOffset(int offset) {
      queryCriteria.setOffset(offset);
      return this;
    }

    public QueryCriteriaBuilder withLimit(int limit) {
      queryCriteria.setLimit(limit);
      return this;
    }

    public QueryCriteriaBuilder withDateFrom(String dateFrom) {
      queryCriteria.setDateFrom(dateFrom);
      return this;
    }

    public QueryCriteriaBuilder withDateTo(String dateTo) {
      queryCriteria.setDateTo(dateTo);
      return this;
    }

    public QueryCriteriaBuilder withFormStatus(String formStatus) {
      queryCriteria.setFormStatus(formStatus);
      return this;
    }

    public QueryCriteriaBuilder withRefNo(String refNo) {
      queryCriteria.setRefNo(refNo);
      return this;
    }

    public QueryCriteriaBuilder withRegion(String region) {
      queryCriteria.setRegion(region);
      return this;
    }

    public QueryCriteriaBuilder withRequesterLogin(String requesterLogin) {
      queryCriteria.setRequesterLogin(requesterLogin);
      return this;
    }

    public QueryCriteriaBuilder withApproverLogin(String approverLogin) {
      queryCriteria.setApproverLogin(approverLogin);
      return this;
    }

    public QueryCriteriaBuilder withCountryId(String countryId) {
      queryCriteria.setCountryId(countryId);
      return this;
    }

    public QueryCriteriaBuilder withSalesApproverLogin(String salesApproverLogin) {
      queryCriteria.setSalesApproverLogin(salesApproverLogin);
      return this;
    }

    public QueryCriteriaBuilder withTravelClass(String travelClass) {
      queryCriteria.setTravelClass(travelClass);
      return this;
    }

    public QueryCriteriaBuilder withSortBy(String sortBy) {
      queryCriteria.setSortBy(sortBy);
      return this;
    }

    public QueryCriteriaBuilder withSortDirection(String sortDirection) {
      queryCriteria.setSortDirection(sortDirection);
      return this;
    }

    public QueryCriteriaBuilder withEventId(int eventId) {
      queryCriteria.setEventId(eventId);
      return this;
    }

    public QueryCriteriaBuilder withTeId(int teId) {
      queryCriteria.setTeId(teId);
      return this;
    }

    public QueryCriteria build() {
      return queryCriteria;
    }
  }
}
