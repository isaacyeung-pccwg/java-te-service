package com.pccwglobal.insight.te.common.vo;

import java.io.Serializable;
import java.util.Date;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class ReportingLevelVo implements Serializable {

  private static final long serialVersionUID = 1L;

  @NotNull
  @Size(min = 0, max = 12, message = "length must be between {min} and {max}")
  private String loginName;

  @Size(min = 0, max = 12, message = "length must be between {min} and {max}")
  private String supervisor;

  @NotNull
  @Size(min = 0, max = 3, message = "length must be between {min} and {max}")
  private String department;

  @Size(min = 0, max = 4, message = "length must be between {min} and {max}")
  private String deptDetails;

  @NotNull
  @Size(min = 0, max = 3, message = "length must be between {min} and {max}")
  private String staffRegionID;

  @NotNull
  @Size(min = 0, max = 20, message = "length must be between {min} and {max}")
  private String primarySolutionOwner;

  @NotNull
  @Size(min = 0, max = 20, message = "length must be between {min} and {max}")
  private String bidManager;

  @NotNull
  @Size(min = 0, max = 12, message = "length must be between {min} and {max}")
  private String lastUpdatedBy;

  private Date lastModifiedOn;

  public ReportingLevelVo withLoginName(String loginName) {
    this.setLoginName(loginName);
    return this;
  }

  public String getLoginName() {
    return loginName;
  }

  public ReportingLevelVo withSupervisor(String supervisor) {
    this.setSupervisor(supervisor);
    return this;
  }

  public void setLoginName(String loginName) {
    this.loginName = loginName == null ? null : loginName.trim();
  }

  public ReportingLevelVo withDepartment(String department) {
    this.setDepartment(department);
    return this;
  }

  public ReportingLevelVo withDeptDetails(String deptDetails) {
    this.setDeptDetails(deptDetails);
    return this;
  }

  public String getSupervisor() {
    return supervisor;
  }

  public ReportingLevelVo withStaffRegionID(String staffRegionID) {
    this.setStaffRegionID(staffRegionID);
    return this;
  }

  public void setSupervisor(String supervisor) {
    this.supervisor = supervisor == null ? null : supervisor.trim();
  }

  public ReportingLevelVo withPrimarySolutionOwner(String primarySolutionOwner) {
    this.setPrimarySolutionOwner(primarySolutionOwner);
    return this;
  }

  public ReportingLevelVo withBidManager(String bidManager) {
    this.setBidManager(bidManager);
    return this;
  }

  public String getDepartment() {
    return department;
  }

  public ReportingLevelVo withLastUpdatedBy(String lastUpdatedBy) {
    this.setLastUpdatedBy(lastUpdatedBy);
    return this;
  }

  public void setDepartment(String department) {
    this.department = department == null ? null : department.trim();
  }

  public ReportingLevelVo withLastModifiedOn(Date lastModifiedOn) {
    this.setLastModifiedOn(lastModifiedOn);
    return this;
  }

  public String getDeptDetails() {
    return deptDetails;
  }

  public void setDeptDetails(String deptDetails) {
    this.deptDetails = deptDetails == null ? null : deptDetails.trim();
  }

  public String getStaffRegionID() {
    return staffRegionID;
  }

  public void setStaffRegionID(String staffRegionID) {
    this.staffRegionID = staffRegionID == null ? null : staffRegionID.trim();
  }

  public String getPrimarySolutionOwner() {
    return primarySolutionOwner;
  }

  public void setPrimarySolutionOwner(String primarySolutionOwner) {
    this.primarySolutionOwner = primarySolutionOwner == null ? null : primarySolutionOwner.trim();
  }

  public String getBidManager() {
    return bidManager;
  }

  public void setBidManager(String bidManager) {
    this.bidManager = bidManager == null ? null : bidManager.trim();
  }

  public String getLastUpdatedBy() {
    return lastUpdatedBy;
  }

  public void setLastUpdatedBy(String lastUpdatedBy) {
    this.lastUpdatedBy = lastUpdatedBy == null ? null : lastUpdatedBy.trim();
  }

  public Date getLastModifiedOn() {
    return lastModifiedOn;
  }

  public void setLastModifiedOn(Date lastModifiedOn) {
    this.lastModifiedOn = lastModifiedOn;
  }

  @Override
  public boolean equals(Object that) {
    if (this == that) {
      return true;
    }
    if (that == null) {
      return false;
    }
    if (getClass() != that.getClass()) {
      return false;
    }
    ReportingLevelVo other = (ReportingLevelVo) that;
    return (this.getLoginName() == null
            ? other.getLoginName() == null
            : this.getLoginName().equals(other.getLoginName()))
        && (this.getSupervisor() == null
            ? other.getSupervisor() == null
            : this.getSupervisor().equals(other.getSupervisor()))
        && (this.getDepartment() == null
            ? other.getDepartment() == null
            : this.getDepartment().equals(other.getDepartment()))
        && (this.getDeptDetails() == null
            ? other.getDeptDetails() == null
            : this.getDeptDetails().equals(other.getDeptDetails()))
        && (this.getStaffRegionID() == null
            ? other.getStaffRegionID() == null
            : this.getStaffRegionID().equals(other.getStaffRegionID()))
        && (this.getPrimarySolutionOwner() == null
            ? other.getPrimarySolutionOwner() == null
            : this.getPrimarySolutionOwner().equals(other.getPrimarySolutionOwner()))
        && (this.getBidManager() == null
            ? other.getBidManager() == null
            : this.getBidManager().equals(other.getBidManager()))
        && (this.getLastUpdatedBy() == null
            ? other.getLastUpdatedBy() == null
            : this.getLastUpdatedBy().equals(other.getLastUpdatedBy()))
        && (this.getLastModifiedOn() == null
            ? other.getLastModifiedOn() == null
            : this.getLastModifiedOn().equals(other.getLastModifiedOn()));
  }

  @Override
  public int hashCode() {
    final int prime = 31;
    int result = 1;
    result = prime * result + ((getLoginName() == null) ? 0 : getLoginName().hashCode());
    result = prime * result + ((getSupervisor() == null) ? 0 : getSupervisor().hashCode());
    result = prime * result + ((getDepartment() == null) ? 0 : getDepartment().hashCode());
    result = prime * result + ((getDeptDetails() == null) ? 0 : getDeptDetails().hashCode());
    result = prime * result + ((getStaffRegionID() == null) ? 0 : getStaffRegionID().hashCode());
    result =
        prime * result
            + ((getPrimarySolutionOwner() == null) ? 0 : getPrimarySolutionOwner().hashCode());
    result = prime * result + ((getBidManager() == null) ? 0 : getBidManager().hashCode());
    result = prime * result + ((getLastUpdatedBy() == null) ? 0 : getLastUpdatedBy().hashCode());
    result = prime * result + ((getLastModifiedOn() == null) ? 0 : getLastModifiedOn().hashCode());
    return result;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append(getClass().getSimpleName());
    sb.append(" [");
    sb.append("Hash = ").append(hashCode());
    sb.append(", loginName=").append(loginName);
    sb.append(", supervisor=").append(supervisor);
    sb.append(", department=").append(department);
    sb.append(", deptDetails=").append(deptDetails);
    sb.append(", staffRegionID=").append(staffRegionID);
    sb.append(", primarySolutionOwner=").append(primarySolutionOwner);
    sb.append(", bidManager=").append(bidManager);
    sb.append(", lastUpdatedBy=").append(lastUpdatedBy);
    sb.append(", lastModifiedOn=").append(lastModifiedOn);
    sb.append(", serialVersionUID=").append(serialVersionUID);
    sb.append("]");
    return sb.toString();
  }
}
