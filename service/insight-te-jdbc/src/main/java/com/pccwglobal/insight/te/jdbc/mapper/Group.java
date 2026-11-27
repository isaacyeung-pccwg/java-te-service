package com.pccwglobal.insight.te.jdbc.mapper;

import java.io.Serializable;
import javax.annotation.Generated;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class Group implements Serializable {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.747+08:00", comments="Source field: tblGroups.ID")
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.747+08:00", comments="Source field: tblGroups.GroupsDescription")
    @NotNull
    @Size(min = 0, max = 100 , message = "length must be between {min} and {max}")
    private String groupsDescription;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.747+08:00", comments="Source field: tblGroups.Label")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer label;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.747+08:00", comments="Source field: tblGroups.budget_significance")
    @NotNull
    private Boolean budget_significance;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.747+08:00", comments="Source field: tblGroups.region_significance")
    @NotNull
    private Boolean region_significance;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.747+08:00", comments="Source field: tblGroups.read_write")
    @NotNull
    private Byte read_write;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.747+08:00", comments="Source field: tblGroups.GroupsDescriptionDetail")
    @Size(min = 0, max = 200 , message = "length must be between {min} and {max}")
    private String groupsDescriptionDetail;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.748+08:00", comments="Source Table: tblGroups")
    private static final long serialVersionUID = 1L;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.747+08:00", comments="Source field: tblGroups.ID")
    public String getID() {
        return ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.747+08:00", comments="Source Table: tblGroups")
    public Group withID(String ID) {
        this.setID(ID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.747+08:00", comments="Source field: tblGroups.ID")
    public void setID(String ID) {
        this.ID = ID == null ? null : ID.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.747+08:00", comments="Source field: tblGroups.GroupsDescription")
    public String getGroupsDescription() {
        return groupsDescription;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.747+08:00", comments="Source Table: tblGroups")
    public Group withGroupsDescription(String groupsDescription) {
        this.setGroupsDescription(groupsDescription);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.747+08:00", comments="Source field: tblGroups.GroupsDescription")
    public void setGroupsDescription(String groupsDescription) {
        this.groupsDescription = groupsDescription == null ? null : groupsDescription.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.747+08:00", comments="Source field: tblGroups.Label")
    public Integer getLabel() {
        return label;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.747+08:00", comments="Source Table: tblGroups")
    public Group withLabel(Integer label) {
        this.setLabel(label);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.747+08:00", comments="Source field: tblGroups.Label")
    public void setLabel(Integer label) {
        this.label = label;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.747+08:00", comments="Source field: tblGroups.budget_significance")
    public Boolean getBudget_significance() {
        return budget_significance;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.747+08:00", comments="Source Table: tblGroups")
    public Group withBudget_significance(Boolean budget_significance) {
        this.setBudget_significance(budget_significance);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.747+08:00", comments="Source field: tblGroups.budget_significance")
    public void setBudget_significance(Boolean budget_significance) {
        this.budget_significance = budget_significance;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.747+08:00", comments="Source field: tblGroups.region_significance")
    public Boolean getRegion_significance() {
        return region_significance;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.747+08:00", comments="Source Table: tblGroups")
    public Group withRegion_significance(Boolean region_significance) {
        this.setRegion_significance(region_significance);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.747+08:00", comments="Source field: tblGroups.region_significance")
    public void setRegion_significance(Boolean region_significance) {
        this.region_significance = region_significance;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.747+08:00", comments="Source field: tblGroups.read_write")
    public Byte getRead_write() {
        return read_write;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.747+08:00", comments="Source Table: tblGroups")
    public Group withRead_write(Byte read_write) {
        this.setRead_write(read_write);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.747+08:00", comments="Source field: tblGroups.read_write")
    public void setRead_write(Byte read_write) {
        this.read_write = read_write;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.747+08:00", comments="Source field: tblGroups.GroupsDescriptionDetail")
    public String getGroupsDescriptionDetail() {
        return groupsDescriptionDetail;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.748+08:00", comments="Source Table: tblGroups")
    public Group withGroupsDescriptionDetail(String groupsDescriptionDetail) {
        this.setGroupsDescriptionDetail(groupsDescriptionDetail);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.747+08:00", comments="Source field: tblGroups.GroupsDescriptionDetail")
    public void setGroupsDescriptionDetail(String groupsDescriptionDetail) {
        this.groupsDescriptionDetail = groupsDescriptionDetail == null ? null : groupsDescriptionDetail.trim();
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.748+08:00", comments="Source Table: tblGroups")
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
        Group other = (Group) that;
        return (this.getID() == null ? other.getID() == null : this.getID().equals(other.getID()))
            && (this.getGroupsDescription() == null ? other.getGroupsDescription() == null : this.getGroupsDescription().equals(other.getGroupsDescription()))
            && (this.getLabel() == null ? other.getLabel() == null : this.getLabel().equals(other.getLabel()))
            && (this.getBudget_significance() == null ? other.getBudget_significance() == null : this.getBudget_significance().equals(other.getBudget_significance()))
            && (this.getRegion_significance() == null ? other.getRegion_significance() == null : this.getRegion_significance().equals(other.getRegion_significance()))
            && (this.getRead_write() == null ? other.getRead_write() == null : this.getRead_write().equals(other.getRead_write()))
            && (this.getGroupsDescriptionDetail() == null ? other.getGroupsDescriptionDetail() == null : this.getGroupsDescriptionDetail().equals(other.getGroupsDescriptionDetail()));
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.748+08:00", comments="Source Table: tblGroups")
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getID() == null) ? 0 : getID().hashCode());
        result = prime * result + ((getGroupsDescription() == null) ? 0 : getGroupsDescription().hashCode());
        result = prime * result + ((getLabel() == null) ? 0 : getLabel().hashCode());
        result = prime * result + ((getBudget_significance() == null) ? 0 : getBudget_significance().hashCode());
        result = prime * result + ((getRegion_significance() == null) ? 0 : getRegion_significance().hashCode());
        result = prime * result + ((getRead_write() == null) ? 0 : getRead_write().hashCode());
        result = prime * result + ((getGroupsDescriptionDetail() == null) ? 0 : getGroupsDescriptionDetail().hashCode());
        return result;
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.748+08:00", comments="Source Table: tblGroups")
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", ID=").append(ID);
        sb.append(", groupsDescription=").append(groupsDescription);
        sb.append(", label=").append(label);
        sb.append(", budget_significance=").append(budget_significance);
        sb.append(", region_significance=").append(region_significance);
        sb.append(", read_write=").append(read_write);
        sb.append(", groupsDescriptionDetail=").append(groupsDescriptionDetail);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}