package com.pccwglobal.insight.te.common.vo;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@JsonAutoDetect
public class TravelAndEntertainmentVo {

  private static final long serialVersionUID = 1L;

  private Integer ID;

  private String OTRefNo;

  private Integer masterOT;

  private RelatedTravelAndEntertainmentVo masterTE;

  private Date reqDate;

  private String createdBy;

  private String requester;

  private String position;

  private String department;

  private String localCcy;

  private String travelClass;

  private BigDecimal balance;

  private String coverDuty;

  private String BUCFO;

  private String formStatus;

  private Boolean joinEvent;

  private String addRemark;

  private String othrExpDesc;

  private String holdReason;

  private CurrentUserVo requesterVo;

  private StaffInfoVo creatorVo;

  private StaffInfoVo coverDutyVo;

  private List<ApproverVo> approvers = new ArrayList<>();

  private ApproverVo salesApproverVo;

  private ApproverVo ceoApproverVo;

  private GenericCodeVo formStatusVo;
  private String positionText;

  private String departmentText;
  private String localCurrencyName;

  private List<TravelPlanVo> travelPlans = new ArrayList<TravelPlanVo>();

  private List<JoinEventVo> joinEvents = new ArrayList<>();

  private List<RelatedTravelAndEntertainmentVo> relatedTEs = new ArrayList<>();

  private List<String> avaiableActions = new ArrayList<String>();

  private Long numOfAdditionalRequests = 0L;

  private List<String> availableActions = new ArrayList<>();

  private String hotelJust;
  private String travelFareJust;
  private String addTptJust;
  private Boolean groupApproval;

  private ApproverVo groupApproverVo;

  private List<EventLogVo> eventLogVos = new ArrayList<>();

  public CurrentUserVo getRequesterVo() {
    return requesterVo;
  }

  public void setRequesterVo(CurrentUserVo requesterVo) {
    this.requesterVo = requesterVo;
  }

  public StaffInfoVo getCreatorVo() {
    return creatorVo;
  }

  public void setCreatorVo(StaffInfoVo creatorVo) {
    this.creatorVo = creatorVo;
  }

  public StaffInfoVo getCoverDutyVo() {
    return coverDutyVo;
  }

  public void setCoverDutyVo(StaffInfoVo coverDutyVo) {
    this.coverDutyVo = coverDutyVo;
  }

  public List<ApproverVo> getApprovers() {
    return approvers;
  }

  public void setApprovers(List<ApproverVo> approvers) {
    this.approvers = approvers;
  }

  public String getPositionText() {
    return positionText;
  }

  public void setPositionText(String positionText) {
    this.positionText = positionText;
  }

  public String getDepartmentText() {
    return departmentText;
  }

  public void setDepartmentText(String departmentText) {
    this.departmentText = departmentText;
  }

  public String getLocalCurrencyName() {
    return localCurrencyName;
  }

  public void setLocalCurrencyName(String localCurrencyName) {
    this.localCurrencyName = localCurrencyName;
  }

  public List<TravelPlanVo> getTravelPlans() {
    return travelPlans;
  }

  public void setTravelPlans(List<TravelPlanVo> plans) {
    this.travelPlans = plans;
  }

  public List<String> getAvaiableActions() {
    return avaiableActions;
  }

  public void setAvaiableActions(List<String> avaiableActions) {
    this.avaiableActions = avaiableActions;
  }

  public Long getNumOfAdditionalRequests() {
    return numOfAdditionalRequests;
  }

  public void setNumOfAdditionalRequests(Long numOfAdditionalRequests) {
    this.numOfAdditionalRequests = numOfAdditionalRequests;
  }

  public List<JoinEventVo> getJoinEvents() {
    return joinEvents;
  }

  public void setJoinEvents(List<JoinEventVo> joinEvents) {
    this.joinEvents = joinEvents;
  }

  public ApproverVo getSalesApproverVo() {
    return salesApproverVo;
  }

  public void setSalesApproverVo(ApproverVo salesApproverVo) {
    this.salesApproverVo = salesApproverVo;
  }

  public ApproverVo getCeoApproverVo() {
    return ceoApproverVo;
  }

  public void setCeoApproverVo(ApproverVo ceoApproverVo) {
    this.ceoApproverVo = ceoApproverVo;
  }

  public GenericCodeVo getFormStatusVo() {
    return formStatusVo;
  }

  public void setFormStatusVo(GenericCodeVo formStatusVo) {
    this.formStatusVo = formStatusVo;
  }

  public List<RelatedTravelAndEntertainmentVo> getRelatedTEs() {
    return relatedTEs;
  }

  public void setRelatedTEs(List<RelatedTravelAndEntertainmentVo> relatedTEs) {
    this.relatedTEs = relatedTEs;
  }

  public Integer getID() {
    return ID;
  }

  public void setID(Integer ID) {
    this.ID = ID;
  }

  public String getOTRefNo() {
    return OTRefNo;
  }

  public void setOTRefNo(String OTRefNo) {
    this.OTRefNo = OTRefNo;
  }

  public Integer getMasterOT() {
    return masterOT;
  }

  public void setMasterOT(Integer masterOT) {
    this.masterOT = masterOT;
  }

  public Date getReqDate() {
    return reqDate;
  }

  public void setReqDate(Date reqDate) {
    this.reqDate = reqDate;
  }

  public String getCreatedBy() {
    return createdBy;
  }

  public void setCreatedBy(String createdBy) {
    this.createdBy = createdBy;
  }

