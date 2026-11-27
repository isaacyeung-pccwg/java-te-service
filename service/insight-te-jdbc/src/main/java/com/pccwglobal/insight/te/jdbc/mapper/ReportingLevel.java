package com.pccwglobal.insight.te.jdbc.mapper;

import java.io.Serializable;
import java.util.Date;
import javax.annotation.Generated;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class ReportingLevel implements Serializable {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.759+08:00", comments="Source field: tblReportingLevel.LoginName")
    @NotNull
    @Size(min = 0, max = 12 , message = "length must be between {min} and {max}")
    private String loginName;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.Supervisor")
    @Size(min = 0, max = 12 , message = "length must be between {min} and {max}")
    private String supervisor;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.Department")
    @NotNull
    @Size(min = 0, max = 3 , message = "length must be between {min} and {max}")
    private String department;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.DeptDetails")
    @Size(min = 0, max = 4 , message = "length must be between {min} and {max}")
    private String deptDetails;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.StaffRegionID")
    @NotNull
    @Size(min = 0, max = 3 , message = "length must be between {min} and {max}")
    private String staffRegionID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.PrimarySolutionOwner")
    @NotNull
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String primarySolutionOwner;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.BidManager")
    @NotNull
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String bidManager;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.LastUpdatedBy")
    @NotNull
    @Size(min = 0, max = 12 , message = "length must be between {min} and {max}")
    private String lastUpdatedBy;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.LastModifiedOn")
    @NotNull
    private Date lastModifiedOn;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source Table: tblReportingLevel")
    private static final long serialVersionUID = 1L;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.LoginName")
    public String getLoginName() {
        return loginName;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source Table: tblReportingLevel")
    public ReportingLevel withLoginName(String loginName) {
        this.setLoginName(loginName);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.LoginName")
    public void setLoginName(String loginName) {
        this.loginName = loginName == null ? null : loginName.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.Supervisor")
    public String getSupervisor() {
        return supervisor;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source Table: tblReportingLevel")
    public ReportingLevel withSupervisor(String supervisor) {
        this.setSupervisor(supervisor);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.Supervisor")
    public void setSupervisor(String supervisor) {
        this.supervisor = supervisor == null ? null : supervisor.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.Department")
    public String getDepartment() {
        return department;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source Table: tblReportingLevel")
    public ReportingLevel withDepartment(String department) {
        this.setDepartment(department);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.Department")
    public void setDepartment(String department) {
        this.department = department == null ? null : department.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.DeptDetails")
    public String getDeptDetails() {
        return deptDetails;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source Table: tblReportingLevel")
    public ReportingLevel withDeptDetails(String deptDetails) {
        this.setDeptDetails(deptDetails);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.DeptDetails")
    public void setDeptDetails(String deptDetails) {
        this.deptDetails = deptDetails == null ? null : deptDetails.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.StaffRegionID")
    public String getStaffRegionID() {
        return staffRegionID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source Table: tblReportingLevel")
    public ReportingLevel withStaffRegionID(String staffRegionID) {
        this.setStaffRegionID(staffRegionID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.StaffRegionID")
    public void setStaffRegionID(String staffRegionID) {
        this.staffRegionID = staffRegionID == null ? null : staffRegionID.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.PrimarySolutionOwner")
    public String getPrimarySolutionOwner() {
        return primarySolutionOwner;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source Table: tblReportingLevel")
    public ReportingLevel withPrimarySolutionOwner(String primarySolutionOwner) {
        this.setPrimarySolutionOwner(primarySolutionOwner);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.PrimarySolutionOwner")
    public void setPrimarySolutionOwner(String primarySolutionOwner) {
        this.primarySolutionOwner = primarySolutionOwner == null ? null : primarySolutionOwner.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.BidManager")
    public String getBidManager() {
        return bidManager;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source Table: tblReportingLevel")
    public ReportingLevel withBidManager(String bidManager) {
        this.setBidManager(bidManager);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.BidManager")
    public void setBidManager(String bidManager) {
        this.bidManager = bidManager == null ? null : bidManager.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.LastUpdatedBy")
    public String getLastUpdatedBy() {
        return lastUpdatedBy;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source Table: tblReportingLevel")
    public ReportingLevel withLastUpdatedBy(String lastUpdatedBy) {
        this.setLastUpdatedBy(lastUpdatedBy);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.LastUpdatedBy")
    public void setLastUpdatedBy(String lastUpdatedBy) {
        this.lastUpdatedBy = lastUpdatedBy == null ? null : lastUpdatedBy.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.LastModifiedOn")
    public Date getLastModifiedOn() {
        return lastModifiedOn;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source Table: tblReportingLevel")
    public ReportingLevel withLastModifiedOn(Date lastModifiedOn) {
        this.setLastModifiedOn(lastModifiedOn);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.LastModifiedOn")
    public void setLastModifiedOn(Date lastModifiedOn) {
        this.lastModifiedOn = lastModifiedOn;
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source Table: tblReportingLevel")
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
        ReportingLevel other = (ReportingLevel) that;
        return (this.getLoginName() == null ? other.getLoginName() == null : this.getLoginName().equals(other.getLoginName()))
            && (this.getSupervisor() == null ? other.getSupervisor() == null : this.getSupervisor().equals(other.getSupervisor()))
            && (this.getDepartment() == null ? other.getDepartment() == null : this.getDepartment().equals(other.getDepartment()))
            && (this.getDeptDetails() == null ? other.getDeptDetails() == null : this.getDeptDetails().equals(other.getDeptDetails()))
            && (this.getStaffRegionID() == null ? other.getStaffRegionID() == null : this.getStaffRegionID().equals(other.getStaffRegionID()))
            && (this.getPrimarySolutionOwner() == null ? other.getPrimarySolutionOwner() == null : this.getPrimarySolutionOwner().equals(other.getPrimarySolutionOwner()))
            && (this.getBidManager() == null ? other.getBidManager() == null : this.getBidManager().equals(other.getBidManager()))
            && (this.getLastUpdatedBy() == null ? other.getLastUpdatedBy() == null : this.getLastUpdatedBy().equals(other.getLastUpdatedBy()))
            && (this.getLastModifiedOn() == null ? other.getLastModifiedOn() == null : this.getLastModifiedOn().equals(other.getLastModifiedOn()));
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source Table: tblReportingLevel")
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getLoginName() == null) ? 0 : getLoginName().hashCode());
        result = prime * result + ((getSupervisor() == null) ? 0 : getSupervisor().hashCode());
        result = prime * result + ((getDepartment() == null) ? 0 : getDepartment().hashCode());
        result = prime * result + ((getDeptDetails() == null) ? 0 : getDeptDetails().hashCode());
        result = prime * result + ((getStaffRegionID() == null) ? 0 : getStaffRegionID().hashCode());
        result = prime * result + ((getPrimarySolutionOwner() == null) ? 0 : getPrimarySolutionOwner().hashCode());
        result = prime * result + ((getBidManager() == null) ? 0 : getBidManager().hashCode());
        result = prime * result + ((getLastUpdatedBy() == null) ? 0 : getLastUpdatedBy().hashCode());
        result = prime * result + ((getLastModifiedOn() == null) ? 0 : getLastModifiedOn().hashCode());
        return result;
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source Table: tblReportingLevel")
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