package com.pccwglobal.insight.te.jdbc.mapper;

import java.io.Serializable;
import java.util.Date;
import javax.annotation.Generated;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class User implements Serializable {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.USER_ID")
    private Long USER_ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.LOGIN_NAME")
    @Size(min = 0, max = 100 , message = "length must be between {min} and {max}")
    private String LOGIN_NAME;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.PWD_RESET")
    @NotNull
    private Boolean PWD_RESET;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.EMAIL")
    @Size(min = 0, max = 100 , message = "length must be between {min} and {max}")
    private String EMAIL;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.NAME")
    @Size(min = 0, max = 100 , message = "length must be between {min} and {max}")
    private String NAME;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.STATE")
    @Size(min = 0, max = 100 , message = "length must be between {min} and {max}")
    private String STATE;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.ALLOW_CONCURRENT_LOGIN")
    @NotNull
    private Short ALLOW_CONCURRENT_LOGIN;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.PREFERRED_LOCALE")
    @NotNull
    private Long PREFERRED_LOCALE;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.LOGIN_ATTEMPT")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer LOGIN_ATTEMPT;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.HOMEPAGE")
    @Size(min = 0, max = 100 , message = "length must be between {min} and {max}")
    private String HOMEPAGE;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.LAST_SYSTEM_READ_TIME")
    private Date LAST_SYSTEM_READ_TIME;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.LAST_USER_READ_TIME")
    private Date LAST_USER_READ_TIME;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.CREATED_DT")
    @NotNull
    private Date CREATED_DT;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.CREATED_BY")
    @NotNull
    @Size(min = 0, max = 12 , message = "length must be between {min} and {max}")
    private String CREATED_BY;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.UPDATED_DT")
    private Date UPDATED_DT;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.UPDATED_BY")
    @Size(min = 0, max = 12 , message = "length must be between {min} and {max}")
    private String UPDATED_BY;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: USER")
    private static final long serialVersionUID = 1L;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.USER_ID")
    public Long getUSER_ID() {
        return USER_ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: USER")
    public User withUSER_ID(Long USER_ID) {
        this.setUSER_ID(USER_ID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.USER_ID")
    public void setUSER_ID(Long USER_ID) {
        this.USER_ID = USER_ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.LOGIN_NAME")
    public String getLOGIN_NAME() {
        return LOGIN_NAME;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: USER")
    public User withLOGIN_NAME(String LOGIN_NAME) {
        this.setLOGIN_NAME(LOGIN_NAME);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.LOGIN_NAME")
    public void setLOGIN_NAME(String LOGIN_NAME) {
        this.LOGIN_NAME = LOGIN_NAME == null ? null : LOGIN_NAME.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.PWD_RESET")
    public Boolean getPWD_RESET() {
        return PWD_RESET;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: USER")
    public User withPWD_RESET(Boolean PWD_RESET) {
        this.setPWD_RESET(PWD_RESET);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.PWD_RESET")
    public void setPWD_RESET(Boolean PWD_RESET) {
        this.PWD_RESET = PWD_RESET;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.EMAIL")
    public String getEMAIL() {
        return EMAIL;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: USER")
    public User withEMAIL(String EMAIL) {
        this.setEMAIL(EMAIL);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.EMAIL")
    public void setEMAIL(String EMAIL) {
        this.EMAIL = EMAIL == null ? null : EMAIL.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.NAME")
    public String getNAME() {
        return NAME;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: USER")
    public User withNAME(String NAME) {
        this.setNAME(NAME);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.NAME")
    public void setNAME(String NAME) {
        this.NAME = NAME == null ? null : NAME.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.STATE")
    public String getSTATE() {
        return STATE;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: USER")
    public User withSTATE(String STATE) {
        this.setSTATE(STATE);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.STATE")
    public void setSTATE(String STATE) {
        this.STATE = STATE == null ? null : STATE.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.ALLOW_CONCURRENT_LOGIN")
    public Short getALLOW_CONCURRENT_LOGIN() {
        return ALLOW_CONCURRENT_LOGIN;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: USER")
    public User withALLOW_CONCURRENT_LOGIN(Short ALLOW_CONCURRENT_LOGIN) {
        this.setALLOW_CONCURRENT_LOGIN(ALLOW_CONCURRENT_LOGIN);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.ALLOW_CONCURRENT_LOGIN")
    public void setALLOW_CONCURRENT_LOGIN(Short ALLOW_CONCURRENT_LOGIN) {
        this.ALLOW_CONCURRENT_LOGIN = ALLOW_CONCURRENT_LOGIN;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.PREFERRED_LOCALE")
    public Long getPREFERRED_LOCALE() {
        return PREFERRED_LOCALE;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: USER")
    public User withPREFERRED_LOCALE(Long PREFERRED_LOCALE) {
        this.setPREFERRED_LOCALE(PREFERRED_LOCALE);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.PREFERRED_LOCALE")
    public void setPREFERRED_LOCALE(Long PREFERRED_LOCALE) {
        this.PREFERRED_LOCALE = PREFERRED_LOCALE;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.LOGIN_ATTEMPT")
    public Integer getLOGIN_ATTEMPT() {
        return LOGIN_ATTEMPT;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: USER")
    public User withLOGIN_ATTEMPT(Integer LOGIN_ATTEMPT) {
        this.setLOGIN_ATTEMPT(LOGIN_ATTEMPT);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.LOGIN_ATTEMPT")
    public void setLOGIN_ATTEMPT(Integer LOGIN_ATTEMPT) {
        this.LOGIN_ATTEMPT = LOGIN_ATTEMPT;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.HOMEPAGE")
    public String getHOMEPAGE() {
        return HOMEPAGE;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: USER")
    public User withHOMEPAGE(String HOMEPAGE) {
        this.setHOMEPAGE(HOMEPAGE);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.HOMEPAGE")
    public void setHOMEPAGE(String HOMEPAGE) {
        this.HOMEPAGE = HOMEPAGE == null ? null : HOMEPAGE.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.LAST_SYSTEM_READ_TIME")
    public Date getLAST_SYSTEM_READ_TIME() {
        return LAST_SYSTEM_READ_TIME;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: USER")
    public User withLAST_SYSTEM_READ_TIME(Date LAST_SYSTEM_READ_TIME) {
        this.setLAST_SYSTEM_READ_TIME(LAST_SYSTEM_READ_TIME);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.LAST_SYSTEM_READ_TIME")
    public void setLAST_SYSTEM_READ_TIME(Date LAST_SYSTEM_READ_TIME) {
        this.LAST_SYSTEM_READ_TIME = LAST_SYSTEM_READ_TIME;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.LAST_USER_READ_TIME")
    public Date getLAST_USER_READ_TIME() {
        return LAST_USER_READ_TIME;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: USER")
    public User withLAST_USER_READ_TIME(Date LAST_USER_READ_TIME) {
        this.setLAST_USER_READ_TIME(LAST_USER_READ_TIME);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.LAST_USER_READ_TIME")
    public void setLAST_USER_READ_TIME(Date LAST_USER_READ_TIME) {
        this.LAST_USER_READ_TIME = LAST_USER_READ_TIME;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.CREATED_DT")
    public Date getCREATED_DT() {
        return CREATED_DT;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: USER")
    public User withCREATED_DT(Date CREATED_DT) {
        this.setCREATED_DT(CREATED_DT);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.CREATED_DT")
    public void setCREATED_DT(Date CREATED_DT) {
        this.CREATED_DT = CREATED_DT;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.CREATED_BY")
    public String getCREATED_BY() {
        return CREATED_BY;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: USER")
    public User withCREATED_BY(String CREATED_BY) {
        this.setCREATED_BY(CREATED_BY);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.CREATED_BY")
    public void setCREATED_BY(String CREATED_BY) {
        this.CREATED_BY = CREATED_BY == null ? null : CREATED_BY.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.UPDATED_DT")
    public Date getUPDATED_DT() {
        return UPDATED_DT;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: USER")
    public User withUPDATED_DT(Date UPDATED_DT) {
        this.setUPDATED_DT(UPDATED_DT);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.UPDATED_DT")
    public void setUPDATED_DT(Date UPDATED_DT) {
        this.UPDATED_DT = UPDATED_DT;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.UPDATED_BY")
    public String getUPDATED_BY() {
        return UPDATED_BY;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: USER")
    public User withUPDATED_BY(String UPDATED_BY) {
        this.setUPDATED_BY(UPDATED_BY);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source field: USER.UPDATED_BY")
    public void setUPDATED_BY(String UPDATED_BY) {
        this.UPDATED_BY = UPDATED_BY == null ? null : UPDATED_BY.trim();
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: USER")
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
        User other = (User) that;
        return (this.getUSER_ID() == null ? other.getUSER_ID() == null : this.getUSER_ID().equals(other.getUSER_ID()))
            && (this.getLOGIN_NAME() == null ? other.getLOGIN_NAME() == null : this.getLOGIN_NAME().equals(other.getLOGIN_NAME()))
            && (this.getPWD_RESET() == null ? other.getPWD_RESET() == null : this.getPWD_RESET().equals(other.getPWD_RESET()))
            && (this.getEMAIL() == null ? other.getEMAIL() == null : this.getEMAIL().equals(other.getEMAIL()))
            && (this.getNAME() == null ? other.getNAME() == null : this.getNAME().equals(other.getNAME()))
            && (this.getSTATE() == null ? other.getSTATE() == null : this.getSTATE().equals(other.getSTATE()))
            && (this.getALLOW_CONCURRENT_LOGIN() == null ? other.getALLOW_CONCURRENT_LOGIN() == null : this.getALLOW_CONCURRENT_LOGIN().equals(other.getALLOW_CONCURRENT_LOGIN()))
            && (this.getPREFERRED_LOCALE() == null ? other.getPREFERRED_LOCALE() == null : this.getPREFERRED_LOCALE().equals(other.getPREFERRED_LOCALE()))
            && (this.getLOGIN_ATTEMPT() == null ? other.getLOGIN_ATTEMPT() == null : this.getLOGIN_ATTEMPT().equals(other.getLOGIN_ATTEMPT()))
            && (this.getHOMEPAGE() == null ? other.getHOMEPAGE() == null : this.getHOMEPAGE().equals(other.getHOMEPAGE()))
            && (this.getLAST_SYSTEM_READ_TIME() == null ? other.getLAST_SYSTEM_READ_TIME() == null : this.getLAST_SYSTEM_READ_TIME().equals(other.getLAST_SYSTEM_READ_TIME()))
            && (this.getLAST_USER_READ_TIME() == null ? other.getLAST_USER_READ_TIME() == null : this.getLAST_USER_READ_TIME().equals(other.getLAST_USER_READ_TIME()))
            && (this.getCREATED_DT() == null ? other.getCREATED_DT() == null : this.getCREATED_DT().equals(other.getCREATED_DT()))
            && (this.getCREATED_BY() == null ? other.getCREATED_BY() == null : this.getCREATED_BY().equals(other.getCREATED_BY()))
            && (this.getUPDATED_DT() == null ? other.getUPDATED_DT() == null : this.getUPDATED_DT().equals(other.getUPDATED_DT()))
            && (this.getUPDATED_BY() == null ? other.getUPDATED_BY() == null : this.getUPDATED_BY().equals(other.getUPDATED_BY()));
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: USER")
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getUSER_ID() == null) ? 0 : getUSER_ID().hashCode());
        result = prime * result + ((getLOGIN_NAME() == null) ? 0 : getLOGIN_NAME().hashCode());
        result = prime * result + ((getPWD_RESET() == null) ? 0 : getPWD_RESET().hashCode());
        result = prime * result + ((getEMAIL() == null) ? 0 : getEMAIL().hashCode());
        result = prime * result + ((getNAME() == null) ? 0 : getNAME().hashCode());
        result = prime * result + ((getSTATE() == null) ? 0 : getSTATE().hashCode());
        result = prime * result + ((getALLOW_CONCURRENT_LOGIN() == null) ? 0 : getALLOW_CONCURRENT_LOGIN().hashCode());
        result = prime * result + ((getPREFERRED_LOCALE() == null) ? 0 : getPREFERRED_LOCALE().hashCode());
        result = prime * result + ((getLOGIN_ATTEMPT() == null) ? 0 : getLOGIN_ATTEMPT().hashCode());
        result = prime * result + ((getHOMEPAGE() == null) ? 0 : getHOMEPAGE().hashCode());
        result = prime * result + ((getLAST_SYSTEM_READ_TIME() == null) ? 0 : getLAST_SYSTEM_READ_TIME().hashCode());
        result = prime * result + ((getLAST_USER_READ_TIME() == null) ? 0 : getLAST_USER_READ_TIME().hashCode());
        result = prime * result + ((getCREATED_DT() == null) ? 0 : getCREATED_DT().hashCode());
        result = prime * result + ((getCREATED_BY() == null) ? 0 : getCREATED_BY().hashCode());
        result = prime * result + ((getUPDATED_DT() == null) ? 0 : getUPDATED_DT().hashCode());
        result = prime * result + ((getUPDATED_BY() == null) ? 0 : getUPDATED_BY().hashCode());
        return result;
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: USER")
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", USER_ID=").append(USER_ID);
        sb.append(", LOGIN_NAME=").append(LOGIN_NAME);
        sb.append(", PWD_RESET=").append(PWD_RESET);
        sb.append(", EMAIL=").append(EMAIL);
        sb.append(", NAME=").append(NAME);
        sb.append(", STATE=").append(STATE);
        sb.append(", ALLOW_CONCURRENT_LOGIN=").append(ALLOW_CONCURRENT_LOGIN);
        sb.append(", PREFERRED_LOCALE=").append(PREFERRED_LOCALE);
        sb.append(", LOGIN_ATTEMPT=").append(LOGIN_ATTEMPT);
        sb.append(", HOMEPAGE=").append(HOMEPAGE);
        sb.append(", LAST_SYSTEM_READ_TIME=").append(LAST_SYSTEM_READ_TIME);
        sb.append(", LAST_USER_READ_TIME=").append(LAST_USER_READ_TIME);
        sb.append(", CREATED_DT=").append(CREATED_DT);
        sb.append(", CREATED_BY=").append(CREATED_BY);
        sb.append(", UPDATED_DT=").append(UPDATED_DT);
        sb.append(", UPDATED_BY=").append(UPDATED_BY);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}