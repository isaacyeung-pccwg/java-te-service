package com.pccwglobal.insight.te.jdbc.mapper;

import java.io.Serializable;
import javax.annotation.Generated;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class OverseaTravelCompanyApprover implements Serializable {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.749+08:00", comments="Source field: tblOT_CompAppr.OTApprover")
    @NotNull
    @Size(min = 0, max = 50 , message = "length must be between {min} and {max}")
    private String OTApprover;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.749+08:00", comments="Source field: tblOT_CompAppr.GroupID")
    @NotNull
    @Size(min = 0, max = 10 , message = "length must be between {min} and {max}")
    private String groupID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.749+08:00", comments="Source Table: tblOT_CompAppr")
    private static final long serialVersionUID = 1L;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.749+08:00", comments="Source field: tblOT_CompAppr.OTApprover")
    public String getOTApprover() {
        return OTApprover;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.749+08:00", comments="Source Table: tblOT_CompAppr")
    public OverseaTravelCompanyApprover withOTApprover(String OTApprover) {
        this.setOTApprover(OTApprover);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.749+08:00", comments="Source field: tblOT_CompAppr.OTApprover")
    public void setOTApprover(String OTApprover) {
        this.OTApprover = OTApprover == null ? null : OTApprover.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.749+08:00", comments="Source field: tblOT_CompAppr.GroupID")
    public String getGroupID() {
        return groupID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.749+08:00", comments="Source Table: tblOT_CompAppr")
    public OverseaTravelCompanyApprover withGroupID(String groupID) {
        this.setGroupID(groupID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.749+08:00", comments="Source field: tblOT_CompAppr.GroupID")
    public void setGroupID(String groupID) {
        this.groupID = groupID == null ? null : groupID.trim();
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.749+08:00", comments="Source Table: tblOT_CompAppr")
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
        OverseaTravelCompanyApprover other = (OverseaTravelCompanyApprover) that;
        return (this.getOTApprover() == null ? other.getOTApprover() == null : this.getOTApprover().equals(other.getOTApprover()))
            && (this.getGroupID() == null ? other.getGroupID() == null : this.getGroupID().equals(other.getGroupID()));
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.749+08:00", comments="Source Table: tblOT_CompAppr")
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getOTApprover() == null) ? 0 : getOTApprover().hashCode());
        result = prime * result + ((getGroupID() == null) ? 0 : getGroupID().hashCode());
        return result;
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.749+08:00", comments="Source Table: tblOT_CompAppr")
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", OTApprover=").append(OTApprover);
        sb.append(", groupID=").append(groupID);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}