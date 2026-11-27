package com.pccwglobal.insight.te.jdbc.mapper;

import java.sql.JDBCType;
import java.util.Date;
import javax.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

public final class UserDynamicSqlSupport {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.777+08:00", comments="Source Table: USER")
    public static final User user = new User();

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source field: USER.USER_ID")
    public static final SqlColumn<Long> USER_ID = user.USER_ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source field: USER.LOGIN_NAME")
    public static final SqlColumn<String> LOGIN_NAME = user.LOGIN_NAME;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source field: USER.PWD_RESET")
    public static final SqlColumn<Boolean> PWD_RESET = user.PWD_RESET;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source field: USER.EMAIL")
    public static final SqlColumn<String> EMAIL = user.EMAIL;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source field: USER.NAME")
    public static final SqlColumn<String> NAME = user.NAME;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source field: USER.STATE")
    public static final SqlColumn<String> STATE = user.STATE;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source field: USER.ALLOW_CONCURRENT_LOGIN")
    public static final SqlColumn<Short> ALLOW_CONCURRENT_LOGIN = user.ALLOW_CONCURRENT_LOGIN;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source field: USER.PREFERRED_LOCALE")
    public static final SqlColumn<Long> PREFERRED_LOCALE = user.PREFERRED_LOCALE;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source field: USER.LOGIN_ATTEMPT")
    public static final SqlColumn<Integer> LOGIN_ATTEMPT = user.LOGIN_ATTEMPT;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source field: USER.HOMEPAGE")
    public static final SqlColumn<String> HOMEPAGE = user.HOMEPAGE;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source field: USER.LAST_SYSTEM_READ_TIME")
    public static final SqlColumn<Date> LAST_SYSTEM_READ_TIME = user.LAST_SYSTEM_READ_TIME;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source field: USER.LAST_USER_READ_TIME")
    public static final SqlColumn<Date> LAST_USER_READ_TIME = user.LAST_USER_READ_TIME;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source field: USER.CREATED_DT")
    public static final SqlColumn<Date> CREATED_DT = user.CREATED_DT;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source field: USER.CREATED_BY")
    public static final SqlColumn<String> CREATED_BY = user.CREATED_BY;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source field: USER.UPDATED_DT")
    public static final SqlColumn<Date> UPDATED_DT = user.UPDATED_DT;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source field: USER.UPDATED_BY")
    public static final SqlColumn<String> UPDATED_BY = user.UPDATED_BY;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.778+08:00", comments="Source Table: USER")
    public static final class User extends AliasableSqlTable<User> {
        public final SqlColumn<Long> USER_ID = column("USER_ID", JDBCType.BIGINT);

        public final SqlColumn<String> LOGIN_NAME = column("LOGIN_NAME", JDBCType.VARCHAR);

        public final SqlColumn<Boolean> PWD_RESET = column("PWD_RESET", JDBCType.BIT);

        public final SqlColumn<String> EMAIL = column("EMAIL", JDBCType.VARCHAR);

        public final SqlColumn<String> NAME = column("NAME", JDBCType.VARCHAR);

        public final SqlColumn<String> STATE = column("STATE", JDBCType.VARCHAR);

        public final SqlColumn<Short> ALLOW_CONCURRENT_LOGIN = column("ALLOW_CONCURRENT_LOGIN", JDBCType.DECIMAL);

        public final SqlColumn<Long> PREFERRED_LOCALE = column("PREFERRED_LOCALE", JDBCType.BIGINT);

        public final SqlColumn<Integer> LOGIN_ATTEMPT = column("LOGIN_ATTEMPT", JDBCType.INTEGER);

        public final SqlColumn<String> HOMEPAGE = column("HOMEPAGE", JDBCType.VARCHAR);

        public final SqlColumn<Date> LAST_SYSTEM_READ_TIME = column("LAST_SYSTEM_READ_TIME", JDBCType.TIMESTAMP);

        public final SqlColumn<Date> LAST_USER_READ_TIME = column("LAST_USER_READ_TIME", JDBCType.TIMESTAMP);

        public final SqlColumn<Date> CREATED_DT = column("CREATED_DT", JDBCType.TIMESTAMP);

        public final SqlColumn<String> CREATED_BY = column("CREATED_BY", JDBCType.VARCHAR);

        public final SqlColumn<Date> UPDATED_DT = column("UPDATED_DT", JDBCType.TIMESTAMP);

        public final SqlColumn<String> UPDATED_BY = column("UPDATED_BY", JDBCType.VARCHAR);

        public User() {
            super("USER", User::new);
        }
    }
}