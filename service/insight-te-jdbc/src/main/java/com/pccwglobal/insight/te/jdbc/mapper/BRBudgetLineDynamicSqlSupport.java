package com.pccwglobal.insight.te.jdbc.mapper;

import java.math.BigDecimal;
import java.sql.JDBCType;
import java.util.Date;
import javax.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

public final class BRBudgetLineDynamicSqlSupport {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source Table: tblBRBudgetLine")
    public static final BRBudgetLine BRBudgetLine = new BRBudgetLine();

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.ID")
    public static final SqlColumn<Integer> ID = BRBudgetLine.ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.BRID")
    public static final SqlColumn<Integer> BRID = BRBudgetLine.BRID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.MALineID")
    public static final SqlColumn<Integer> MALineID = BRBudgetLine.MALineID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.LineNum")
    public static final SqlColumn<Integer> lineNum = BRBudgetLine.lineNum;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.OrderType")
    public static final SqlColumn<String> orderType = BRBudgetLine.orderType;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.BudgetType")
    public static final SqlColumn<String> budgetType = BRBudgetLine.budgetType;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.VendorCode")
    public static final SqlColumn<String> vendorCode = BRBudgetLine.vendorCode;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.NewVendorName")
    public static final SqlColumn<String> newVendorName = BRBudgetLine.newVendorName;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.CostType")
    public static final SqlColumn<String> costType = BRBudgetLine.costType;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.CostCat")
    public static final SqlColumn<String> costCat = BRBudgetLine.costCat;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.CostSubcat")
    public static final SqlColumn<String> costSubcat = BRBudgetLine.costSubcat;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.Nomenclate")
    public static final SqlColumn<String> nomenclate = BRBudgetLine.nomenclate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.SRNum")
    public static final SqlColumn<String> SRNum = BRBudgetLine.SRNum;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.Description")
    public static final SqlColumn<String> description = BRBudgetLine.description;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.CCC")
    public static final SqlColumn<String> CCC = BRBudgetLine.CCC;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.SignedCo")
    public static final SqlColumn<Integer> signedCo = BRBudgetLine.signedCo;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.FromAddress1")
    public static final SqlColumn<String> fromAddress1 = BRBudgetLine.fromAddress1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.FromAddress2")
    public static final SqlColumn<String> fromAddress2 = BRBudgetLine.fromAddress2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.FromAddress3")
    public static final SqlColumn<String> fromAddress3 = BRBudgetLine.fromAddress3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.FromCountry")
    public static final SqlColumn<String> fromCountry = BRBudgetLine.fromCountry;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.FromCity")
    public static final SqlColumn<String> fromCity = BRBudgetLine.fromCity;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.ToAddress1")
    public static final SqlColumn<String> toAddress1 = BRBudgetLine.toAddress1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.ToAddress2")
    public static final SqlColumn<String> toAddress2 = BRBudgetLine.toAddress2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.ToAddress3")
    public static final SqlColumn<String> toAddress3 = BRBudgetLine.toAddress3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.ToCountry")
    public static final SqlColumn<String> toCountry = BRBudgetLine.toCountry;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.ToCity")
    public static final SqlColumn<String> toCity = BRBudgetLine.toCity;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.Currency")
    public static final SqlColumn<String> currency = BRBudgetLine.currency;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.ExRate_USD")
    public static final SqlColumn<BigDecimal> exRate_USD = BRBudgetLine.exRate_USD;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.UnitCost")
    public static final SqlColumn<BigDecimal> unitCost = BRBudgetLine.unitCost;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.UOM")
    public static final SqlColumn<String> UOM = BRBudgetLine.UOM;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.Quantity")
    public static final SqlColumn<BigDecimal> quantity = BRBudgetLine.quantity;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.ContractPeriod")
    public static final SqlColumn<BigDecimal> contractPeriod = BRBudgetLine.contractPeriod;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.ContractStart")
    public static final SqlColumn<Date> contractStart = BRBudgetLine.contractStart;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.ContractEnd")
    public static final SqlColumn<Date> contractEnd = BRBudgetLine.contractEnd;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.WONum")
    public static final SqlColumn<String> WONum = BRBudgetLine.WONum;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.RefNum")
    public static final SqlColumn<String> refNum = BRBudgetLine.refNum;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.CreateUser")
    public static final SqlColumn<String> createUser = BRBudgetLine.createUser;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.CreateDate")
    public static final SqlColumn<Date> createDate = BRBudgetLine.createDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.LastUpdUser")
    public static final SqlColumn<String> lastUpdUser = BRBudgetLine.lastUpdUser;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.LastUpdDate")
    public static final SqlColumn<Date> lastUpdDate = BRBudgetLine.lastUpdDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.PrevCostItemID")
    public static final SqlColumn<Integer> prevCostItemID = BRBudgetLine.prevCostItemID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.CostSaving")
    public static final SqlColumn<BigDecimal> costSaving = BRBudgetLine.costSaving;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source field: tblBRBudgetLine.ProductCode")
    public static final SqlColumn<String> productCode = BRBudgetLine.productCode;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source Table: tblBRBudgetLine")
    public static final class BRBudgetLine extends AliasableSqlTable<BRBudgetLine> {
        public final SqlColumn<Integer> ID = column("ID", JDBCType.INTEGER);

