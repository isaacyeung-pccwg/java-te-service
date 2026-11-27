package com.pccwglobal.insight.te.jdbc.mapper;

import java.sql.JDBCType;
import javax.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

public final class AppStatusDynamicSqlSupport {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.717+08:00", comments="Source Table: tblAppStatus")
    public static final AppStatus appStatus = new AppStatus();

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.717+08:00", comments="Source field: tblAppStatus.ID")
    public static final SqlColumn<String> ID = appStatus.ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.718+08:00", comments="Source field: tblAppStatus.StatusName")
    public static final SqlColumn<String> statusName = appStatus.statusName;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.717+08:00", comments="Source Table: tblAppStatus")
    public static final class AppStatus extends AliasableSqlTable<AppStatus> {
        public final SqlColumn<String> ID = column("ID", JDBCType.CHAR);

        public final SqlColumn<String> statusName = column("StatusName", JDBCType.CHAR);

        public AppStatus() {
            super("tblAppStatus", AppStatus::new);
        }
    }
}