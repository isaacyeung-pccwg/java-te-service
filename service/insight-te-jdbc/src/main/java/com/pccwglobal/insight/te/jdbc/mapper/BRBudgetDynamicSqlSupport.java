package com.pccwglobal.insight.te.jdbc.mapper;

import java.math.BigDecimal;
import java.sql.JDBCType;
import java.util.Date;
import javax.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

public final class BRBudgetDynamicSqlSupport {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public static final BRBudget BRBudget = new BRBudget();

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ID")
    public static final SqlColumn<Integer> ID = BRBudget.ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.SalesProjectID")
    public static final SqlColumn<String> salesProjectID = BRBudget.salesProjectID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ProjectNum")
    public static final SqlColumn<String> projectNum = BRBudget.projectNum;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source field: tblBRBudget.ProjectName")
    public static final SqlColumn<String> projectName = BRBudget.projectName;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblBRBudget.Description")
    public static final SqlColumn<String> description = BRBudget.description;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblBRBudget.Justification")
    public static final SqlColumn<String> justification = BRBudget.justification;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblBRBudget.ImpactDesc")
    public static final SqlColumn<String> impactDesc = BRBudget.impactDesc;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblBRBudget.ProjectTargetRFS")
    public static final SqlColumn<Date> projectTargetRFS = BRBudget.projectTargetRFS;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblBRBudget.RequestedCapEx")
    public static final SqlColumn<BigDecimal> requestedCapEx = BRBudget.requestedCapEx;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblBRBudget.ApprovedCapEx")
    public static final SqlColumn<BigDecimal> approvedCapEx = BRBudget.approvedCapEx;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblBRBudget.SpentCapEx")
    public static final SqlColumn<BigDecimal> spentCapEx = BRBudget.spentCapEx;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblBRBudget.AllocatedCapEx")
    public static final SqlColumn<BigDecimal> allocatedCapEx = BRBudget.allocatedCapEx;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblBRBudget.RequestedOpEx")
    public static final SqlColumn<BigDecimal> requestedOpEx = BRBudget.requestedOpEx;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblBRBudget.ApprovedOpEx")
    public static final SqlColumn<BigDecimal> approvedOpEx = BRBudget.approvedOpEx;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblBRBudget.SpentOpEx")
    public static final SqlColumn<BigDecimal> spentOpEx = BRBudget.spentOpEx;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblBRBudget.AllocatedOpEx")
    public static final SqlColumn<BigDecimal> allocatedOpEx = BRBudget.allocatedOpEx;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblBRBudget.CurrentStep")
    public static final SqlColumn<Integer> currentStep = BRBudget.currentStep;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblBRBudget.BRStatus")
    public static final SqlColumn<String> BRStatus = BRBudget.BRStatus;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblBRBudget.ProjectManager")
    public static final SqlColumn<String> projectManager = BRBudget.projectManager;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblBRBudget.ProjectInitiator")
    public static final SqlColumn<String> projectInitiator = BRBudget.projectInitiator;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblBRBudget.ProjectSponsor")
    public static final SqlColumn<String> projectSponsor = BRBudget.projectSponsor;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblBRBudget.CreateUser")
    public static final SqlColumn<String> createUser = BRBudget.createUser;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblBRBudget.CreateDate")
    public static final SqlColumn<Date> createDate = BRBudget.createDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblBRBudget.LastUpdUser")
    public static final SqlColumn<String> lastUpdUser = BRBudget.lastUpdUser;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblBRBudget.LastUpdDate")
    public static final SqlColumn<Date> lastUpdDate = BRBudget.lastUpdDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblBRBudget.OriginalBRNo")
    public static final SqlColumn<Integer> originalBRNo = BRBudget.originalBRNo;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblBRBudget.OTNo")
    public static final SqlColumn<Integer> OTNo = BRBudget.OTNo;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblBRBudget.ContinueFlag")
    public static final SqlColumn<Integer> continueFlag = BRBudget.continueFlag;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblBRBudget.MasterBR")
    public static final SqlColumn<Integer> masterBR = BRBudget.masterBR;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblBRBudget.UrgentFlag")
    public static final SqlColumn<Integer> urgentFlag = BRBudget.urgentFlag;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblBRBudget.isEGGenerated")
    public static final SqlColumn<Integer> isEGGenerated = BRBudget.isEGGenerated;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblBRBudget.EGGeneratedUser")
    public static final SqlColumn<String> EGGeneratedUser = BRBudget.EGGeneratedUser;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblBRBudget.EGGeneratedDate")
    public static final SqlColumn<Date> EGGeneratedDate = BRBudget.EGGeneratedDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.781+08:00", comments="Source field: tblBRBudget.PriorityJustification")
    public static final SqlColumn<String> priorityJustification = BRBudget.priorityJustification;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.78+08:00", comments="Source Table: tblBRBudget")
    public static final class BRBudget extends AliasableSqlTable<BRBudget> {
        public final SqlColumn<Integer> ID = column("ID", JDBCType.INTEGER);