  public String getRequester() {
    return requester;
  }

  public void setRequester(String requester) {
    this.requester = requester;
  }

  public String getPosition() {
    return position;
  }

  public void setPosition(String position) {
    this.position = position;
  }

  public String getDepartment() {
    return department;
  }

  public void setDepartment(String department) {
    this.department = department;
  }

  public String getLocalCcy() {
    return localCcy;
  }

  public void setLocalCcy(String localCcy) {
    this.localCcy = localCcy;
  }

  public String getTravelClass() {
    return travelClass;
  }

  public void setTravelClass(String travelClass) {
    this.travelClass = travelClass;
  }

  public BigDecimal getBalance() {
    return balance;
  }

  public void setBalance(BigDecimal balance) {
    this.balance = balance;
  }

  public String getCoverDuty() {
    return coverDuty;
  }

  public void setCoverDuty(String coverDuty) {
    this.coverDuty = coverDuty;
  }

  public String getBUCFO() {
    return BUCFO;
  }

  public void setBUCFO(String BUCFO) {
    this.BUCFO = BUCFO;
  }

  public String getFormStatus() {
    return formStatus;
  }

  public void setFormStatus(String formStatus) {
    this.formStatus = formStatus;
  }

  public Boolean getJoinEvent() {
    return joinEvent;
  }

  public void setJoinEvent(Boolean joinEvent) {
    this.joinEvent = joinEvent;
  }

  public String getAddRemark() {
    return addRemark;
  }

  public void setAddRemark(String addRemark) {
    this.addRemark = addRemark;
  }

  public String getOthrExpDesc() {
    return othrExpDesc;
  }

  public void setOthrExpDesc(String othrExpDesc) {
    this.othrExpDesc = othrExpDesc;
  }

  public String getHoldReason() {
    return holdReason;
  }

  public void setHoldReason(String holdReason) {
    this.holdReason = holdReason;
  }

  public RelatedTravelAndEntertainmentVo getMasterTE() {
    return masterTE;
  }

  public void setMasterTE(RelatedTravelAndEntertainmentVo masterTE) {
    this.masterTE = masterTE;
  }

  public List<String> getAvailableActions() {
    return availableActions;
  }

  public void setAvailableActions(List<String> availableActions) {
    this.availableActions = availableActions;
  }

  public String getHotelJust() {
    return hotelJust;
  }

  public void setHotelJust(String hotelJust) {
    this.hotelJust = hotelJust;
  }

  public String getTravelFareJust() {
    return travelFareJust;
  }

  public void setTravelFareJust(String travelFareJust) {
    this.travelFareJust = travelFareJust;
  }

  public String getAddTptJust() {
    return addTptJust;
  }

  public void setAddTptJust(String addTptJust) {
    this.addTptJust = addTptJust;
  }

  public Boolean getGroupApproval() {
    return groupApproval;
  }

  public void setGroupApproval(Boolean groupApproval) {
    this.groupApproval = groupApproval;
  }

  public ApproverVo getGroupApproverVo() {
    return groupApproverVo;
  }

  public void setGroupApproverVo(ApproverVo groupApproverVo) {
    this.groupApproverVo = groupApproverVo;
  }

  @Override
  public String toString() {
    return "TravelAndEntertainmentVo{" +
        "ID=" + ID +
        ", OTRefNo='" + OTRefNo + '\'' +
        ", masterOT=" + masterOT +
        ", masterTE=" + masterTE +
        ", reqDate=" + reqDate +
        ", createdBy='" + createdBy + '\'' +
        ", requester='" + requester + '\'' +
        ", position='" + position + '\'' +
        ", department='" + department + '\'' +
        ", localCcy='" + localCcy + '\'' +
        ", travelClass='" + travelClass + '\'' +
        ", balance=" + balance +
        ", coverDuty='" + coverDuty + '\'' +
        ", BUCFO='" + BUCFO + '\'' +
        ", formStatus='" + formStatus + '\'' +
        ", joinEvent=" + joinEvent +
        ", addRemark='" + addRemark + '\'' +
        ", othrExpDesc='" + othrExpDesc + '\'' +
        ", holdReason='" + holdReason + '\'' +
        ", requesterVo=" + requesterVo +
        ", creatorVo=" + creatorVo +
        ", coverDutyVo=" + coverDutyVo +
        ", approvers=" + approvers +
        ", salesApproverVo=" + salesApproverVo +
        ", ceoApproverVo=" + ceoApproverVo +
        ", formStatusVo=" + formStatusVo +
        ", positionText='" + positionText + '\'' +
        ", departmentText='" + departmentText + '\'' +
        ", localCurrencyName='" + localCurrencyName + '\'' +
        ", travelPlans=" + travelPlans +
        ", joinEvents=" + joinEvents +
        ", relatedTEs=" + relatedTEs +
        ", avaiableActions=" + avaiableActions +
        ", numOfAdditionalRequests=" + numOfAdditionalRequests +
        ", availableActions=" + availableActions +
        ", hotelJust='" + hotelJust + '\'' +
        ", travelFareJust='" + travelFareJust + '\'' +
        ", addTptJust='" + addTptJust + '\'' +
        ", groupApproval=" + groupApproval +
        ", groupApproverVo=" + groupApproverVo +
        ", eventLogVos=" + eventLogVos +
        '}';
  }

  public List<EventLogVo> getEventLogVos() {
    return eventLogVos;
  }

  public void setEventLogVos(List<EventLogVo> eventLogVos) {
    this.eventLogVos = eventLogVos;
  }


}
