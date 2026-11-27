package com.pccwglobal.insight.te.jdbc.mapper;

import java.io.Serializable;
import java.util.Date;
import javax.annotation.Generated;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class TEEventLog implements Serializable {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.ID")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.ReferenceID")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer referenceID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.LogDate")
    private Date logDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.LogUser")
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String logUser;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.DocType")
    @Size(min = 0, max = 30 , message = "length must be between {min} and {max}")
    private String docType;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.Action")
    @Size(min = 0, max = 200 , message = "length must be between {min} and {max}")
    private String action;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.Attachment")
    @Size(min = 0, max = 200 , message = "length must be between {min} and {max}")
    private String attachment;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.Filter1")
    @Size(min = 0, max = 200 , message = "length must be between {min} and {max}")
    private String filter1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.Hidden")
    @NotNull
    private Boolean hidden;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.OriginalFile")
    @Size(min = 0, max = 200 , message = "length must be between {min} and {max}")
    private String originalFile;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.Description")
    @Size(min = 0, max = 65535 , message = "length must be between {min} and {max}")
    private String description;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEEventLog")
    private static final long serialVersionUID = 1L;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.ID")
    public Integer getID() {
        return ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEEventLog")
    public TEEventLog withID(Integer ID) {
        this.setID(ID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.ID")
    public void setID(Integer ID) {
        this.ID = ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.ReferenceID")
    public Integer getReferenceID() {
        return referenceID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEEventLog")
    public TEEventLog withReferenceID(Integer referenceID) {
        this.setReferenceID(referenceID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.ReferenceID")
    public void setReferenceID(Integer referenceID) {
        this.referenceID = referenceID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.LogDate")
    public Date getLogDate() {
        return logDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEEventLog")
    public TEEventLog withLogDate(Date logDate) {
        this.setLogDate(logDate);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.LogDate")
    public void setLogDate(Date logDate) {
        this.logDate = logDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.LogUser")
    public String getLogUser() {
        return logUser;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEEventLog")
    public TEEventLog withLogUser(String logUser) {
        this.setLogUser(logUser);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.LogUser")
    public void setLogUser(String logUser) {
        this.logUser = logUser == null ? null : logUser.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.DocType")
    public String getDocType() {
        return docType;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEEventLog")
    public TEEventLog withDocType(String docType) {
        this.setDocType(docType);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.DocType")
    public void setDocType(String docType) {
        this.docType = docType == null ? null : docType.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.Action")
    public String getAction() {
        return action;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEEventLog")
    public TEEventLog withAction(String action) {
        this.setAction(action);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.Action")
    public void setAction(String action) {
        this.action = action == null ? null : action.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.Attachment")
    public String getAttachment() {
        return attachment;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEEventLog")
    public TEEventLog withAttachment(String attachment) {
        this.setAttachment(attachment);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.Attachment")
    public void setAttachment(String attachment) {
        this.attachment = attachment == null ? null : attachment.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.Filter1")
    public String getFilter1() {
        return filter1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEEventLog")
    public TEEventLog withFilter1(String filter1) {
        this.setFilter1(filter1);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.Filter1")
    public void setFilter1(String filter1) {
        this.filter1 = filter1 == null ? null : filter1.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.Hidden")
    public Boolean getHidden() {
        return hidden;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEEventLog")
    public TEEventLog withHidden(Boolean hidden) {
        this.setHidden(hidden);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.Hidden")
    public void setHidden(Boolean hidden) {
        this.hidden = hidden;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.OriginalFile")
    public String getOriginalFile() {
        return originalFile;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEEventLog")
    public TEEventLog withOriginalFile(String originalFile) {
        this.setOriginalFile(originalFile);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.OriginalFile")
    public void setOriginalFile(String originalFile) {
        this.originalFile = originalFile == null ? null : originalFile.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.Description")
    public String getDescription() {
        return description;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEEventLog")
    public TEEventLog withDescription(String description) {
        this.setDescription(description);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.Description")
    public void setDescription(String description) {
        this.description = description == null ? null : description.trim();
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEEventLog")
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
        TEEventLog other = (TEEventLog) that;
        return (this.getID() == null ? other.getID() == null : this.getID().equals(other.getID()))
            && (this.getReferenceID() == null ? other.getReferenceID() == null : this.getReferenceID().equals(other.getReferenceID()))
            && (this.getLogDate() == null ? other.getLogDate() == null : this.getLogDate().equals(other.getLogDate()))
            && (this.getLogUser() == null ? other.getLogUser() == null : this.getLogUser().equals(other.getLogUser()))
            && (this.getDocType() == null ? other.getDocType() == null : this.getDocType().equals(other.getDocType()))
            && (this.getAction() == null ? other.getAction() == null : this.getAction().equals(other.getAction()))
            && (this.getAttachment() == null ? other.getAttachment() == null : this.getAttachment().equals(other.getAttachment()))
            && (this.getFilter1() == null ? other.getFilter1() == null : this.getFilter1().equals(other.getFilter1()))
            && (this.getHidden() == null ? other.getHidden() == null : this.getHidden().equals(other.getHidden()))
            && (this.getOriginalFile() == null ? other.getOriginalFile() == null : this.getOriginalFile().equals(other.getOriginalFile()))
            && (this.getDescription() == null ? other.getDescription() == null : this.getDescription().equals(other.getDescription()));
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEEventLog")
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getID() == null) ? 0 : getID().hashCode());
        result = prime * result + ((getReferenceID() == null) ? 0 : getReferenceID().hashCode());
        result = prime * result + ((getLogDate() == null) ? 0 : getLogDate().hashCode());
        result = prime * result + ((getLogUser() == null) ? 0 : getLogUser().hashCode());
        result = prime * result + ((getDocType() == null) ? 0 : getDocType().hashCode());
        result = prime * result + ((getAction() == null) ? 0 : getAction().hashCode());
        result = prime * result + ((getAttachment() == null) ? 0 : getAttachment().hashCode());
        result = prime * result + ((getFilter1() == null) ? 0 : getFilter1().hashCode());
        result = prime * result + ((getHidden() == null) ? 0 : getHidden().hashCode());
        result = prime * result + ((getOriginalFile() == null) ? 0 : getOriginalFile().hashCode());
        result = prime * result + ((getDescription() == null) ? 0 : getDescription().hashCode());
        return result;
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEEventLog")
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", ID=").append(ID);
        sb.append(", referenceID=").append(referenceID);
        sb.append(", logDate=").append(logDate);
        sb.append(", logUser=").append(logUser);
        sb.append(", docType=").append(docType);
        sb.append(", action=").append(action);
        sb.append(", attachment=").append(attachment);
        sb.append(", filter1=").append(filter1);
        sb.append(", hidden=").append(hidden);
        sb.append(", originalFile=").append(originalFile);
        sb.append(", description=").append(description);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}