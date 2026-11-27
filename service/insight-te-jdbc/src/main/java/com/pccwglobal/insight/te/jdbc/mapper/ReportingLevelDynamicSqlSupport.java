package com.pccwglobal.insight.te.jdbc.mapper;

import java.sql.JDBCType;
import java.util.Date;
import javax.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

public final class ReportingLevelDynamicSqlSupport {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source Table: tblReportingLevel")
    public static final ReportingLevel reportingLevel = new ReportingLevel();

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.LoginName")
    public static final SqlColumn<String> loginName = reportingLevel.loginName;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.Supervisor")
    public static final SqlColumn<String> supervisor = reportingLevel.supervisor;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.Department")
    public static final SqlColumn<String> department = reportingLevel.department;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.DeptDetails")
    public static final SqlColumn<String> deptDetails = reportingLevel.deptDetails;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.StaffRegionID")
    public static final SqlColumn<String> staffRegionID = reportingLevel.staffRegionID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.PrimarySolutionOwner")
    public static final SqlColumn<String> primarySolutionOwner = reportingLevel.primarySolutionOwner;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.BidManager")
    public static final SqlColumn<String> bidManager = reportingLevel.bidManager;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.LastUpdatedBy")
    public static final SqlColumn<String> lastUpdatedBy = reportingLevel.lastUpdatedBy;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source field: tblReportingLevel.LastModifiedOn")
    public static final SqlColumn<Date> lastModifiedOn = reportingLevel.lastModifiedOn;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.76+08:00", comments="Source Table: tblReportingLevel")
    public static final class ReportingLevel extends AliasableSqlTable<ReportingLevel> {
        public final SqlColumn<String> loginName = column("LoginName", JDBCType.VARCHAR);

        public final SqlColumn<String> supervisor = column("Supervisor", JDBCType.VARCHAR);

        public final SqlColumn<String> department = column("Department", JDBCType.CHAR);

        public final SqlColumn<String> deptDetails = column("DeptDetails", JDBCType.CHAR);

        public final SqlColumn<String> staffRegionID = column("StaffRegionID", JDBCType.VARCHAR);

        public final SqlColumn<String> primarySolutionOwner = column("PrimarySolutionOwner", JDBCType.VARCHAR);

        public final SqlColumn<String> bidManager = column("BidManager", JDBCType.VARCHAR);

        public final SqlColumn<String> lastUpdatedBy = column("LastUpdatedBy", JDBCType.VARCHAR);

        public final SqlColumn<Date> lastModifiedOn = column("LastModifiedOn", JDBCType.TIMESTAMP);

        public ReportingLevel() {
            super("tblReportingLevel", ReportingLevel::new);
        }
    }
}