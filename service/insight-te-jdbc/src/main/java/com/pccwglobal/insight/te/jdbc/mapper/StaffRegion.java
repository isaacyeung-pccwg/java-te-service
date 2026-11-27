package com.pccwglobal.insight.te.jdbc.mapper;

import java.io.Serializable;
import javax.annotation.Generated;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class StaffRegion implements Serializable {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.ID")
    @Size(min = 0, max = 3 , message = "length must be between {min} and {max}")
    private String ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.RegionName")
    @NotNull
    @Size(min = 0, max = 100 , message = "length must be between {min} and {max}")
    private String regionName;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.RegionParent")
    @NotNull
    @Size(min = 0, max = 3 , message = "length must be between {min} and {max}")
    private String regionParent;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.Active")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer active;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.Type")
    @NotNull
    @Size(min = 0, max = 4 , message = "length must be between {min} and {max}")
    private String type;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.Sequence")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer sequence;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.RegionMain")
    @NotNull
    @Size(min = 0, max = 100 , message = "length must be between {min} and {max}")
    private String regionMain;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.RegionLegal")
    @NotNull
    @Size(min = 0, max = 3 , message = "length must be between {min} and {max}")
    private String regionLegal;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblStaffRegion")
    private static final long serialVersionUID = 1L;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.ID")
    public String getID() {
        return ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblStaffRegion")
    public StaffRegion withID(String ID) {
        this.setID(ID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.ID")
    public void setID(String ID) {
        this.ID = ID == null ? null : ID.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.RegionName")
    public String getRegionName() {
        return regionName;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblStaffRegion")
    public StaffRegion withRegionName(String regionName) {
        this.setRegionName(regionName);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.RegionName")
    public void setRegionName(String regionName) {
        this.regionName = regionName == null ? null : regionName.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.RegionParent")
    public String getRegionParent() {
        return regionParent;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblStaffRegion")
    public StaffRegion withRegionParent(String regionParent) {
        this.setRegionParent(regionParent);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.RegionParent")
    public void setRegionParent(String regionParent) {
        this.regionParent = regionParent == null ? null : regionParent.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.Active")
    public Integer getActive() {
        return active;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblStaffRegion")
    public StaffRegion withActive(Integer active) {
        this.setActive(active);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.Active")
    public void setActive(Integer active) {
        this.active = active;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.Type")
    public String getType() {
        return type;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblStaffRegion")
    public StaffRegion withType(String type) {
        this.setType(type);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.Type")
    public void setType(String type) {
        this.type = type == null ? null : type.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.Sequence")
    public Integer getSequence() {
        return sequence;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblStaffRegion")
    public StaffRegion withSequence(Integer sequence) {
        this.setSequence(sequence);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.Sequence")
    public void setSequence(Integer sequence) {
        this.sequence = sequence;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.RegionMain")
    public String getRegionMain() {
        return regionMain;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblStaffRegion")
    public StaffRegion withRegionMain(String regionMain) {
        this.setRegionMain(regionMain);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.RegionMain")
    public void setRegionMain(String regionMain) {
        this.regionMain = regionMain == null ? null : regionMain.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.RegionLegal")
    public String getRegionLegal() {
        return regionLegal;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblStaffRegion")
    public StaffRegion withRegionLegal(String regionLegal) {
        this.setRegionLegal(regionLegal);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.RegionLegal")
    public void setRegionLegal(String regionLegal) {
        this.regionLegal = regionLegal == null ? null : regionLegal.trim();
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblStaffRegion")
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
        StaffRegion other = (StaffRegion) that;
        return (this.getID() == null ? other.getID() == null : this.getID().equals(other.getID()))
            && (this.getRegionName() == null ? other.getRegionName() == null : this.getRegionName().equals(other.getRegionName()))
            && (this.getRegionParent() == null ? other.getRegionParent() == null : this.getRegionParent().equals(other.getRegionParent()))
            && (this.getActive() == null ? other.getActive() == null : this.getActive().equals(other.getActive()))
            && (this.getType() == null ? other.getType() == null : this.getType().equals(other.getType()))
            && (this.getSequence() == null ? other.getSequence() == null : this.getSequence().equals(other.getSequence()))
            && (this.getRegionMain() == null ? other.getRegionMain() == null : this.getRegionMain().equals(other.getRegionMain()))
            && (this.getRegionLegal() == null ? other.getRegionLegal() == null : this.getRegionLegal().equals(other.getRegionLegal()));
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblStaffRegion")
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getID() == null) ? 0 : getID().hashCode());
        result = prime * result + ((getRegionName() == null) ? 0 : getRegionName().hashCode());
        result = prime * result + ((getRegionParent() == null) ? 0 : getRegionParent().hashCode());
        result = prime * result + ((getActive() == null) ? 0 : getActive().hashCode());
        result = prime * result + ((getType() == null) ? 0 : getType().hashCode());
        result = prime * result + ((getSequence() == null) ? 0 : getSequence().hashCode());
        result = prime * result + ((getRegionMain() == null) ? 0 : getRegionMain().hashCode());
        result = prime * result + ((getRegionLegal() == null) ? 0 : getRegionLegal().hashCode());
        return result;
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblStaffRegion")
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", ID=").append(ID);
        sb.append(", regionName=").append(regionName);
        sb.append(", regionParent=").append(regionParent);
        sb.append(", active=").append(active);
        sb.append(", type=").append(type);
        sb.append(", sequence=").append(sequence);
        sb.append(", regionMain=").append(regionMain);
        sb.append(", regionLegal=").append(regionLegal);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}