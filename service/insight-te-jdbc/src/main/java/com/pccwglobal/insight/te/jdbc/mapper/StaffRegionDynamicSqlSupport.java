package com.pccwglobal.insight.te.jdbc.mapper;

import java.sql.JDBCType;
import javax.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

public final class StaffRegionDynamicSqlSupport {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblStaffRegion")
    public static final StaffRegion staffRegion = new StaffRegion();

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.ID")
    public static final SqlColumn<String> ID = staffRegion.ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.RegionName")
    public static final SqlColumn<String> regionName = staffRegion.regionName;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.RegionParent")
    public static final SqlColumn<String> regionParent = staffRegion.regionParent;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.Active")
    public static final SqlColumn<Integer> active = staffRegion.active;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.Type")
    public static final SqlColumn<String> type = staffRegion.type;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.Sequence")
    public static final SqlColumn<Integer> sequence = staffRegion.sequence;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.RegionMain")
    public static final SqlColumn<String> regionMain = staffRegion.regionMain;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source field: tblStaffRegion.RegionLegal")
    public static final SqlColumn<String> regionLegal = staffRegion.regionLegal;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.761+08:00", comments="Source Table: tblStaffRegion")
    public static final class StaffRegion extends AliasableSqlTable<StaffRegion> {
        public final SqlColumn<String> ID = column("ID", JDBCType.VARCHAR);

        public final SqlColumn<String> regionName = column("RegionName", JDBCType.VARCHAR);

        public final SqlColumn<String> regionParent = column("RegionParent", JDBCType.VARCHAR);

        public final SqlColumn<Integer> active = column("Active", JDBCType.INTEGER);

        public final SqlColumn<String> type = column("Type", JDBCType.VARCHAR);

        public final SqlColumn<Integer> sequence = column("Sequence", JDBCType.INTEGER);

        public final SqlColumn<String> regionMain = column("RegionMain", JDBCType.VARCHAR);

        public final SqlColumn<String> regionLegal = column("RegionLegal", JDBCType.VARCHAR);

        public StaffRegion() {
            super("tblStaffRegion", StaffRegion::new);
        }
    }
}