        public final SqlColumn<Integer> BRID = column("BRID", JDBCType.INTEGER);

        public final SqlColumn<Integer> MALineID = column("MALineID", JDBCType.INTEGER);

        public final SqlColumn<Integer> lineNum = column("LineNum", JDBCType.INTEGER);

        public final SqlColumn<String> orderType = column("OrderType", JDBCType.VARCHAR);

        public final SqlColumn<String> budgetType = column("BudgetType", JDBCType.VARCHAR);

        public final SqlColumn<String> vendorCode = column("VendorCode", JDBCType.VARCHAR);

        public final SqlColumn<String> newVendorName = column("NewVendorName", JDBCType.VARCHAR);

        public final SqlColumn<String> costType = column("CostType", JDBCType.VARCHAR);

        public final SqlColumn<String> costCat = column("CostCat", JDBCType.VARCHAR);

        public final SqlColumn<String> costSubcat = column("CostSubcat", JDBCType.VARCHAR);

        public final SqlColumn<String> nomenclate = column("Nomenclate", JDBCType.VARCHAR);

        public final SqlColumn<String> SRNum = column("SRNum", JDBCType.VARCHAR);

        public final SqlColumn<String> description = column("Description", JDBCType.VARCHAR);

        public final SqlColumn<String> CCC = column("CCC", JDBCType.VARCHAR);

        public final SqlColumn<Integer> signedCo = column("SignedCo", JDBCType.INTEGER);

        public final SqlColumn<String> fromAddress1 = column("FromAddress1", JDBCType.VARCHAR);

        public final SqlColumn<String> fromAddress2 = column("FromAddress2", JDBCType.VARCHAR);

        public final SqlColumn<String> fromAddress3 = column("FromAddress3", JDBCType.VARCHAR);

        public final SqlColumn<String> fromCountry = column("FromCountry", JDBCType.VARCHAR);

        public final SqlColumn<String> fromCity = column("FromCity", JDBCType.VARCHAR);

        public final SqlColumn<String> toAddress1 = column("ToAddress1", JDBCType.VARCHAR);

        public final SqlColumn<String> toAddress2 = column("ToAddress2", JDBCType.VARCHAR);

        public final SqlColumn<String> toAddress3 = column("ToAddress3", JDBCType.VARCHAR);

        public final SqlColumn<String> toCountry = column("ToCountry", JDBCType.VARCHAR);

        public final SqlColumn<String> toCity = column("ToCity", JDBCType.VARCHAR);

        public final SqlColumn<String> currency = column("Currency", JDBCType.VARCHAR);

        public final SqlColumn<BigDecimal> exRate_USD = column("ExRate_USD", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> unitCost = column("UnitCost", JDBCType.DECIMAL);

        public final SqlColumn<String> UOM = column("UOM", JDBCType.VARCHAR);

        public final SqlColumn<BigDecimal> quantity = column("Quantity", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> contractPeriod = column("ContractPeriod", JDBCType.DECIMAL);

        public final SqlColumn<Date> contractStart = column("ContractStart", JDBCType.DATE);

        public final SqlColumn<Date> contractEnd = column("ContractEnd", JDBCType.DATE);

        public final SqlColumn<String> WONum = column("WONum", JDBCType.VARCHAR);

        public final SqlColumn<String> refNum = column("RefNum", JDBCType.VARCHAR);

        public final SqlColumn<String> createUser = column("CreateUser", JDBCType.VARCHAR);

        public final SqlColumn<Date> createDate = column("CreateDate", JDBCType.TIMESTAMP);

        public final SqlColumn<String> lastUpdUser = column("LastUpdUser", JDBCType.VARCHAR);

        public final SqlColumn<Date> lastUpdDate = column("LastUpdDate", JDBCType.TIMESTAMP);

        public final SqlColumn<Integer> prevCostItemID = column("PrevCostItemID", JDBCType.INTEGER);

        public final SqlColumn<BigDecimal> costSaving = column("CostSaving", JDBCType.DECIMAL);

        public final SqlColumn<String> productCode = column("ProductCode", JDBCType.VARCHAR);

        public BRBudgetLine() {
            super("tblBRBudgetLine", BRBudgetLine::new);
        }
    }
}