package com.pccwglobal.insight.te.jdbc.mapper;

import java.math.BigDecimal;
import java.sql.JDBCType;
import java.util.Date;
import javax.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

public final class StaffGroupDynamicSqlSupport {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblStaffGps")
    public static final StaffGroup staffGroup = new StaffGroup();

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source field: tblStaffGps.LoginName")
    public static final SqlColumn<String> loginName = staffGroup.loginName;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source field: tblStaffGps.GroupID")
    public static final SqlColumn<String> groupID = staffGroup.groupID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source field: tblStaffGps.BudgetFrm")
    public static final SqlColumn<BigDecimal> budgetFrm = staffGroup.budgetFrm;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source field: tblStaffGps.BudgetTo")
    public static final SqlColumn<BigDecimal> budgetTo = staffGroup.budgetTo;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source field: tblStaffGps.Default_Appr")
    public static final SqlColumn<Integer> default_Appr = staffGroup.default_Appr;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source field: tblStaffGps.Region")
    public static final SqlColumn<String> region = staffGroup.region;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source field: tblStaffGps.LastUpdatedBy")
    public static final SqlColumn<String> lastUpdatedBy = staffGroup.lastUpdatedBy;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source field: tblStaffGps.LastModifiedOn")
    public static final SqlColumn<Date> lastModifiedOn = staffGroup.lastModifiedOn;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source field: tblStaffGps.Pool")
    public static final SqlColumn<Short> pool = staffGroup.pool;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source field: tblStaffGps.SignedCo")
    public static final SqlColumn<Integer> signedCo = staffGroup.signedCo;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source field: tblStaffGps.CostType")
    public static final SqlColumn<String> costType = staffGroup.costType;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source field: tblStaffGps.Pool_RFQB")
    public static final SqlColumn<Integer> pool_RFQB = staffGroup.pool_RFQB;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source field: tblStaffGps.Filter1")
    public static final SqlColumn<String> filter1 = staffGroup.filter1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblStaffGps")
    public static final class StaffGroup extends AliasableSqlTable<StaffGroup> {
        public final SqlColumn<String> loginName = column("LoginName", JDBCType.VARCHAR);

        public final SqlColumn<String> groupID = column("GroupID", JDBCType.VARCHAR);

        public final SqlColumn<BigDecimal> budgetFrm = column("BudgetFrm", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> budgetTo = column("BudgetTo", JDBCType.DECIMAL);

        public final SqlColumn<Integer> default_Appr = column("Default_Appr", JDBCType.INTEGER);

        public final SqlColumn<String> region = column("Region", JDBCType.VARCHAR);

        public final SqlColumn<String> lastUpdatedBy = column("LastUpdatedBy", JDBCType.VARCHAR);

        public final SqlColumn<Date> lastModifiedOn = column("LastModifiedOn", JDBCType.TIMESTAMP);

        public final SqlColumn<Short> pool = column("Pool", JDBCType.SMALLINT);

        public final SqlColumn<Integer> signedCo = column("SignedCo", JDBCType.INTEGER);

        public final SqlColumn<String> costType = column("CostType", JDBCType.VARCHAR);

        public final SqlColumn<Integer> pool_RFQB = column("Pool_RFQB", JDBCType.INTEGER);

        public final SqlColumn<String> filter1 = column("Filter1", JDBCType.VARCHAR);

        public StaffGroup() {
            super("tblStaffGps", StaffGroup::new);
        }
    }
}