package com.pccwglobal.insight.te.jdbc.mapper;

import java.io.Serializable;
import java.util.Date;
import javax.annotation.Generated;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class JoinEvent implements Serializable {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.ID")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.TEID")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer TEID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.TravelPlan")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer travelPlan;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.EventID")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer eventID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.EventName")
    @NotNull
    @Size(min = 0, max = 255 , message = "length must be between {min} and {max}")
    private String eventName;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.JoinReasonCode")
    @Size(min = 0, max = 10 , message = "length must be between {min} and {max}")
    private String joinReasonCode;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.CreateBy")
    @NotNull
    @Size(min = 0, max = 40 , message = "length must be between {min} and {max}")
    private String createBy;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.CreateDate")
    @NotNull
    private Date createDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.UpdateBy")
    @NotNull
    @Size(min = 0, max = 40 , message = "length must be between {min} and {max}")
    private String updateBy;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.UpdateDate")
    @NotNull
    private Date updateDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.JoinReasonText")
    @Size(min = 0, max = 65535 , message = "length must be between {min} and {max}")
    private String joinReasonText;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source Table: tblTEJoinEvent")
    private static final long serialVersionUID = 1L;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.ID")
    public Integer getID() {
        return ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source Table: tblTEJoinEvent")
    public JoinEvent withID(Integer ID) {
        this.setID(ID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.ID")
    public void setID(Integer ID) {
        this.ID = ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.TEID")
    public Integer getTEID() {
        return TEID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source Table: tblTEJoinEvent")
    public JoinEvent withTEID(Integer TEID) {
        this.setTEID(TEID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.TEID")
    public void setTEID(Integer TEID) {
        this.TEID = TEID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.TravelPlan")
    public Integer getTravelPlan() {
        return travelPlan;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source Table: tblTEJoinEvent")
    public JoinEvent withTravelPlan(Integer travelPlan) {
        this.setTravelPlan(travelPlan);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.TravelPlan")
    public void setTravelPlan(Integer travelPlan) {
        this.travelPlan = travelPlan;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.EventID")
    public Integer getEventID() {
        return eventID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source Table: tblTEJoinEvent")
    public JoinEvent withEventID(Integer eventID) {
        this.setEventID(eventID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.EventID")
    public void setEventID(Integer eventID) {
        this.eventID = eventID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.EventName")
    public String getEventName() {
        return eventName;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source Table: tblTEJoinEvent")
    public JoinEvent withEventName(String eventName) {
        this.setEventName(eventName);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.EventName")
    public void setEventName(String eventName) {
        this.eventName = eventName == null ? null : eventName.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.JoinReasonCode")
    public String getJoinReasonCode() {
        return joinReasonCode;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source Table: tblTEJoinEvent")
    public JoinEvent withJoinReasonCode(String joinReasonCode) {
        this.setJoinReasonCode(joinReasonCode);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.JoinReasonCode")
    public void setJoinReasonCode(String joinReasonCode) {
        this.joinReasonCode = joinReasonCode == null ? null : joinReasonCode.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.CreateBy")
    public String getCreateBy() {
        return createBy;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source Table: tblTEJoinEvent")
    public JoinEvent withCreateBy(String createBy) {
        this.setCreateBy(createBy);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.CreateBy")
    public void setCreateBy(String createBy) {
        this.createBy = createBy == null ? null : createBy.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.CreateDate")
    public Date getCreateDate() {
        return createDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source Table: tblTEJoinEvent")
    public JoinEvent withCreateDate(Date createDate) {
        this.setCreateDate(createDate);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.CreateDate")
    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.UpdateBy")
    public String getUpdateBy() {
        return updateBy;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source Table: tblTEJoinEvent")
    public JoinEvent withUpdateBy(String updateBy) {
        this.setUpdateBy(updateBy);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.UpdateBy")
    public void setUpdateBy(String updateBy) {
        this.updateBy = updateBy == null ? null : updateBy.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.UpdateDate")
    public Date getUpdateDate() {
        return updateDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source Table: tblTEJoinEvent")
    public JoinEvent withUpdateDate(Date updateDate) {
        this.setUpdateDate(updateDate);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.UpdateDate")
    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.JoinReasonText")
    public String getJoinReasonText() {
        return joinReasonText;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source Table: tblTEJoinEvent")
    public JoinEvent withJoinReasonText(String joinReasonText) {
        this.setJoinReasonText(joinReasonText);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.JoinReasonText")
    public void setJoinReasonText(String joinReasonText) {
        this.joinReasonText = joinReasonText == null ? null : joinReasonText.trim();
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source Table: tblTEJoinEvent")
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
        JoinEvent other = (JoinEvent) that;
        return (this.getID() == null ? other.getID() == null : this.getID().equals(other.getID()))
            && (this.getTEID() == null ? other.getTEID() == null : this.getTEID().equals(other.getTEID()))
            && (this.getTravelPlan() == null ? other.getTravelPlan() == null : this.getTravelPlan().equals(other.getTravelPlan()))
            && (this.getEventID() == null ? other.getEventID() == null : this.getEventID().equals(other.getEventID()))
            && (this.getEventName() == null ? other.getEventName() == null : this.getEventName().equals(other.getEventName()))
            && (this.getJoinReasonCode() == null ? other.getJoinReasonCode() == null : this.getJoinReasonCode().equals(other.getJoinReasonCode()))
            && (this.getCreateBy() == null ? other.getCreateBy() == null : this.getCreateBy().equals(other.getCreateBy()))
            && (this.getCreateDate() == null ? other.getCreateDate() == null : this.getCreateDate().equals(other.getCreateDate()))
            && (this.getUpdateBy() == null ? other.getUpdateBy() == null : this.getUpdateBy().equals(other.getUpdateBy()))
            && (this.getUpdateDate() == null ? other.getUpdateDate() == null : this.getUpdateDate().equals(other.getUpdateDate()))
            && (this.getJoinReasonText() == null ? other.getJoinReasonText() == null : this.getJoinReasonText().equals(other.getJoinReasonText()));
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source Table: tblTEJoinEvent")
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getID() == null) ? 0 : getID().hashCode());
        result = prime * result + ((getTEID() == null) ? 0 : getTEID().hashCode());
        result = prime * result + ((getTravelPlan() == null) ? 0 : getTravelPlan().hashCode());
        result = prime * result + ((getEventID() == null) ? 0 : getEventID().hashCode());
        result = prime * result + ((getEventName() == null) ? 0 : getEventName().hashCode());
        result = prime * result + ((getJoinReasonCode() == null) ? 0 : getJoinReasonCode().hashCode());
        result = prime * result + ((getCreateBy() == null) ? 0 : getCreateBy().hashCode());
        result = prime * result + ((getCreateDate() == null) ? 0 : getCreateDate().hashCode());
        result = prime * result + ((getUpdateBy() == null) ? 0 : getUpdateBy().hashCode());
        result = prime * result + ((getUpdateDate() == null) ? 0 : getUpdateDate().hashCode());
        result = prime * result + ((getJoinReasonText() == null) ? 0 : getJoinReasonText().hashCode());
        return result;
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source Table: tblTEJoinEvent")
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", ID=").append(ID);
        sb.append(", TEID=").append(TEID);
        sb.append(", travelPlan=").append(travelPlan);
        sb.append(", eventID=").append(eventID);
        sb.append(", eventName=").append(eventName);
        sb.append(", joinReasonCode=").append(joinReasonCode);
        sb.append(", createBy=").append(createBy);
        sb.append(", createDate=").append(createDate);
        sb.append(", updateBy=").append(updateBy);
        sb.append(", updateDate=").append(updateDate);
        sb.append(", joinReasonText=").append(joinReasonText);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}