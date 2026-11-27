package com.pccwglobal.insight.te.jdbc.mapper;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;
import java.util.StringJoiner;
import javax.annotation.Generated;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

public class Vendor implements Serializable {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.ID")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.ACCode")
    @NotNull
    @Size(min = 0, max = 6 , message = "length must be between {min} and {max}")
    private String ACCode;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.EpicorCode")
    @NotNull
    @Size(min = 0, max = 15 , message = "length must be between {min} and {max}")
    private String epicorCode;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.AccrualCode")
    @NotNull
    @Size(min = 0, max = 6 , message = "length must be between {min} and {max}")
    private String accrualCode;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.CoName")
    @NotNull
    @Size(min = 0, max = 80 , message = "length must be between {min} and {max}")
    private String coName;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.Co_CityID")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer co_CityID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.Co_CountryID")
    @Size(min = 0, max = 3 , message = "length must be between {min} and {max}")
    private String co_CountryID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.Tel")
    @NotNull
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String tel;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.Fax")
    @NotNull
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String fax;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.Attn")
    @NotNull
    @Size(min = 0, max = 50 , message = "length must be between {min} and {max}")
    private String attn;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.Email")
    @Size(min = 0, max = 50 , message = "length must be between {min} and {max}")
    private String email;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.Type")
    @NotNull
    @Size(min = 0, max = 4 , message = "length must be between {min} and {max}")
    private String type;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.LastUpdatedBy")
    @NotNull
    @Size(min = 0, max = 12 , message = "length must be between {min} and {max}")
    private String lastUpdatedBy;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.LastModifiedOn")
    @NotNull
    private Date lastModifiedOn;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.vendor_status")
    @Size(min = 0, max = 1 , message = "length must be between {min} and {max}")
    private String vendor_status;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.vendor_type")
    @Size(min = 0, max = 10 , message = "length must be between {min} and {max}")
    private String vendor_type;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.Verifier")
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String verifier;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.GroupID")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer groupID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.CR_filtered")
    @NotNull
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer CR_filtered;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.PaymentGroup")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer paymentGroup;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.GroupPayer")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer groupPayer;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.Co_Address1")
    @Size(min = 0, max = 65535 , message = "length must be between {min} and {max}")
    private String co_Address1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.Co_Address2")
    @Size(min = 0, max = 65535 , message = "length must be between {min} and {max}")
    private String co_Address2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.Co_Address3")
    @Size(min = 0, max = 65535 , message = "length must be between {min} and {max}")
    private String co_Address3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.Address")
    @NotNull
    @Size(min = 0, max = 65535 , message = "length must be between {min} and {max}")
    private String address;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.VIMID")
    private byte[] VIMID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source Table: tblVendor")
    private static final long serialVersionUID = 1L;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.ID")
    public Integer getID() {
        return ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblVendor")
    public Vendor withID(Integer ID) {
        this.setID(ID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.ID")
    public void setID(Integer ID) {
        this.ID = ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.ACCode")
    public String getACCode() {
        return ACCode;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblVendor")
    public Vendor withACCode(String ACCode) {
        this.setACCode(ACCode);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.ACCode")
    public void setACCode(String ACCode) {
        this.ACCode = ACCode == null ? null : ACCode.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.EpicorCode")
    public String getEpicorCode() {
        return epicorCode;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblVendor")
    public Vendor withEpicorCode(String epicorCode) {
        this.setEpicorCode(epicorCode);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.EpicorCode")
    public void setEpicorCode(String epicorCode) {
        this.epicorCode = epicorCode == null ? null : epicorCode.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.AccrualCode")
    public String getAccrualCode() {
        return accrualCode;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblVendor")
    public Vendor withAccrualCode(String accrualCode) {
        this.setAccrualCode(accrualCode);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.AccrualCode")
    public void setAccrualCode(String accrualCode) {
        this.accrualCode = accrualCode == null ? null : accrualCode.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.CoName")
    public String getCoName() {
        return coName;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblVendor")
    public Vendor withCoName(String coName) {
        this.setCoName(coName);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.CoName")
    public void setCoName(String coName) {
        this.coName = coName == null ? null : coName.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.Co_CityID")
    public Integer getCo_CityID() {
        return co_CityID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblVendor")
    public Vendor withCo_CityID(Integer co_CityID) {
        this.setCo_CityID(co_CityID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.Co_CityID")
    public void setCo_CityID(Integer co_CityID) {
        this.co_CityID = co_CityID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.Co_CountryID")
    public String getCo_CountryID() {
        return co_CountryID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblVendor")
    public Vendor withCo_CountryID(String co_CountryID) {
        this.setCo_CountryID(co_CountryID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.Co_CountryID")
    public void setCo_CountryID(String co_CountryID) {
        this.co_CountryID = co_CountryID == null ? null : co_CountryID.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.Tel")
    public String getTel() {
        return tel;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblVendor")
    public Vendor withTel(String tel) {
        this.setTel(tel);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.Tel")
    public void setTel(String tel) {
        this.tel = tel == null ? null : tel.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.Fax")
    public String getFax() {
        return fax;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblVendor")
    public Vendor withFax(String fax) {
        this.setFax(fax);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.Fax")
    public void setFax(String fax) {
        this.fax = fax == null ? null : fax.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.Attn")
    public String getAttn() {
        return attn;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblVendor")
    public Vendor withAttn(String attn) {
        this.setAttn(attn);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.Attn")
    public void setAttn(String attn) {
        this.attn = attn == null ? null : attn.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.Email")
    public String getEmail() {
        return email;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblVendor")
    public Vendor withEmail(String email) {
        this.setEmail(email);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.Email")
    public void setEmail(String email) {
        this.email = email == null ? null : email.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.Type")
    public String getType() {
        return type;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblVendor")
    public Vendor withType(String type) {
        this.setType(type);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.Type")
    public void setType(String type) {
        this.type = type == null ? null : type.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.LastUpdatedBy")
    public String getLastUpdatedBy() {
        return lastUpdatedBy;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblVendor")
    public Vendor withLastUpdatedBy(String lastUpdatedBy) {
        this.setLastUpdatedBy(lastUpdatedBy);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.LastUpdatedBy")
    public void setLastUpdatedBy(String lastUpdatedBy) {
        this.lastUpdatedBy = lastUpdatedBy == null ? null : lastUpdatedBy.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.LastModifiedOn")
    public Date getLastModifiedOn() {
        return lastModifiedOn;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblVendor")
    public Vendor withLastModifiedOn(Date lastModifiedOn) {
        this.setLastModifiedOn(lastModifiedOn);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.LastModifiedOn")
    public void setLastModifiedOn(Date lastModifiedOn) {
        this.lastModifiedOn = lastModifiedOn;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.vendor_status")
    public String getVendor_status() {
        return vendor_status;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblVendor")
    public Vendor withVendor_status(String vendor_status) {
        this.setVendor_status(vendor_status);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.vendor_status")
    public void setVendor_status(String vendor_status) {
        this.vendor_status = vendor_status == null ? null : vendor_status.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.vendor_type")
    public String getVendor_type() {
        return vendor_type;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source Table: tblVendor")
    public Vendor withVendor_type(String vendor_type) {
        this.setVendor_type(vendor_type);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblVendor.vendor_type")
    public void setVendor_type(String vendor_type) {
        this.vendor_type = vendor_type == null ? null : vendor_type.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.Verifier")
    public String getVerifier() {
        return verifier;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source Table: tblVendor")
    public Vendor withVerifier(String verifier) {
        this.setVerifier(verifier);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.Verifier")
    public void setVerifier(String verifier) {
        this.verifier = verifier == null ? null : verifier.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.GroupID")
    public Integer getGroupID() {
        return groupID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source Table: tblVendor")
    public Vendor withGroupID(Integer groupID) {
        this.setGroupID(groupID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.GroupID")
    public void setGroupID(Integer groupID) {
        this.groupID = groupID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.CR_filtered")
    public Integer getCR_filtered() {
        return CR_filtered;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source Table: tblVendor")
    public Vendor withCR_filtered(Integer CR_filtered) {
        this.setCR_filtered(CR_filtered);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.CR_filtered")
    public void setCR_filtered(Integer CR_filtered) {
        this.CR_filtered = CR_filtered;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.PaymentGroup")
    public Integer getPaymentGroup() {
        return paymentGroup;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source Table: tblVendor")
    public Vendor withPaymentGroup(Integer paymentGroup) {
        this.setPaymentGroup(paymentGroup);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.PaymentGroup")
    public void setPaymentGroup(Integer paymentGroup) {
        this.paymentGroup = paymentGroup;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.GroupPayer")
    public Integer getGroupPayer() {
        return groupPayer;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source Table: tblVendor")
    public Vendor withGroupPayer(Integer groupPayer) {
        this.setGroupPayer(groupPayer);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.GroupPayer")
    public void setGroupPayer(Integer groupPayer) {
        this.groupPayer = groupPayer;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.Co_Address1")
    public String getCo_Address1() {
        return co_Address1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source Table: tblVendor")
    public Vendor withCo_Address1(String co_Address1) {
        this.setCo_Address1(co_Address1);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.Co_Address1")
    public void setCo_Address1(String co_Address1) {
        this.co_Address1 = co_Address1 == null ? null : co_Address1.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.Co_Address2")
    public String getCo_Address2() {
        return co_Address2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source Table: tblVendor")
    public Vendor withCo_Address2(String co_Address2) {
        this.setCo_Address2(co_Address2);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.Co_Address2")
    public void setCo_Address2(String co_Address2) {
        this.co_Address2 = co_Address2 == null ? null : co_Address2.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.Co_Address3")
    public String getCo_Address3() {
        return co_Address3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source Table: tblVendor")
    public Vendor withCo_Address3(String co_Address3) {
        this.setCo_Address3(co_Address3);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.Co_Address3")
    public void setCo_Address3(String co_Address3) {
        this.co_Address3 = co_Address3 == null ? null : co_Address3.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.Address")
    public String getAddress() {
        return address;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source Table: tblVendor")
    public Vendor withAddress(String address) {
        this.setAddress(address);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.Address")
    public void setAddress(String address) {
        this.address = address == null ? null : address.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.VIMID")
    public byte[] getVIMID() {
        return VIMID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source Table: tblVendor")
    public Vendor withVIMID(byte[] VIMID) {
        this.setVIMID(VIMID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.VIMID")
    public void setVIMID(byte[] VIMID) {
        this.VIMID = VIMID;
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source Table: tblVendor")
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
        Vendor other = (Vendor) that;
        return (this.getID() == null ? other.getID() == null : this.getID().equals(other.getID()))
            && (this.getACCode() == null ? other.getACCode() == null : this.getACCode().equals(other.getACCode()))
            && (this.getEpicorCode() == null ? other.getEpicorCode() == null : this.getEpicorCode().equals(other.getEpicorCode()))
            && (this.getAccrualCode() == null ? other.getAccrualCode() == null : this.getAccrualCode().equals(other.getAccrualCode()))
            && (this.getCoName() == null ? other.getCoName() == null : this.getCoName().equals(other.getCoName()))
            && (this.getCo_CityID() == null ? other.getCo_CityID() == null : this.getCo_CityID().equals(other.getCo_CityID()))
            && (this.getCo_CountryID() == null ? other.getCo_CountryID() == null : this.getCo_CountryID().equals(other.getCo_CountryID()))
            && (this.getTel() == null ? other.getTel() == null : this.getTel().equals(other.getTel()))
            && (this.getFax() == null ? other.getFax() == null : this.getFax().equals(other.getFax()))
            && (this.getAttn() == null ? other.getAttn() == null : this.getAttn().equals(other.getAttn()))
            && (this.getEmail() == null ? other.getEmail() == null : this.getEmail().equals(other.getEmail()))
            && (this.getType() == null ? other.getType() == null : this.getType().equals(other.getType()))
            && (this.getLastUpdatedBy() == null ? other.getLastUpdatedBy() == null : this.getLastUpdatedBy().equals(other.getLastUpdatedBy()))
            && (this.getLastModifiedOn() == null ? other.getLastModifiedOn() == null : this.getLastModifiedOn().equals(other.getLastModifiedOn()))
            && (this.getVendor_status() == null ? other.getVendor_status() == null : this.getVendor_status().equals(other.getVendor_status()))
            && (this.getVendor_type() == null ? other.getVendor_type() == null : this.getVendor_type().equals(other.getVendor_type()))
            && (this.getVerifier() == null ? other.getVerifier() == null : this.getVerifier().equals(other.getVerifier()))
            && (this.getGroupID() == null ? other.getGroupID() == null : this.getGroupID().equals(other.getGroupID()))
            && (this.getCR_filtered() == null ? other.getCR_filtered() == null : this.getCR_filtered().equals(other.getCR_filtered()))
            && (this.getPaymentGroup() == null ? other.getPaymentGroup() == null : this.getPaymentGroup().equals(other.getPaymentGroup()))
            && (this.getGroupPayer() == null ? other.getGroupPayer() == null : this.getGroupPayer().equals(other.getGroupPayer()));
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source Table: tblVendor")
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getID() == null) ? 0 : getID().hashCode());
        result = prime * result + ((getACCode() == null) ? 0 : getACCode().hashCode());
        result = prime * result + ((getEpicorCode() == null) ? 0 : getEpicorCode().hashCode());
        result = prime * result + ((getAccrualCode() == null) ? 0 : getAccrualCode().hashCode());
        result = prime * result + ((getCoName() == null) ? 0 : getCoName().hashCode());
        result = prime * result + ((getCo_CityID() == null) ? 0 : getCo_CityID().hashCode());
        result = prime * result + ((getCo_CountryID() == null) ? 0 : getCo_CountryID().hashCode());
        result = prime * result + ((getTel() == null) ? 0 : getTel().hashCode());
        result = prime * result + ((getFax() == null) ? 0 : getFax().hashCode());
        result = prime * result + ((getAttn() == null) ? 0 : getAttn().hashCode());
        result = prime * result + ((getEmail() == null) ? 0 : getEmail().hashCode());
        result = prime * result + ((getType() == null) ? 0 : getType().hashCode());
        result = prime * result + ((getLastUpdatedBy() == null) ? 0 : getLastUpdatedBy().hashCode());
        result = prime * result + ((getLastModifiedOn() == null) ? 0 : getLastModifiedOn().hashCode());
        result = prime * result + ((getVendor_status() == null) ? 0 : getVendor_status().hashCode());
        result = prime * result + ((getVendor_type() == null) ? 0 : getVendor_type().hashCode());
        result = prime * result + ((getVerifier() == null) ? 0 : getVerifier().hashCode());
        result = prime * result + ((getGroupID() == null) ? 0 : getGroupID().hashCode());
        result = prime * result + ((getCR_filtered() == null) ? 0 : getCR_filtered().hashCode());
        result = prime * result + ((getPaymentGroup() == null) ? 0 : getPaymentGroup().hashCode());
        result = prime * result + ((getGroupPayer() == null) ? 0 : getGroupPayer().hashCode());
        return result;
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", Vendor.class.getSimpleName() + "[", "]")
                .add("ID=" + ID)
                .add("ACCode='" + ACCode + "'")
                .add("epicorCode='" + epicorCode + "'")
                .add("accrualCode='" + accrualCode + "'")
                .add("coName='" + coName + "'")
                .add("co_CityID=" + co_CityID)
                .add("co_CountryID='" + co_CountryID + "'")
                .add("tel='" + tel + "'")
                .add("fax='" + fax + "'")
                .add("attn='" + attn + "'")
                .add("email='" + email + "'")
                .add("type='" + type + "'")
                .add("lastUpdatedBy='" + lastUpdatedBy + "'")
                .add("lastModifiedOn=" + lastModifiedOn)
                .add("vendor_status='" + vendor_status + "'")
                .add("vendor_type='" + vendor_type + "'")
                .add("verifier='" + verifier + "'")
                .add("groupID=" + groupID)
                .add("CR_filtered=" + CR_filtered)
                .add("paymentGroup=" + paymentGroup)
                .add("groupPayer=" + groupPayer)
                .add("co_Address1='" + co_Address1 + "'")
                .add("co_Address2='" + co_Address2 + "'")
                .add("co_Address3='" + co_Address3 + "'")
                .add("address='" + address + "'")
                .add("VIMID=" + Arrays.toString(VIMID))
                .toString();
    }
}