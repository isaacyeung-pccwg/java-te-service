package com.pccwglobal.insight.te.jdbc.mapper;

import java.sql.JDBCType;
import java.util.Date;
import javax.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

public final class RoleDynamicSqlSupport {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source Table: ROLE")
    public static final Role role = new Role();

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source field: ROLE.ROLE_ID")
    public static final SqlColumn<Long> ROLE_ID = role.ROLE_ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source field: ROLE.CODE")
    public static final SqlColumn<String> CODE = role.CODE;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source field: ROLE.NAME")
    public static final SqlColumn<String> NAME = role.NAME;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source field: ROLE.PRECEDENCE")
    public static final SqlColumn<Integer> PRECEDENCE = role.PRECEDENCE;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source field: ROLE.CUSTOMER_REQ")
    public static final SqlColumn<Boolean> CUSTOMER_REQ = role.CUSTOMER_REQ;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source field: ROLE.SERVICE_REQ")
    public static final SqlColumn<Boolean> SERVICE_REQ = role.SERVICE_REQ;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source field: ROLE.STATE")
    public static final SqlColumn<String> STATE = role.STATE;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source field: ROLE.CREATED_DT")
    public static final SqlColumn<Date> CREATED_DT = role.CREATED_DT;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source field: ROLE.CREATED_BY")
    public static final SqlColumn<String> CREATED_BY = role.CREATED_BY;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source field: ROLE.UPDATED_DT")
    public static final SqlColumn<Date> UPDATED_DT = role.UPDATED_DT;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source field: ROLE.UPDATED_BY")
    public static final SqlColumn<String> UPDATED_BY = role.UPDATED_BY;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source Table: ROLE")
    public static final class Role extends AliasableSqlTable<Role> {
        public final SqlColumn<Long> ROLE_ID = column("ROLE_ID", JDBCType.BIGINT);

        public final SqlColumn<String> CODE = column("CODE", JDBCType.VARCHAR);

        public final SqlColumn<String> NAME = column("NAME", JDBCType.VARCHAR);

        public final SqlColumn<Integer> PRECEDENCE = column("PRECEDENCE", JDBCType.INTEGER);

        public final SqlColumn<Boolean> CUSTOMER_REQ = column("CUSTOMER_REQ", JDBCType.BIT);

        public final SqlColumn<Boolean> SERVICE_REQ = column("SERVICE_REQ", JDBCType.BIT);

        public final SqlColumn<String> STATE = column("STATE", JDBCType.VARCHAR);

        public final SqlColumn<Date> CREATED_DT = column("CREATED_DT", JDBCType.TIMESTAMP);

        public final SqlColumn<String> CREATED_BY = column("CREATED_BY", JDBCType.VARCHAR);

        public final SqlColumn<Date> UPDATED_DT = column("UPDATED_DT", JDBCType.TIMESTAMP);

        public final SqlColumn<String> UPDATED_BY = column("UPDATED_BY", JDBCType.VARCHAR);

        public Role() {
            super("ROLE", Role::new);
        }
    }
}