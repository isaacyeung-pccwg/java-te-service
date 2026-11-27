package com.pccwglobal.insight.te.jdbc.mapper;

import java.io.Serializable;
import java.util.Date;
import javax.annotation.Generated;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class EventManagementEvent implements Serializable {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblEMEvent.ID")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblEMEvent.Name")
    @NotNull
    @Size(min = 0, max = 255 , message = "length must be between {min} and {max}")
    private String name;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblEMEvent.Type")
    @NotNull
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String type;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblEMEvent.Status")
    @Size(min = 0, max = 10 , message = "length must be between {min} and {max}")
    private String status;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblEMEvent.CountryID")
    @NotNull
    @Size(min = 0, max = 3 , message = "length must be between {min} and {max}")
    private String countryID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblEMEvent.City")
    @NotNull
    @Size(min = 0, max = 80 , message = "length must be between {min} and {max}")
    private String city;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblEMEvent.Address")
    @Size(min = 0, max = 255 , message = "length must be between {min} and {max}")
    private String address;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblEMEvent.ShortDesc")
    @Size(min = 0, max = 255 , message = "length must be between {min} and {max}")
    private String shortDesc;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblEMEvent.StartDate")
    @NotNull
    private Date startDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.EndDate")
    @NotNull
    private Date endDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.PublishedDate")
    private Date publishedDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.EnrollDeadlineDate")
    private Date enrollDeadlineDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.URL")
    @Size(min = 0, max = 255 , message = "length must be between {min} and {max}")
    private String URL;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.RequireCEOAppr")
    @NotNull
    private Boolean requireCEOAppr;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.RequireEventAppr")
    @NotNull
    private Boolean requireEventAppr;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.SMTApprDeadlineDate")
    private Date SMTApprDeadlineDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.EnableEnroll")
    @NotNull
    private Boolean enableEnroll;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.Category")
    @Size(min = 0, max = 10 , message = "length must be between {min} and {max}")
    private String category;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.IsInternal")
    private Boolean isInternal;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.CreatedBy")
    @NotNull
    @Size(min = 0, max = 12 , message = "length must be between {min} and {max}")
    private String createdBy;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.CreatedDate")
    @NotNull
    private Date createdDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.UpdatedBy")
    @Size(min = 0, max = 12 , message = "length must be between {min} and {max}")
    private String updatedBy;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.UpdatedDate")
    @NotNull
    private Date updatedDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.DetailedDesc")
    @Size(min = 0, max = 2147483647 , message = "length must be between {min} and {max}")
    private String detailedDesc;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    private static final long serialVersionUID = 1L;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblEMEvent.ID")
    public Integer getID() {
        return ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source Table: tblEMEvent")
    public EventManagementEvent withID(Integer ID) {
        this.setID(ID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblEMEvent.ID")
    public void setID(Integer ID) {
        this.ID = ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblEMEvent.Name")
    public String getName() {
        return name;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source Table: tblEMEvent")
    public EventManagementEvent withName(String name) {
        this.setName(name);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblEMEvent.Name")
    public void setName(String name) {
        this.name = name == null ? null : name.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblEMEvent.Type")
    public String getType() {
        return type;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source Table: tblEMEvent")
    public EventManagementEvent withType(String type) {
        this.setType(type);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblEMEvent.Type")
    public void setType(String type) {
        this.type = type == null ? null : type.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblEMEvent.Status")
    public String getStatus() {
        return status;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source Table: tblEMEvent")
    public EventManagementEvent withStatus(String status) {
        this.setStatus(status);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblEMEvent.Status")
    public void setStatus(String status) {
        this.status = status == null ? null : status.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblEMEvent.CountryID")
    public String getCountryID() {
        return countryID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source Table: tblEMEvent")
    public EventManagementEvent withCountryID(String countryID) {
        this.setCountryID(countryID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblEMEvent.CountryID")
    public void setCountryID(String countryID) {
        this.countryID = countryID == null ? null : countryID.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblEMEvent.City")
    public String getCity() {
        return city;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source Table: tblEMEvent")
    public EventManagementEvent withCity(String city) {
        this.setCity(city);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblEMEvent.City")
    public void setCity(String city) {
        this.city = city == null ? null : city.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblEMEvent.Address")
    public String getAddress() {
        return address;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source Table: tblEMEvent")
    public EventManagementEvent withAddress(String address) {
        this.setAddress(address);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblEMEvent.Address")
    public void setAddress(String address) {
        this.address = address == null ? null : address.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblEMEvent.ShortDesc")
    public String getShortDesc() {
        return shortDesc;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source Table: tblEMEvent")
    public EventManagementEvent withShortDesc(String shortDesc) {
        this.setShortDesc(shortDesc);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblEMEvent.ShortDesc")
    public void setShortDesc(String shortDesc) {
        this.shortDesc = shortDesc == null ? null : shortDesc.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.StartDate")
    public Date getStartDate() {
        return startDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    public EventManagementEvent withStartDate(Date startDate) {
        this.setStartDate(startDate);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.StartDate")
    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.EndDate")
    public Date getEndDate() {
        return endDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    public EventManagementEvent withEndDate(Date endDate) {
        this.setEndDate(endDate);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.EndDate")
    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.PublishedDate")
    public Date getPublishedDate() {
        return publishedDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    public EventManagementEvent withPublishedDate(Date publishedDate) {
        this.setPublishedDate(publishedDate);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.PublishedDate")
    public void setPublishedDate(Date publishedDate) {
        this.publishedDate = publishedDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.EnrollDeadlineDate")
    public Date getEnrollDeadlineDate() {
        return enrollDeadlineDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    public EventManagementEvent withEnrollDeadlineDate(Date enrollDeadlineDate) {
        this.setEnrollDeadlineDate(enrollDeadlineDate);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.EnrollDeadlineDate")
    public void setEnrollDeadlineDate(Date enrollDeadlineDate) {
        this.enrollDeadlineDate = enrollDeadlineDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.URL")
    public String getURL() {
        return URL;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    public EventManagementEvent withURL(String URL) {
        this.setURL(URL);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.URL")
    public void setURL(String URL) {
        this.URL = URL == null ? null : URL.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.RequireCEOAppr")
    public Boolean getRequireCEOAppr() {
        return requireCEOAppr;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    public EventManagementEvent withRequireCEOAppr(Boolean requireCEOAppr) {
        this.setRequireCEOAppr(requireCEOAppr);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.RequireCEOAppr")
    public void setRequireCEOAppr(Boolean requireCEOAppr) {
        this.requireCEOAppr = requireCEOAppr;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.RequireEventAppr")
    public Boolean getRequireEventAppr() {
        return requireEventAppr;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    public EventManagementEvent withRequireEventAppr(Boolean requireEventAppr) {
        this.setRequireEventAppr(requireEventAppr);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.RequireEventAppr")
    public void setRequireEventAppr(Boolean requireEventAppr) {
        this.requireEventAppr = requireEventAppr;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.SMTApprDeadlineDate")
    public Date getSMTApprDeadlineDate() {
        return SMTApprDeadlineDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    public EventManagementEvent withSMTApprDeadlineDate(Date SMTApprDeadlineDate) {
        this.setSMTApprDeadlineDate(SMTApprDeadlineDate);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.SMTApprDeadlineDate")
    public void setSMTApprDeadlineDate(Date SMTApprDeadlineDate) {
        this.SMTApprDeadlineDate = SMTApprDeadlineDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.EnableEnroll")
    public Boolean getEnableEnroll() {
        return enableEnroll;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    public EventManagementEvent withEnableEnroll(Boolean enableEnroll) {
        this.setEnableEnroll(enableEnroll);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.EnableEnroll")
    public void setEnableEnroll(Boolean enableEnroll) {
        this.enableEnroll = enableEnroll;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.Category")
    public String getCategory() {
        return category;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    public EventManagementEvent withCategory(String category) {
        this.setCategory(category);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.Category")
    public void setCategory(String category) {
        this.category = category == null ? null : category.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.IsInternal")
    public Boolean getIsInternal() {
        return isInternal;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    public EventManagementEvent withIsInternal(Boolean isInternal) {
        this.setIsInternal(isInternal);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.IsInternal")
    public void setIsInternal(Boolean isInternal) {
        this.isInternal = isInternal;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.CreatedBy")
    public String getCreatedBy() {
        return createdBy;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    public EventManagementEvent withCreatedBy(String createdBy) {
        this.setCreatedBy(createdBy);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.CreatedBy")
    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy == null ? null : createdBy.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.CreatedDate")
    public Date getCreatedDate() {
        return createdDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    public EventManagementEvent withCreatedDate(Date createdDate) {
        this.setCreatedDate(createdDate);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.CreatedDate")
    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.UpdatedBy")
    public String getUpdatedBy() {
        return updatedBy;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    public EventManagementEvent withUpdatedBy(String updatedBy) {
        this.setUpdatedBy(updatedBy);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.UpdatedBy")
    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy == null ? null : updatedBy.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.UpdatedDate")
    public Date getUpdatedDate() {
        return updatedDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    public EventManagementEvent withUpdatedDate(Date updatedDate) {
        this.setUpdatedDate(updatedDate);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.UpdatedDate")
    public void setUpdatedDate(Date updatedDate) {
        this.updatedDate = updatedDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.DetailedDesc")
    public String getDetailedDesc() {
        return detailedDesc;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    public EventManagementEvent withDetailedDesc(String detailedDesc) {
        this.setDetailedDesc(detailedDesc);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.DetailedDesc")
    public void setDetailedDesc(String detailedDesc) {
        this.detailedDesc = detailedDesc == null ? null : detailedDesc.trim();
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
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
        EventManagementEvent other = (EventManagementEvent) that;
        return (this.getID() == null ? other.getID() == null : this.getID().equals(other.getID()))
            && (this.getName() == null ? other.getName() == null : this.getName().equals(other.getName()))
            && (this.getType() == null ? other.getType() == null : this.getType().equals(other.getType()))
            && (this.getStatus() == null ? other.getStatus() == null : this.getStatus().equals(other.getStatus()))
            && (this.getCountryID() == null ? other.getCountryID() == null : this.getCountryID().equals(other.getCountryID()))
            && (this.getCity() == null ? other.getCity() == null : this.getCity().equals(other.getCity()))
            && (this.getAddress() == null ? other.getAddress() == null : this.getAddress().equals(other.getAddress()))
            && (this.getShortDesc() == null ? other.getShortDesc() == null : this.getShortDesc().equals(other.getShortDesc()))
            && (this.getStartDate() == null ? other.getStartDate() == null : this.getStartDate().equals(other.getStartDate()))
            && (this.getEndDate() == null ? other.getEndDate() == null : this.getEndDate().equals(other.getEndDate()))
            && (this.getPublishedDate() == null ? other.getPublishedDate() == null : this.getPublishedDate().equals(other.getPublishedDate()))
            && (this.getEnrollDeadlineDate() == null ? other.getEnrollDeadlineDate() == null : this.getEnrollDeadlineDate().equals(other.getEnrollDeadlineDate()))
            && (this.getURL() == null ? other.getURL() == null : this.getURL().equals(other.getURL()))
            && (this.getRequireCEOAppr() == null ? other.getRequireCEOAppr() == null : this.getRequireCEOAppr().equals(other.getRequireCEOAppr()))
            && (this.getRequireEventAppr() == null ? other.getRequireEventAppr() == null : this.getRequireEventAppr().equals(other.getRequireEventAppr()))
            && (this.getSMTApprDeadlineDate() == null ? other.getSMTApprDeadlineDate() == null : this.getSMTApprDeadlineDate().equals(other.getSMTApprDeadlineDate()))
            && (this.getEnableEnroll() == null ? other.getEnableEnroll() == null : this.getEnableEnroll().equals(other.getEnableEnroll()))
            && (this.getCategory() == null ? other.getCategory() == null : this.getCategory().equals(other.getCategory()))
            && (this.getIsInternal() == null ? other.getIsInternal() == null : this.getIsInternal().equals(other.getIsInternal()))
            && (this.getCreatedBy() == null ? other.getCreatedBy() == null : this.getCreatedBy().equals(other.getCreatedBy()))
            && (this.getCreatedDate() == null ? other.getCreatedDate() == null : this.getCreatedDate().equals(other.getCreatedDate()))
            && (this.getUpdatedBy() == null ? other.getUpdatedBy() == null : this.getUpdatedBy().equals(other.getUpdatedBy()))
            && (this.getUpdatedDate() == null ? other.getUpdatedDate() == null : this.getUpdatedDate().equals(other.getUpdatedDate()))
            && (this.getDetailedDesc() == null ? other.getDetailedDesc() == null : this.getDetailedDesc().equals(other.getDetailedDesc()));
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getID() == null) ? 0 : getID().hashCode());
        result = prime * result + ((getName() == null) ? 0 : getName().hashCode());
        result = prime * result + ((getType() == null) ? 0 : getType().hashCode());
        result = prime * result + ((getStatus() == null) ? 0 : getStatus().hashCode());
        result = prime * result + ((getCountryID() == null) ? 0 : getCountryID().hashCode());
        result = prime * result + ((getCity() == null) ? 0 : getCity().hashCode());
        result = prime * result + ((getAddress() == null) ? 0 : getAddress().hashCode());
        result = prime * result + ((getShortDesc() == null) ? 0 : getShortDesc().hashCode());
        result = prime * result + ((getStartDate() == null) ? 0 : getStartDate().hashCode());
        result = prime * result + ((getEndDate() == null) ? 0 : getEndDate().hashCode());
        result = prime * result + ((getPublishedDate() == null) ? 0 : getPublishedDate().hashCode());
        result = prime * result + ((getEnrollDeadlineDate() == null) ? 0 : getEnrollDeadlineDate().hashCode());
        result = prime * result + ((getURL() == null) ? 0 : getURL().hashCode());
        result = prime * result + ((getRequireCEOAppr() == null) ? 0 : getRequireCEOAppr().hashCode());
        result = prime * result + ((getRequireEventAppr() == null) ? 0 : getRequireEventAppr().hashCode());
        result = prime * result + ((getSMTApprDeadlineDate() == null) ? 0 : getSMTApprDeadlineDate().hashCode());
        result = prime * result + ((getEnableEnroll() == null) ? 0 : getEnableEnroll().hashCode());
        result = prime * result + ((getCategory() == null) ? 0 : getCategory().hashCode());
        result = prime * result + ((getIsInternal() == null) ? 0 : getIsInternal().hashCode());
        result = prime * result + ((getCreatedBy() == null) ? 0 : getCreatedBy().hashCode());
        result = prime * result + ((getCreatedDate() == null) ? 0 : getCreatedDate().hashCode());
        result = prime * result + ((getUpdatedBy() == null) ? 0 : getUpdatedBy().hashCode());
        result = prime * result + ((getUpdatedDate() == null) ? 0 : getUpdatedDate().hashCode());
        result = prime * result + ((getDetailedDesc() == null) ? 0 : getDetailedDesc().hashCode());
        return result;
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", ID=").append(ID);
        sb.append(", name=").append(name);
        sb.append(", type=").append(type);
        sb.append(", status=").append(status);
        sb.append(", countryID=").append(countryID);
        sb.append(", city=").append(city);
        sb.append(", address=").append(address);
        sb.append(", shortDesc=").append(shortDesc);
        sb.append(", startDate=").append(startDate);
        sb.append(", endDate=").append(endDate);
        sb.append(", publishedDate=").append(publishedDate);
        sb.append(", enrollDeadlineDate=").append(enrollDeadlineDate);
        sb.append(", URL=").append(URL);
        sb.append(", requireCEOAppr=").append(requireCEOAppr);
        sb.append(", requireEventAppr=").append(requireEventAppr);
        sb.append(", SMTApprDeadlineDate=").append(SMTApprDeadlineDate);
        sb.append(", enableEnroll=").append(enableEnroll);
        sb.append(", category=").append(category);
        sb.append(", isInternal=").append(isInternal);
        sb.append(", createdBy=").append(createdBy);
        sb.append(", createdDate=").append(createdDate);
        sb.append(", updatedBy=").append(updatedBy);
        sb.append(", updatedDate=").append(updatedDate);
        sb.append(", detailedDesc=").append(detailedDesc);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}