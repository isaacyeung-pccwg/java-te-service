package com.pccwglobal.insight.te.common.vo;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import java.io.Serializable;
import java.util.List;

@JsonAutoDetect
public class ConfigVo implements Serializable {

  public static final long serialVersionUID = 1L;

  private String username;

  private String userKey;

  private CurrentUserVo currentUser;

  private TravelClassVo[] availableTravelEntitlements;

  private List<CountryVo> availableCountryList;

  private List<GenericCodeVo> availableTEStatusList;

  private List<StaffRegionVo> availableStaffRegionList;

  private List<SalesRegionVo> availableSalesRegionList;

  private List<SalesApproverVo> availableSalesHeadList;

  private List<CityVo> availableCityList;

  private List<ApproverVo> availableApproverList;

  private List<EventVo> availableEventsList;

  private List<EventVo> allRecentEventsList;

  private List<GenericCodeVo> availableJoinEventReasonList;

  private ApproverVo ceoApprover;

  private List<StaffInfoVo> allStaffs;

  private List<String> smts;

  public TravelClassVo[] getAvailableTravelEntitlements() {
    return TravelClassVo.values();
  }

  public List<CountryVo> getAvailableCountryList() {
    return availableCountryList;
  }

  public void setAvailableCountryList(List<CountryVo> availableCountryList) {
    this.availableCountryList = availableCountryList;
  }

  public List<GenericCodeVo> getAvailableTEStatusList() {
    return availableTEStatusList;
  }

  public void setAvailableTEStatusList(List<GenericCodeVo> availableTEStatusList) {
    this.availableTEStatusList = availableTEStatusList;
  }

  public List<StaffRegionVo> getAvailableStaffRegionList() {
    return availableStaffRegionList;
  }

  public void setAvailableStaffRegionList(List<StaffRegionVo> availableStaffRegionList) {
    this.availableStaffRegionList = availableStaffRegionList;
  }

  public List<SalesApproverVo> getAvailableSalesHeadList() {
    return availableSalesHeadList;
  }

  public void setAvailableSalesHeadList(List<SalesApproverVo> availableSalesHeadList) {
    this.availableSalesHeadList = availableSalesHeadList;
  }

  public List<CityVo> getAvailableCityList() {
    return availableCityList;
  }

  public void setAvailableCityList(List<CityVo> availableCityList) {
    this.availableCityList = availableCityList;
  }

  public List<ApproverVo> getAvailableApproverList() {
    return availableApproverList;
  }

  public void setAvailableApproverList(List<ApproverVo> availableApproverList) {
    this.availableApproverList = availableApproverList;
  }

  public String getUsername() {
    return username;
  }

  public void setUsername(String username) {
    this.username = username;
  }

  public String getUserKey() {
    return userKey;
  }

  public void setUserKey(String userKey) {
    this.userKey = userKey;
  }

  public CurrentUserVo getCurrentUser() {
    return currentUser;
  }

  public void setCurrentUser(CurrentUserVo currentUser) {
    this.currentUser = currentUser;
  }

  public List<GenericCodeVo> getAvailableJoinEventReasonList() {
    return availableJoinEventReasonList;
  }

  public void setAvailableJoinEventReasonList(List<GenericCodeVo> availableJoinEventReasonList) {
    this.availableJoinEventReasonList = availableJoinEventReasonList;
  }

  public List<EventVo> getAvailableEventsList() {
    return availableEventsList;
  }

  public void setAvailableEventsList(List<EventVo> availableEventsList) {
    this.availableEventsList = availableEventsList;
  }

  public List<EventVo> getAllRecentEventsList() {
    return allRecentEventsList;
  }

  public void setAllRecentEventsList(List<EventVo> allRecentEventsList) {
    this.allRecentEventsList = allRecentEventsList;
  }

  public List<SalesRegionVo> getAvailableSalesRegionList() {
    return availableSalesRegionList;
  }

  public void setAvailableSalesRegionList(List<SalesRegionVo> availableSalesRegionList) {
    this.availableSalesRegionList = availableSalesRegionList;
  }

  public ApproverVo getCeoApprover() {
    return ceoApprover;
  }

  public void setCeoApprover(ApproverVo ceoApprover) {
    this.ceoApprover = ceoApprover;
  }

  public List<StaffInfoVo> getAllStaffs() {
    return allStaffs;
  }

  public void setAllStaffs(List<StaffInfoVo> allStaffs) {
    this.allStaffs = allStaffs;
  }

  public List<String> getSmts() {
    return smts;
  }

  public void setSmts(List<String> smts) {
    this.smts = smts;
  }
}
