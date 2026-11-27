package com.pccwglobal.insight.te.common.vo;

public class ApproverVo extends StaffInfoVo {

  private static final long serialVersionUID = 1L;
  private GenericCodeVo approvalStatus;
  private String actionDateTime;

  public GenericCodeVo getApprovalStatus() {
    return approvalStatus;
  }

  public void setApprovalStatus(GenericCodeVo approvalStatus) {
    this.approvalStatus = approvalStatus;
  }

  public String getActionDateTime() {
    return actionDateTime;
  }

  public void setActionDateTime(String actionDateTime) {
    this.actionDateTime = actionDateTime;
  }
}
