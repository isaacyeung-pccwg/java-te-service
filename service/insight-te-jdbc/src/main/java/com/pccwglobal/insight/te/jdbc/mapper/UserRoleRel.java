package com.pccwglobal.insight.te.jdbc.mapper;

import java.io.Serializable;
import java.util.Date;
import javax.annotation.Generated;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class UserRoleRel implements Serializable {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source field: USER_ROLE_REL.USER_ID")
    @NotNull
    private Long USER_ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source field: USER_ROLE_REL.ROLE_ID")
    @NotNull
    private Long ROLE_ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source field: USER_ROLE_REL.CREATED_DT")
    @NotNull
    private Date CREATED_DT;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source field: USER_ROLE_REL.CREATED_BY")
    @NotNull
    @Size(min = 0, max = 12 , message = "length must be between {min} and {max}")
    private String CREATED_BY;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source field: USER_ROLE_REL.UPDATED_DT")
    private Date UPDATED_DT;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source field: USER_ROLE_REL.UPDATED_BY")
    @Size(min = 0, max = 12 , message = "length must be between {min} and {max}")
    private String UPDATED_BY;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source field: USER_ROLE_REL.STATE")
    @Size(min = 0, max = 100 , message = "length must be between {min} and {max}")
    private String STATE;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: USER_ROLE_REL")
    private static final long serialVersionUID = 1L;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source field: USER_ROLE_REL.USER_ID")
    public Long getUSER_ID() {
        return USER_ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: USER_ROLE_REL")
    public UserRoleRel withUSER_ID(Long USER_ID) {
        this.setUSER_ID(USER_ID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source field: USER_ROLE_REL.USER_ID")
    public void setUSER_ID(Long USER_ID) {
        this.USER_ID = USER_ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source field: USER_ROLE_REL.ROLE_ID")
    public Long getROLE_ID() {
        return ROLE_ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: USER_ROLE_REL")
    public UserRoleRel withROLE_ID(Long ROLE_ID) {
        this.setROLE_ID(ROLE_ID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source field: USER_ROLE_REL.ROLE_ID")
    public void setROLE_ID(Long ROLE_ID) {
        this.ROLE_ID = ROLE_ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source field: USER_ROLE_REL.CREATED_DT")
    public Date getCREATED_DT() {
        return CREATED_DT;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: USER_ROLE_REL")
    public UserRoleRel withCREATED_DT(Date CREATED_DT) {
        this.setCREATED_DT(CREATED_DT);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source field: USER_ROLE_REL.CREATED_DT")
    public void setCREATED_DT(Date CREATED_DT) {
        this.CREATED_DT = CREATED_DT;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source field: USER_ROLE_REL.CREATED_BY")
    public String getCREATED_BY() {
        return CREATED_BY;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: USER_ROLE_REL")
    public UserRoleRel withCREATED_BY(String CREATED_BY) {
        this.setCREATED_BY(CREATED_BY);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source field: USER_ROLE_REL.CREATED_BY")
    public void setCREATED_BY(String CREATED_BY) {
        this.CREATED_BY = CREATED_BY == null ? null : CREATED_BY.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source field: USER_ROLE_REL.UPDATED_DT")
    public Date getUPDATED_DT() {
        return UPDATED_DT;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: USER_ROLE_REL")
    public UserRoleRel withUPDATED_DT(Date UPDATED_DT) {
        this.setUPDATED_DT(UPDATED_DT);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source field: USER_ROLE_REL.UPDATED_DT")
    public void setUPDATED_DT(Date UPDATED_DT) {
        this.UPDATED_DT = UPDATED_DT;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source field: USER_ROLE_REL.UPDATED_BY")
    public String getUPDATED_BY() {
        return UPDATED_BY;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: USER_ROLE_REL")
    public UserRoleRel withUPDATED_BY(String UPDATED_BY) {
        this.setUPDATED_BY(UPDATED_BY);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source field: USER_ROLE_REL.UPDATED_BY")
    public void setUPDATED_BY(String UPDATED_BY) {
        this.UPDATED_BY = UPDATED_BY == null ? null : UPDATED_BY.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source field: USER_ROLE_REL.STATE")
    public String getSTATE() {
        return STATE;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: USER_ROLE_REL")
    public UserRoleRel withSTATE(String STATE) {
        this.setSTATE(STATE);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source field: USER_ROLE_REL.STATE")
    public void setSTATE(String STATE) {
        this.STATE = STATE == null ? null : STATE.trim();
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: USER_ROLE_REL")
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
        UserRoleRel other = (UserRoleRel) that;
        return (this.getUSER_ID() == null ? other.getUSER_ID() == null : this.getUSER_ID().equals(other.getUSER_ID()))
            && (this.getROLE_ID() == null ? other.getROLE_ID() == null : this.getROLE_ID().equals(other.getROLE_ID()))
            && (this.getCREATED_DT() == null ? other.getCREATED_DT() == null : this.getCREATED_DT().equals(other.getCREATED_DT()))
            && (this.getCREATED_BY() == null ? other.getCREATED_BY() == null : this.getCREATED_BY().equals(other.getCREATED_BY()))
            && (this.getUPDATED_DT() == null ? other.getUPDATED_DT() == null : this.getUPDATED_DT().equals(other.getUPDATED_DT()))
            && (this.getUPDATED_BY() == null ? other.getUPDATED_BY() == null : this.getUPDATED_BY().equals(other.getUPDATED_BY()))
            && (this.getSTATE() == null ? other.getSTATE() == null : this.getSTATE().equals(other.getSTATE()));
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: USER_ROLE_REL")
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getUSER_ID() == null) ? 0 : getUSER_ID().hashCode());
        result = prime * result + ((getROLE_ID() == null) ? 0 : getROLE_ID().hashCode());
        result = prime * result + ((getCREATED_DT() == null) ? 0 : getCREATED_DT().hashCode());
        result = prime * result + ((getCREATED_BY() == null) ? 0 : getCREATED_BY().hashCode());
        result = prime * result + ((getUPDATED_DT() == null) ? 0 : getUPDATED_DT().hashCode());
        result = prime * result + ((getUPDATED_BY() == null) ? 0 : getUPDATED_BY().hashCode());
        result = prime * result + ((getSTATE() == null) ? 0 : getSTATE().hashCode());
        return result;
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: USER_ROLE_REL")
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", USER_ID=").append(USER_ID);
        sb.append(", ROLE_ID=").append(ROLE_ID);
        sb.append(", CREATED_DT=").append(CREATED_DT);
        sb.append(", CREATED_BY=").append(CREATED_BY);
        sb.append(", UPDATED_DT=").append(UPDATED_DT);
        sb.append(", UPDATED_BY=").append(UPDATED_BY);
        sb.append(", STATE=").append(STATE);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}