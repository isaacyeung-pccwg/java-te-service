package com.pccwglobal.insight.te.jdbc.mapper;

import java.sql.JDBCType;

import javax.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

public final class WebServiceDynamicSqlSupport {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source Table: tblWebService")
    public static final WebService webService = new WebService();

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source field: tblWebService.ID")
    public static final SqlColumn<Integer> ID = webService.ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source field: tblWebService.METHOD")
    public static final SqlColumn<String> method = webService.method;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source field: tblWebService.URI")
    public static final SqlColumn<String> URI = webService.URI;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source field: tblWebService.ISACTIVE")
    public static final SqlColumn<Boolean> isActive = webService.isActive;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source field: tblWebService.ALLOW_WILDCRD")
    public static final SqlColumn<Boolean> allow_Wildcard = webService.allow_Wildcard;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source field: tblWebService.REQUIRE_AUTH")
    public static final SqlColumn<Boolean> require_Auth = webService.require_Auth;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source Table: tblWebService")
    public static final class WebService extends AliasableSqlTable<WebService> {
        public final SqlColumn<Integer> ID = column("ID", JDBCType.INTEGER);

        public final SqlColumn<String> method = column("METHOD", JDBCType.VARCHAR);

        public final SqlColumn<String> URI = column("URI", JDBCType.VARCHAR);

        public final SqlColumn<Boolean> isActive = column("ISACTIVE", JDBCType.INTEGER);

        public final SqlColumn<Boolean> allow_Wildcard = column("ALLOW_WILDCRD", JDBCType.INTEGER);

        public final SqlColumn<Boolean> require_Auth = column("REQUIRE_AUTH", JDBCType.INTEGER);

        public WebService() {
            super("tblWebService", WebService::new);
        }
    }
}