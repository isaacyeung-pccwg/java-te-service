package com.pccwglobal.insight.te.jdbc.mapper;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import javax.annotation.Generated;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.Size;

public class BRBudgetLine implements Serializable {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.ID")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.BRID")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer BRID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.MALineID")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer MALineID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.LineNum")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer lineNum;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.OrderType")
    @Size(min = 0, max = 10 , message = "length must be between {min} and {max}")
    private String orderType;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.BudgetType")
    @Size(min = 0, max = 10 , message = "length must be between {min} and {max}")
    private String budgetType;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.VendorCode")
    @Size(min = 0, max = 100 , message = "length must be between {min} and {max}")
    private String vendorCode;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.NewVendorName")
    @Size(min = 0, max = 50 , message = "length must be between {min} and {max}")
    private String newVendorName;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.CostType")
    @Size(min = 0, max = 100 , message = "length must be between {min} and {max}")
    private String costType;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.CostCat")
    @Size(min = 0, max = 100 , message = "length must be between {min} and {max}")
    private String costCat;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.CostSubcat")
    @Size(min = 0, max = 100 , message = "length must be between {min} and {max}")
    private String costSubcat;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.Nomenclate")
    @Size(min = 0, max = 255 , message = "length must be between {min} and {max}")
    private String nomenclate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.SRNum")
    @Size(min = 0, max = 10 , message = "length must be between {min} and {max}")
    private String SRNum;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.Description")
    @Size(min = 0, max = 255 , message = "length must be between {min} and {max}")
    private String description;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.CCC")
    @Size(min = 0, max = 10 , message = "length must be between {min} and {max}")
    private String CCC;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.SignedCo")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer signedCo;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.FromAddress1")
    @Size(min = 0, max = 100 , message = "length must be between {min} and {max}")
    private String fromAddress1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.FromAddress2")
    @Size(min = 0, max = 100 , message = "length must be between {min} and {max}")
    private String fromAddress2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.FromAddress3")
    @Size(min = 0, max = 100 , message = "length must be between {min} and {max}")
    private String fromAddress3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.FromCountry")
    @Size(min = 0, max = 100 , message = "length must be between {min} and {max}")
    private String fromCountry;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.FromCity")
    @Size(min = 0, max = 100 , message = "length must be between {min} and {max}")
    private String fromCity;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.ToAddress1")
    @Size(min = 0, max = 100 , message = "length must be between {min} and {max}")
    private String toAddress1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.ToAddress2")
    @Size(min = 0, max = 100 , message = "length must be between {min} and {max}")
    private String toAddress2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.ToAddress3")
    @Size(min = 0, max = 100 , message = "length must be between {min} and {max}")
    private String toAddress3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.ToCountry")
    @Size(min = 0, max = 100 , message = "length must be between {min} and {max}")
    private String toCountry;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.ToCity")
    @Size(min = 0, max = 100 , message = "length must be between {min} and {max}")
    private String toCity;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.Currency")
    @Size(min = 0, max = 3 , message = "length must be between {min} and {max}")
    private String currency;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.ExRate_USD")
    private BigDecimal exRate_USD;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.UnitCost")
    private BigDecimal unitCost;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.UOM")
    @Size(min = 0, max = 2 , message = "length must be between {min} and {max}")
    private String UOM;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.Quantity")
    private BigDecimal quantity;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.ContractPeriod")
    private BigDecimal contractPeriod;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.ContractStart")
    private Date contractStart;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.ContractEnd")
    private Date contractEnd;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.WONum")
    @Size(min = 0, max = 8 , message = "length must be between {min} and {max}")
    private String WONum;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.RefNum")
    @Size(min = 0, max = 50 , message = "length must be between {min} and {max}")
    private String refNum;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.CreateUser")
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String createUser;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.CreateDate")
    private Date createDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.LastUpdUser")
    @Size(min = 0, max = 20 , message = "length must be between {min} and {max}")
    private String lastUpdUser;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.LastUpdDate")
    private Date lastUpdDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.PrevCostItemID")
    @Max(value=2147483647,message="maximum cannot be higher than {value}")
    @Min(value=-2147483648,message="minimum cannot be lower than {value}")
    private Integer prevCostItemID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.CostSaving")
    private BigDecimal costSaving;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.ProductCode")
    @Size(min = 0, max = 30 , message = "length must be between {min} and {max}")
    private String productCode;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source Table: tblBRBudgetLine")
    private static final long serialVersionUID = 1L;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.ID")
    public Integer getID() {
        return ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withID(Integer ID) {
        this.setID(ID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.ID")
    public void setID(Integer ID) {
        this.ID = ID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.BRID")
    public Integer getBRID() {
        return BRID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withBRID(Integer BRID) {
        this.setBRID(BRID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.BRID")
    public void setBRID(Integer BRID) {
        this.BRID = BRID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.MALineID")
    public Integer getMALineID() {
        return MALineID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withMALineID(Integer MALineID) {
        this.setMALineID(MALineID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.MALineID")
    public void setMALineID(Integer MALineID) {
        this.MALineID = MALineID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.LineNum")
    public Integer getLineNum() {
        return lineNum;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withLineNum(Integer lineNum) {
        this.setLineNum(lineNum);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.LineNum")
    public void setLineNum(Integer lineNum) {
        this.lineNum = lineNum;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.OrderType")
    public String getOrderType() {
        return orderType;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withOrderType(String orderType) {
        this.setOrderType(orderType);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.OrderType")
    public void setOrderType(String orderType) {
        this.orderType = orderType == null ? null : orderType.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.BudgetType")
    public String getBudgetType() {
        return budgetType;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withBudgetType(String budgetType) {
        this.setBudgetType(budgetType);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.BudgetType")
    public void setBudgetType(String budgetType) {
        this.budgetType = budgetType == null ? null : budgetType.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.VendorCode")
    public String getVendorCode() {
        return vendorCode;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withVendorCode(String vendorCode) {
        this.setVendorCode(vendorCode);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.VendorCode")
    public void setVendorCode(String vendorCode) {
        this.vendorCode = vendorCode == null ? null : vendorCode.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.NewVendorName")
    public String getNewVendorName() {
        return newVendorName;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withNewVendorName(String newVendorName) {
        this.setNewVendorName(newVendorName);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.NewVendorName")
    public void setNewVendorName(String newVendorName) {
        this.newVendorName = newVendorName == null ? null : newVendorName.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.CostType")
    public String getCostType() {
        return costType;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withCostType(String costType) {
        this.setCostType(costType);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.CostType")
    public void setCostType(String costType) {
        this.costType = costType == null ? null : costType.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.CostCat")
    public String getCostCat() {
        return costCat;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withCostCat(String costCat) {
        this.setCostCat(costCat);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.CostCat")
    public void setCostCat(String costCat) {
        this.costCat = costCat == null ? null : costCat.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.CostSubcat")
    public String getCostSubcat() {
        return costSubcat;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withCostSubcat(String costSubcat) {
        this.setCostSubcat(costSubcat);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.CostSubcat")
    public void setCostSubcat(String costSubcat) {
        this.costSubcat = costSubcat == null ? null : costSubcat.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.Nomenclate")
    public String getNomenclate() {
        return nomenclate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withNomenclate(String nomenclate) {
        this.setNomenclate(nomenclate);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.Nomenclate")
    public void setNomenclate(String nomenclate) {
        this.nomenclate = nomenclate == null ? null : nomenclate.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.SRNum")
    public String getSRNum() {
        return SRNum;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withSRNum(String SRNum) {
        this.setSRNum(SRNum);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.SRNum")
    public void setSRNum(String SRNum) {
        this.SRNum = SRNum == null ? null : SRNum.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.Description")
    public String getDescription() {
        return description;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withDescription(String description) {
        this.setDescription(description);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.Description")
    public void setDescription(String description) {
        this.description = description == null ? null : description.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.CCC")
    public String getCCC() {
        return CCC;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withCCC(String CCC) {
        this.setCCC(CCC);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.CCC")
    public void setCCC(String CCC) {
        this.CCC = CCC == null ? null : CCC.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.SignedCo")
    public Integer getSignedCo() {
        return signedCo;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withSignedCo(Integer signedCo) {
        this.setSignedCo(signedCo);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.SignedCo")
    public void setSignedCo(Integer signedCo) {
        this.signedCo = signedCo;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.FromAddress1")
    public String getFromAddress1() {
        return fromAddress1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withFromAddress1(String fromAddress1) {
        this.setFromAddress1(fromAddress1);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.FromAddress1")
    public void setFromAddress1(String fromAddress1) {
        this.fromAddress1 = fromAddress1 == null ? null : fromAddress1.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.FromAddress2")
    public String getFromAddress2() {
        return fromAddress2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withFromAddress2(String fromAddress2) {
        this.setFromAddress2(fromAddress2);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.FromAddress2")
    public void setFromAddress2(String fromAddress2) {
        this.fromAddress2 = fromAddress2 == null ? null : fromAddress2.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.FromAddress3")
    public String getFromAddress3() {
        return fromAddress3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withFromAddress3(String fromAddress3) {
        this.setFromAddress3(fromAddress3);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.FromAddress3")
    public void setFromAddress3(String fromAddress3) {
        this.fromAddress3 = fromAddress3 == null ? null : fromAddress3.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.FromCountry")
    public String getFromCountry() {
        return fromCountry;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withFromCountry(String fromCountry) {
        this.setFromCountry(fromCountry);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.FromCountry")
    public void setFromCountry(String fromCountry) {
        this.fromCountry = fromCountry == null ? null : fromCountry.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.FromCity")
    public String getFromCity() {
        return fromCity;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withFromCity(String fromCity) {
        this.setFromCity(fromCity);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.FromCity")
    public void setFromCity(String fromCity) {
        this.fromCity = fromCity == null ? null : fromCity.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.ToAddress1")
    public String getToAddress1() {
        return toAddress1;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withToAddress1(String toAddress1) {
        this.setToAddress1(toAddress1);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.ToAddress1")
    public void setToAddress1(String toAddress1) {
        this.toAddress1 = toAddress1 == null ? null : toAddress1.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.ToAddress2")
    public String getToAddress2() {
        return toAddress2;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withToAddress2(String toAddress2) {
        this.setToAddress2(toAddress2);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.ToAddress2")
    public void setToAddress2(String toAddress2) {
        this.toAddress2 = toAddress2 == null ? null : toAddress2.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.ToAddress3")
    public String getToAddress3() {
        return toAddress3;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withToAddress3(String toAddress3) {
        this.setToAddress3(toAddress3);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.ToAddress3")
    public void setToAddress3(String toAddress3) {
        this.toAddress3 = toAddress3 == null ? null : toAddress3.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.ToCountry")
    public String getToCountry() {
        return toCountry;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withToCountry(String toCountry) {
        this.setToCountry(toCountry);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.ToCountry")
    public void setToCountry(String toCountry) {
        this.toCountry = toCountry == null ? null : toCountry.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.ToCity")
    public String getToCity() {
        return toCity;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withToCity(String toCity) {
        this.setToCity(toCity);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.ToCity")
    public void setToCity(String toCity) {
        this.toCity = toCity == null ? null : toCity.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.Currency")
    public String getCurrency() {
        return currency;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withCurrency(String currency) {
        this.setCurrency(currency);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.Currency")
    public void setCurrency(String currency) {
        this.currency = currency == null ? null : currency.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.ExRate_USD")
    public BigDecimal getExRate_USD() {
        return exRate_USD;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withExRate_USD(BigDecimal exRate_USD) {
        this.setExRate_USD(exRate_USD);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.ExRate_USD")
    public void setExRate_USD(BigDecimal exRate_USD) {
        this.exRate_USD = exRate_USD;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.UnitCost")
    public BigDecimal getUnitCost() {
        return unitCost;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withUnitCost(BigDecimal unitCost) {
        this.setUnitCost(unitCost);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.UnitCost")
    public void setUnitCost(BigDecimal unitCost) {
        this.unitCost = unitCost;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.UOM")
    public String getUOM() {
        return UOM;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withUOM(String UOM) {
        this.setUOM(UOM);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.UOM")
    public void setUOM(String UOM) {
        this.UOM = UOM == null ? null : UOM.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.Quantity")
    public BigDecimal getQuantity() {
        return quantity;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withQuantity(BigDecimal quantity) {
        this.setQuantity(quantity);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblBRBudgetLine.Quantity")
    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.ContractPeriod")
    public BigDecimal getContractPeriod() {
        return contractPeriod;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withContractPeriod(BigDecimal contractPeriod) {
        this.setContractPeriod(contractPeriod);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.ContractPeriod")
    public void setContractPeriod(BigDecimal contractPeriod) {
        this.contractPeriod = contractPeriod;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.ContractStart")
    public Date getContractStart() {
        return contractStart;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withContractStart(Date contractStart) {
        this.setContractStart(contractStart);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.ContractStart")
    public void setContractStart(Date contractStart) {
        this.contractStart = contractStart;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.ContractEnd")
    public Date getContractEnd() {
        return contractEnd;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withContractEnd(Date contractEnd) {
        this.setContractEnd(contractEnd);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.ContractEnd")
    public void setContractEnd(Date contractEnd) {
        this.contractEnd = contractEnd;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.WONum")
    public String getWONum() {
        return WONum;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withWONum(String WONum) {
        this.setWONum(WONum);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.WONum")
    public void setWONum(String WONum) {
        this.WONum = WONum == null ? null : WONum.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.RefNum")
    public String getRefNum() {
        return refNum;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withRefNum(String refNum) {
        this.setRefNum(refNum);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.RefNum")
    public void setRefNum(String refNum) {
        this.refNum = refNum == null ? null : refNum.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.CreateUser")
    public String getCreateUser() {
        return createUser;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withCreateUser(String createUser) {
        this.setCreateUser(createUser);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.CreateUser")
    public void setCreateUser(String createUser) {
        this.createUser = createUser == null ? null : createUser.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.CreateDate")
    public Date getCreateDate() {
        return createDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withCreateDate(Date createDate) {
        this.setCreateDate(createDate);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.CreateDate")
    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.LastUpdUser")
    public String getLastUpdUser() {
        return lastUpdUser;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withLastUpdUser(String lastUpdUser) {
        this.setLastUpdUser(lastUpdUser);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.LastUpdUser")
    public void setLastUpdUser(String lastUpdUser) {
        this.lastUpdUser = lastUpdUser == null ? null : lastUpdUser.trim();
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.LastUpdDate")
    public Date getLastUpdDate() {
        return lastUpdDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withLastUpdDate(Date lastUpdDate) {
        this.setLastUpdDate(lastUpdDate);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.LastUpdDate")
    public void setLastUpdDate(Date lastUpdDate) {
        this.lastUpdDate = lastUpdDate;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.PrevCostItemID")
    public Integer getPrevCostItemID() {
        return prevCostItemID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withPrevCostItemID(Integer prevCostItemID) {
        this.setPrevCostItemID(prevCostItemID);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.PrevCostItemID")
    public void setPrevCostItemID(Integer prevCostItemID) {
        this.prevCostItemID = prevCostItemID;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.CostSaving")
    public BigDecimal getCostSaving() {
        return costSaving;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withCostSaving(BigDecimal costSaving) {
        this.setCostSaving(costSaving);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.CostSaving")
    public void setCostSaving(BigDecimal costSaving) {
        this.costSaving = costSaving;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.ProductCode")
    public String getProductCode() {
        return productCode;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source Table: tblBRBudgetLine")
    public BRBudgetLine withProductCode(String productCode) {
        this.setProductCode(productCode);
        return this;
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.ProductCode")
    public void setProductCode(String productCode) {
        this.productCode = productCode == null ? null : productCode.trim();
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source Table: tblBRBudgetLine")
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
        BRBudgetLine other = (BRBudgetLine) that;
        return (this.getID() == null ? other.getID() == null : this.getID().equals(other.getID()))
            && (this.getBRID() == null ? other.getBRID() == null : this.getBRID().equals(other.getBRID()))
            && (this.getMALineID() == null ? other.getMALineID() == null : this.getMALineID().equals(other.getMALineID()))
            && (this.getLineNum() == null ? other.getLineNum() == null : this.getLineNum().equals(other.getLineNum()))
            && (this.getOrderType() == null ? other.getOrderType() == null : this.getOrderType().equals(other.getOrderType()))
            && (this.getBudgetType() == null ? other.getBudgetType() == null : this.getBudgetType().equals(other.getBudgetType()))
            && (this.getVendorCode() == null ? other.getVendorCode() == null : this.getVendorCode().equals(other.getVendorCode()))
            && (this.getNewVendorName() == null ? other.getNewVendorName() == null : this.getNewVendorName().equals(other.getNewVendorName()))
            && (this.getCostType() == null ? other.getCostType() == null : this.getCostType().equals(other.getCostType()))
            && (this.getCostCat() == null ? other.getCostCat() == null : this.getCostCat().equals(other.getCostCat()))
            && (this.getCostSubcat() == null ? other.getCostSubcat() == null : this.getCostSubcat().equals(other.getCostSubcat()))
            && (this.getNomenclate() == null ? other.getNomenclate() == null : this.getNomenclate().equals(other.getNomenclate()))
            && (this.getSRNum() == null ? other.getSRNum() == null : this.getSRNum().equals(other.getSRNum()))
            && (this.getDescription() == null ? other.getDescription() == null : this.getDescription().equals(other.getDescription()))
            && (this.getCCC() == null ? other.getCCC() == null : this.getCCC().equals(other.getCCC()))
            && (this.getSignedCo() == null ? other.getSignedCo() == null : this.getSignedCo().equals(other.getSignedCo()))
            && (this.getFromAddress1() == null ? other.getFromAddress1() == null : this.getFromAddress1().equals(other.getFromAddress1()))
            && (this.getFromAddress2() == null ? other.getFromAddress2() == null : this.getFromAddress2().equals(other.getFromAddress2()))
            && (this.getFromAddress3() == null ? other.getFromAddress3() == null : this.getFromAddress3().equals(other.getFromAddress3()))
            && (this.getFromCountry() == null ? other.getFromCountry() == null : this.getFromCountry().equals(other.getFromCountry()))
            && (this.getFromCity() == null ? other.getFromCity() == null : this.getFromCity().equals(other.getFromCity()))
            && (this.getToAddress1() == null ? other.getToAddress1() == null : this.getToAddress1().equals(other.getToAddress1()))
            && (this.getToAddress2() == null ? other.getToAddress2() == null : this.getToAddress2().equals(other.getToAddress2()))
            && (this.getToAddress3() == null ? other.getToAddress3() == null : this.getToAddress3().equals(other.getToAddress3()))
            && (this.getToCountry() == null ? other.getToCountry() == null : this.getToCountry().equals(other.getToCountry()))
            && (this.getToCity() == null ? other.getToCity() == null : this.getToCity().equals(other.getToCity()))
            && (this.getCurrency() == null ? other.getCurrency() == null : this.getCurrency().equals(other.getCurrency()))
            && (this.getExRate_USD() == null ? other.getExRate_USD() == null : this.getExRate_USD().equals(other.getExRate_USD()))
            && (this.getUnitCost() == null ? other.getUnitCost() == null : this.getUnitCost().equals(other.getUnitCost()))
            && (this.getUOM() == null ? other.getUOM() == null : this.getUOM().equals(other.getUOM()))
            && (this.getQuantity() == null ? other.getQuantity() == null : this.getQuantity().equals(other.getQuantity()))
            && (this.getContractPeriod() == null ? other.getContractPeriod() == null : this.getContractPeriod().equals(other.getContractPeriod()))
            && (this.getContractStart() == null ? other.getContractStart() == null : this.getContractStart().equals(other.getContractStart()))
            && (this.getContractEnd() == null ? other.getContractEnd() == null : this.getContractEnd().equals(other.getContractEnd()))
            && (this.getWONum() == null ? other.getWONum() == null : this.getWONum().equals(other.getWONum()))
            && (this.getRefNum() == null ? other.getRefNum() == null : this.getRefNum().equals(other.getRefNum()))
            && (this.getCreateUser() == null ? other.getCreateUser() == null : this.getCreateUser().equals(other.getCreateUser()))
            && (this.getCreateDate() == null ? other.getCreateDate() == null : this.getCreateDate().equals(other.getCreateDate()))
            && (this.getLastUpdUser() == null ? other.getLastUpdUser() == null : this.getLastUpdUser().equals(other.getLastUpdUser()))
            && (this.getLastUpdDate() == null ? other.getLastUpdDate() == null : this.getLastUpdDate().equals(other.getLastUpdDate()))
            && (this.getPrevCostItemID() == null ? other.getPrevCostItemID() == null : this.getPrevCostItemID().equals(other.getPrevCostItemID()))
            && (this.getCostSaving() == null ? other.getCostSaving() == null : this.getCostSaving().equals(other.getCostSaving()))
            && (this.getProductCode() == null ? other.getProductCode() == null : this.getProductCode().equals(other.getProductCode()));
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source Table: tblBRBudgetLine")
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getID() == null) ? 0 : getID().hashCode());
        result = prime * result + ((getBRID() == null) ? 0 : getBRID().hashCode());
        result = prime * result + ((getMALineID() == null) ? 0 : getMALineID().hashCode());
        result = prime * result + ((getLineNum() == null) ? 0 : getLineNum().hashCode());
        result = prime * result + ((getOrderType() == null) ? 0 : getOrderType().hashCode());
        result = prime * result + ((getBudgetType() == null) ? 0 : getBudgetType().hashCode());
        result = prime * result + ((getVendorCode() == null) ? 0 : getVendorCode().hashCode());
        result = prime * result + ((getNewVendorName() == null) ? 0 : getNewVendorName().hashCode());
        result = prime * result + ((getCostType() == null) ? 0 : getCostType().hashCode());
        result = prime * result + ((getCostCat() == null) ? 0 : getCostCat().hashCode());
        result = prime * result + ((getCostSubcat() == null) ? 0 : getCostSubcat().hashCode());
        result = prime * result + ((getNomenclate() == null) ? 0 : getNomenclate().hashCode());
        result = prime * result + ((getSRNum() == null) ? 0 : getSRNum().hashCode());
        result = prime * result + ((getDescription() == null) ? 0 : getDescription().hashCode());
        result = prime * result + ((getCCC() == null) ? 0 : getCCC().hashCode());
        result = prime * result + ((getSignedCo() == null) ? 0 : getSignedCo().hashCode());
        result = prime * result + ((getFromAddress1() == null) ? 0 : getFromAddress1().hashCode());
        result = prime * result + ((getFromAddress2() == null) ? 0 : getFromAddress2().hashCode());
        result = prime * result + ((getFromAddress3() == null) ? 0 : getFromAddress3().hashCode());
        result = prime * result + ((getFromCountry() == null) ? 0 : getFromCountry().hashCode());
        result = prime * result + ((getFromCity() == null) ? 0 : getFromCity().hashCode());
        result = prime * result + ((getToAddress1() == null) ? 0 : getToAddress1().hashCode());
        result = prime * result + ((getToAddress2() == null) ? 0 : getToAddress2().hashCode());
        result = prime * result + ((getToAddress3() == null) ? 0 : getToAddress3().hashCode());
        result = prime * result + ((getToCountry() == null) ? 0 : getToCountry().hashCode());
        result = prime * result + ((getToCity() == null) ? 0 : getToCity().hashCode());
        result = prime * result + ((getCurrency() == null) ? 0 : getCurrency().hashCode());
        result = prime * result + ((getExRate_USD() == null) ? 0 : getExRate_USD().hashCode());
        result = prime * result + ((getUnitCost() == null) ? 0 : getUnitCost().hashCode());
        result = prime * result + ((getUOM() == null) ? 0 : getUOM().hashCode());
        result = prime * result + ((getQuantity() == null) ? 0 : getQuantity().hashCode());
        result = prime * result + ((getContractPeriod() == null) ? 0 : getContractPeriod().hashCode());
        result = prime * result + ((getContractStart() == null) ? 0 : getContractStart().hashCode());
        result = prime * result + ((getContractEnd() == null) ? 0 : getContractEnd().hashCode());
        result = prime * result + ((getWONum() == null) ? 0 : getWONum().hashCode());
        result = prime * result + ((getRefNum() == null) ? 0 : getRefNum().hashCode());
        result = prime * result + ((getCreateUser() == null) ? 0 : getCreateUser().hashCode());
        result = prime * result + ((getCreateDate() == null) ? 0 : getCreateDate().hashCode());
        result = prime * result + ((getLastUpdUser() == null) ? 0 : getLastUpdUser().hashCode());
        result = prime * result + ((getLastUpdDate() == null) ? 0 : getLastUpdDate().hashCode());
        result = prime * result + ((getPrevCostItemID() == null) ? 0 : getPrevCostItemID().hashCode());
        result = prime * result + ((getCostSaving() == null) ? 0 : getCostSaving().hashCode());
        result = prime * result + ((getProductCode() == null) ? 0 : getProductCode().hashCode());
        return result;
    }

    @Override
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source Table: tblBRBudgetLine")
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", ID=").append(ID);
        sb.append(", BRID=").append(BRID);
        sb.append(", MALineID=").append(MALineID);
        sb.append(", lineNum=").append(lineNum);
        sb.append(", orderType=").append(orderType);
        sb.append(", budgetType=").append(budgetType);
        sb.append(", vendorCode=").append(vendorCode);
        sb.append(", newVendorName=").append(newVendorName);
        sb.append(", costType=").append(costType);
        sb.append(", costCat=").append(costCat);
        sb.append(", costSubcat=").append(costSubcat);
        sb.append(", nomenclate=").append(nomenclate);
        sb.append(", SRNum=").append(SRNum);
        sb.append(", description=").append(description);
        sb.append(", CCC=").append(CCC);
        sb.append(", signedCo=").append(signedCo);
        sb.append(", fromAddress1=").append(fromAddress1);
        sb.append(", fromAddress2=").append(fromAddress2);
        sb.append(", fromAddress3=").append(fromAddress3);
        sb.append(", fromCountry=").append(fromCountry);
        sb.append(", fromCity=").append(fromCity);
        sb.append(", toAddress1=").append(toAddress1);
        sb.append(", toAddress2=").append(toAddress2);
        sb.append(", toAddress3=").append(toAddress3);
        sb.append(", toCountry=").append(toCountry);
        sb.append(", toCity=").append(toCity);
        sb.append(", currency=").append(currency);
        sb.append(", exRate_USD=").append(exRate_USD);
        sb.append(", unitCost=").append(unitCost);
        sb.append(", UOM=").append(UOM);
        sb.append(", quantity=").append(quantity);
        sb.append(", contractPeriod=").append(contractPeriod);
        sb.append(", contractStart=").append(contractStart);
        sb.append(", contractEnd=").append(contractEnd);
        sb.append(", WONum=").append(WONum);
        sb.append(", refNum=").append(refNum);
        sb.append(", createUser=").append(createUser);
        sb.append(", createDate=").append(createDate);
        sb.append(", lastUpdUser=").append(lastUpdUser);
        sb.append(", lastUpdDate=").append(lastUpdDate);
        sb.append(", prevCostItemID=").append(prevCostItemID);
        sb.append(", costSaving=").append(costSaving);
        sb.append(", productCode=").append(productCode);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}