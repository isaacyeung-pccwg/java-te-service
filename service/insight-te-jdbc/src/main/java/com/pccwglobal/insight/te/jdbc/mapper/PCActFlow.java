package com.pccwglobal.insight.te.jdbc.mapper;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.annotation.Generated;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class PCActFlow implements Serializable {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.ID")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.LevelInd")
    @NotNull
    @Size(min = 0, max = 10 , message = "length must be between {min} and {max}")
    private String levelInd;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.ReferenceID")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer referenceID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.Sequence")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer sequence;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.Role")
    @NotNull
    @Size(min = 0, max = 100 , message = "length must be between {min} and {max}")
    private String role;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.ActionUser")
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String actionUser;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.StatusName")
    @Size(min = 0, max = 100 , message = "length must be between {min} and {max}")
    private String statusName;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.Amount1")
    private BigDecimal amount1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.Amount2")
    private BigDecimal amount2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.Filter1")
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String filter1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    private static final long serialVersionUID = 1L;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.ID")
    public Integer getID() {
        return ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    public PCActFlow withID(Integer ID) {
        this.setID(ID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.ID")
    public void setID(Integer ID) {
        this.ID = ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.LevelInd")
    public String getLevelInd() {
        return levelInd;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    public PCActFlow withLevelInd(String levelInd) {
        this.setLevelInd(levelInd);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.LevelInd")
    public void setLevelInd(String levelInd) {
        this.levelInd = levelInd == null ? null : levelInd.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.ReferenceID")
    public Integer getReferenceID() {
        return referenceID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    public PCActFlow withReferenceID(Integer referenceID) {
        this.setReferenceID(referenceID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.ReferenceID")
    public void setReferenceID(Integer referenceID) {
        this.referenceID = referenceID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.Sequence")
    public Integer getSequence() {
        return sequence;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    public PCActFlow withSequence(Integer sequence) {
        this.setSequence(sequence);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.Sequence")
    public void setSequence(Integer sequence) {
        this.sequence = sequence;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.Role")
    public String getRole() {
        return role;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    public PCActFlow withRole(String role) {
        this.setRole(role);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.Role")
    public void setRole(String role) {
        this.role = role == null ? null : role.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.ActionUser")
    public String getActionUser() {
        return actionUser;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    public PCActFlow withActionUser(String actionUser) {
        this.setActionUser(actionUser);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.ActionUser")
    public void setActionUser(String actionUser) {
        this.actionUser = actionUser == null ? null : actionUser.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.StatusName")
    public String getStatusName() {
        return statusName;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    public PCActFlow withStatusName(String statusName) {
        this.setStatusName(statusName);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.StatusName")
    public void setStatusName(String statusName) {
        this.statusName = statusName == null ? null : statusName.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.Amount1")
    public BigDecimal getAmount1() {
        return amount1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    public PCActFlow withAmount1(BigDecimal amount1) {
        this.setAmount1(amount1);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.Amount1")
    public void setAmount1(BigDecimal amount1) {
        this.amount1 = amount1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.Amount2")
    public BigDecimal getAmount2() {
        return amount2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    public PCActFlow withAmount2(BigDecimal amount2) {
        this.setAmount2(amount2);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.Amount2")
    public void setAmount2(BigDecimal amount2) {
        this.amount2 = amount2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.Filter1")
    public String getFilter1() {
        return filter1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    public PCActFlow withFilter1(String filter1) {
        this.setFilter1(filter1);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.Filter1")
    public void setFilter1(String filter1) {
        this.filter1 = filter1 == null ? null : filter1.trim();
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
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
        PCActFlow other = (PCActFlow) that;
        return (this.getID() == null ? other.getID() == null : this.getID().equals(other.getID()))
            && (this.getLevelInd() == null ? other.getLevelInd() == null : this.getLevelInd().equals(other.getLevelInd()))
            && (this.getReferenceID() == null ? other.getReferenceID() == null : this.getReferenceID().equals(other.getReferenceID()))
            && (this.getSequence() == null ? other.getSequence() == null : this.getSequence().equals(other.getSequence()))
            && (this.getRole() == null ? other.getRole() == null : this.getRole().equals(other.getRole()))
            && (this.getActionUser() == null ? other.getActionUser() == null : this.getActionUser().equals(other.getActionUser()))
            && (this.getStatusName() == null ? other.getStatusName() == null : this.getStatusName().equals(other.getStatusName()))
            && (this.getAmount1() == null ? other.getAmount1() == null : this.getAmount1().equals(other.getAmount1()))
            && (this.getAmount2() == null ? other.getAmount2() == null : this.getAmount2().equals(other.getAmount2()))
            && (this.getFilter1() == null ? other.getFilter1() == null : this.getFilter1().equals(other.getFilter1()));
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getID() == null) ? 0 : getID().hashCode());
        result = prime * result + ((getLevelInd() == null) ? 0 : getLevelInd().hashCode());
        result = prime * result + ((getReferenceID() == null) ? 0 : getReferenceID().hashCode());
        result = prime * result + ((getSequence() == null) ? 0 : getSequence().hashCode());
        result = prime * result + ((getRole() == null) ? 0 : getRole().hashCode());
        result = prime * result + ((getActionUser() == null) ? 0 : getActionUser().hashCode());
        result = prime * result + ((getStatusName() == null) ? 0 : getStatusName().hashCode());
        result = prime * result + ((getAmount1() == null) ? 0 : getAmount1().hashCode());
        result = prime * result + ((getAmount2() == null) ? 0 : getAmount2().hashCode());
        result = prime * result + ((getFilter1() == null) ? 0 : getFilter1().hashCode());
        return result;
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", ID=").append(ID);
        sb.append(", levelInd=").append(levelInd);
        sb.append(", referenceID=").append(referenceID);
        sb.append(", sequence=").append(sequence);
        sb.append(", role=").append(role);
        sb.append(", actionUser=").append(actionUser);
        sb.append(", statusName=").append(statusName);
        sb.append(", amount1=").append(amount1);
        sb.append(", amount2=").append(amount2);
        sb.append(", filter1=").append(filter1);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}