        public final SqlColumn<String> salesProjectID = column("SalesProjectID", JDBCType.VARCHAR);

        public final SqlColumn<String> projectNum = column("ProjectNum", JDBCType.VARCHAR);

        public final SqlColumn<String> projectName = column("ProjectName", JDBCType.VARCHAR);

        public final SqlColumn<String> description = column("Description", JDBCType.VARCHAR);

        public final SqlColumn<String> justification = column("Justification", JDBCType.VARCHAR);

        public final SqlColumn<String> impactDesc = column("ImpactDesc", JDBCType.VARCHAR);

        public final SqlColumn<Date> projectTargetRFS = column("ProjectTargetRFS", JDBCType.DATE);

        public final SqlColumn<BigDecimal> requestedCapEx = column("RequestedCapEx", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> approvedCapEx = column("ApprovedCapEx", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> spentCapEx = column("SpentCapEx", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> allocatedCapEx = column("AllocatedCapEx", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> requestedOpEx = column("RequestedOpEx", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> approvedOpEx = column("ApprovedOpEx", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> spentOpEx = column("SpentOpEx", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> allocatedOpEx = column("AllocatedOpEx", JDBCType.DECIMAL);

        public final SqlColumn<Integer> currentStep = column("CurrentStep", JDBCType.INTEGER);

        public final SqlColumn<String> BRStatus = column("BRStatus", JDBCType.VARCHAR);

        public final SqlColumn<String> projectManager = column("ProjectManager", JDBCType.VARCHAR);

        public final SqlColumn<String> projectInitiator = column("ProjectInitiator", JDBCType.VARCHAR);

        public final SqlColumn<String> projectSponsor = column("ProjectSponsor", JDBCType.VARCHAR);

        public final SqlColumn<String> createUser = column("CreateUser", JDBCType.VARCHAR);

        public final SqlColumn<Date> createDate = column("CreateDate", JDBCType.TIMESTAMP);

        public final SqlColumn<String> lastUpdUser = column("LastUpdUser", JDBCType.VARCHAR);

        public final SqlColumn<Date> lastUpdDate = column("LastUpdDate", JDBCType.TIMESTAMP);

        public final SqlColumn<Integer> originalBRNo = column("OriginalBRNo", JDBCType.INTEGER);

        public final SqlColumn<Integer> OTNo = column("OTNo", JDBCType.INTEGER);

        public final SqlColumn<Integer> continueFlag = column("ContinueFlag", JDBCType.INTEGER);

        public final SqlColumn<Integer> masterBR = column("MasterBR", JDBCType.INTEGER);

        public final SqlColumn<Integer> urgentFlag = column("UrgentFlag", JDBCType.INTEGER);

        public final SqlColumn<Integer> isEGGenerated = column("isEGGenerated", JDBCType.INTEGER);

        public final SqlColumn<String> EGGeneratedUser = column("EGGeneratedUser", JDBCType.VARCHAR);

        public final SqlColumn<Date> EGGeneratedDate = column("EGGeneratedDate", JDBCType.TIMESTAMP);

        public final SqlColumn<String> priorityJustification = column("PriorityJustification", JDBCType.LONGVARCHAR);

        public BRBudget() {
            super("tblBRBudget", BRBudget::new);
        }
    }
}