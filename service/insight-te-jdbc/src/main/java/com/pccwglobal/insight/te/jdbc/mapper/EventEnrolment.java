package com.pccwglobal.insight.te.jdbc.mapper;

import java.io.Serializable;
import java.util.Date;
import javax.annotation.Generated;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class EventEnrolment implements Serializable {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.ID")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.EventID")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer eventID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.RequesterLogin")
    @NotNull
    @Size(min = 0, max = 12 , message = "length must be between {min} and {max}")
    private String requesterLogin;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.Status")
    @NotNull
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String status;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.ReasonCode")
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String reasonCode;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.ReasonOthers")
    @Size(min = 0, max = 255 , message = "length must be between {min} and {max}")
    private String reasonOthers;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.Justification")
    @Size(min = 0, max = 255 , message = "length must be between {min} and {max}")
    private String justification;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.Attend")
    private Boolean attend;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.SubmittedDate")
    private Date submittedDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.AgreedTncID")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer agreedTncID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.CreatedBy")
    @NotNull
    @Size(min = 0, max = 12 , message = "length must be between {min} and {max}")
    private String createdBy;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.CreatedDate")
    @NotNull
    private Date createdDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.UpdatedBy")
    @Size(min = 0, max = 12 , message = "length must be between {min} and {max}")
    private String updatedBy;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.UpdatedDate")
    @NotNull
    private Date updatedDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblEMEventEnroll")
    private static final long serialVersionUID = 1L;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.ID")
    public Integer getID() {
        return ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblEMEventEnroll")
    public EventEnrolment withID(Integer ID) {
        this.setID(ID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.ID")
    public void setID(Integer ID) {
        this.ID = ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.EventID")
    public Integer getEventID() {
        return eventID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblEMEventEnroll")
    public EventEnrolment withEventID(Integer eventID) {
        this.setEventID(eventID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.EventID")
    public void setEventID(Integer eventID) {
        this.eventID = eventID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.RequesterLogin")
    public String getRequesterLogin() {
        return requesterLogin;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblEMEventEnroll")
    public EventEnrolment withRequesterLogin(String requesterLogin) {
        this.setRequesterLogin(requesterLogin);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.RequesterLogin")
    public void setRequesterLogin(String requesterLogin) {
        this.requesterLogin = requesterLogin == null ? null : requesterLogin.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.Status")
    public String getStatus() {
        return status;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblEMEventEnroll")
    public EventEnrolment withStatus(String status) {
        this.setStatus(status);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.Status")
    public void setStatus(String status) {
        this.status = status == null ? null : status.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.ReasonCode")
    public String getReasonCode() {
        return reasonCode;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblEMEventEnroll")
    public EventEnrolment withReasonCode(String reasonCode) {
        this.setReasonCode(reasonCode);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.ReasonCode")
    public void setReasonCode(String reasonCode) {
        this.reasonCode = reasonCode == null ? null : reasonCode.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.ReasonOthers")
    public String getReasonOthers() {
        return reasonOthers;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblEMEventEnroll")
    public EventEnrolment withReasonOthers(String reasonOthers) {
        this.setReasonOthers(reasonOthers);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.ReasonOthers")
    public void setReasonOthers(String reasonOthers) {
        this.reasonOthers = reasonOthers == null ? null : reasonOthers.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.Justification")
    public String getJustification() {
        return justification;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblEMEventEnroll")
    public EventEnrolment withJustification(String justification) {
        this.setJustification(justification);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.Justification")
    public void setJustification(String justification) {
        this.justification = justification == null ? null : justification.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.Attend")
    public Boolean getAttend() {
        return attend;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblEMEventEnroll")
    public EventEnrolment withAttend(Boolean attend) {
        this.setAttend(attend);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.Attend")
    public void setAttend(Boolean attend) {
        this.attend = attend;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.SubmittedDate")
    public Date getSubmittedDate() {
        return submittedDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblEMEventEnroll")
    public EventEnrolment withSubmittedDate(Date submittedDate) {
        this.setSubmittedDate(submittedDate);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.SubmittedDate")
    public void setSubmittedDate(Date submittedDate) {
        this.submittedDate = submittedDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.AgreedTncID")
    public Integer getAgreedTncID() {
        return agreedTncID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblEMEventEnroll")
    public EventEnrolment withAgreedTncID(Integer agreedTncID) {
        this.setAgreedTncID(agreedTncID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.AgreedTncID")
    public void setAgreedTncID(Integer agreedTncID) {
        this.agreedTncID = agreedTncID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.CreatedBy")
    public String getCreatedBy() {
        return createdBy;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblEMEventEnroll")
    public EventEnrolment withCreatedBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.CreatedBy")
    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy == null ? null : createdBy.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.CreatedDate")
    public Date getCreatedDate() {
        return createdDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblEMEventEnroll")
    public EventEnrolment withCreatedDate(Date createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.CreatedDate")
    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.UpdatedBy")
    public String getUpdatedBy() {
        return updatedBy;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblEMEventEnroll")
    public EventEnrolment withUpdatedBy(String updatedBy) {
        this.setUpdatedBy(updatedBy);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.UpdatedBy")
    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy == null ? null : updatedBy.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.UpdatedDate")
    public Date getUpdatedDate() {
        return updatedDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblEMEventEnroll")
    public EventEnrolment withUpdatedDate(Date updatedDate) {
        this.setUpdatedDate(updatedDate);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.UpdatedDate")
    public void setUpdatedDate(Date updatedDate) {
        this.updatedDate = updatedDate;
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblEMEventEnroll")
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
        EventEnrolment other = (EventEnrolment) that;
        return (this.getID() == null ? other.getID() == null : this.getID().equals(other.getID()))
            && (this.getEventID() == null ? other.getEventID() == null : this.getEventID().equals(other.getEventID()))
            && (this.getRequesterLogin() == null ? other.getRequesterLogin() == null : this.getRequesterLogin().equals(other.getRequesterLogin()))
            && (this.getStatus() == null ? other.getStatus() == null : this.getStatus().equals(other.getStatus()))
            && (this.getReasonCode() == null ? other.getReasonCode() == null : this.getReasonCode().equals(other.getReasonCode()))
            && (this.getReasonOthers() == null ? other.getReasonOthers() == null : this.getReasonOthers().equals(other.getReasonOthers()))
            && (this.getJustification() == null ? other.getJustification() == null : this.getJustification().equals(other.getJustification()))
            && (this.getAttend() == null ? other.getAttend() == null : this.getAttend().equals(other.getAttend()))
            && (this.getSubmittedDate() == null ? other.getSubmittedDate() == null : this.getSubmittedDate().equals(other.getSubmittedDate()))
            && (this.getAgreedTncID() == null ? other.getAgreedTncID() == null : this.getAgreedTncID().equals(other.getAgreedTncID()))
            && (this.getCreatedBy() == null ? other.getCreatedBy() == null : this.getCreatedBy().equals(other.getCreatedBy()))
            && (this.getCreatedDate() == null ? other.getCreatedDate() == null : this.getCreatedDate().equals(other.getCreatedDate()))
            && (this.getUpdatedBy() == null ? other.getUpdatedBy() == null : this.getUpdatedBy().equals(other.getUpdatedBy()))
            && (this.getUpdatedDate() == null ? other.getUpdatedDate() == null : this.getUpdatedDate().equals(other.getUpdatedDate()));
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblEMEventEnroll")
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getID() == null) ? 0 : getID().hashCode());
        result = prime * result + ((getEventID() == null) ? 0 : getEventID().hashCode());
        result = prime * result + ((getRequesterLogin() == null) ? 0 : getRequesterLogin().hashCode());
        result = prime * result + ((getStatus() == null) ? 0 : getStatus().hashCode());
        result = prime * result + ((getReasonCode() == null) ? 0 : getReasonCode().hashCode());
        result = prime * result + ((getReasonOthers() == null) ? 0 : getReasonOthers().hashCode());
        result = prime * result + ((getJustification() == null) ? 0 : getJustification().hashCode());
        result = prime * result + ((getAttend() == null) ? 0 : getAttend().hashCode());
        result = prime * result + ((getSubmittedDate() == null) ? 0 : getSubmittedDate().hashCode());
        result = prime * result + ((getAgreedTncID() == null) ? 0 : getAgreedTncID().hashCode());
        result = prime * result + ((getCreatedBy() == null) ? 0 : getCreatedBy().hashCode());
        result = prime * result + ((getCreatedDate() == null) ? 0 : getCreatedDate().hashCode());
        result = prime * result + ((getUpdatedBy() == null) ? 0 : getUpdatedBy().hashCode());
        result = prime * result + ((getUpdatedDate() == null) ? 0 : getUpdatedDate().hashCode());
        return result;
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblEMEventEnroll")
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", ID=").append(ID);
        sb.append(", eventID=").append(eventID);
        sb.append(", requesterLogin=").append(requesterLogin);
        sb.append(", status=").append(status);
        sb.append(", reasonCode=").append(reasonCode);
        sb.append(", reasonOthers=").append(reasonOthers);
        sb.append(", justification=").append(justification);
        sb.append(", attend=").append(attend);
        sb.append(", submittedDate=").append(submittedDate);
        sb.append(", agreedTncID=").append(agreedTncID);
        sb.append(", createdBy=").append(createdBy);
        sb.append(", createdDate=").append(createdDate);
        sb.append(", updatedBy=").append(updatedBy);
        sb.append(", updatedDate=").append(updatedDate);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}