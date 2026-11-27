package com.pccwglobal.insight.te.jdbc.mapper;

import java.sql.JDBCType;
import java.util.Date;
import javax.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

public final class UserRoleRelDynamicSqlSupport {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: USER_ROLE_REL")
    public static final UserRoleRel userRoleRel = new UserRoleRel();

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source field: USER_ROLE_REL.USER_ID")
    public static final SqlColumn<Long> USER_ID = userRoleRel.USER_ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source field: USER_ROLE_REL.ROLE_ID")
    public static final SqlColumn<Long> ROLE_ID = userRoleRel.ROLE_ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source field: USER_ROLE_REL.CREATED_DT")
    public static final SqlColumn<Date> CREATED_DT = userRoleRel.CREATED_DT;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source field: USER_ROLE_REL.CREATED_BY")
    public static final SqlColumn<String> CREATED_BY = userRoleRel.CREATED_BY;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source field: USER_ROLE_REL.UPDATED_DT")
    public static final SqlColumn<Date> UPDATED_DT = userRoleRel.UPDATED_DT;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source field: USER_ROLE_REL.UPDATED_BY")
    public static final SqlColumn<String> UPDATED_BY = userRoleRel.UPDATED_BY;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source field: USER_ROLE_REL.STATE")
    public static final SqlColumn<String> STATE = userRoleRel.STATE;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.779+08:00", comments="Source Table: USER_ROLE_REL")
    public static final class UserRoleRel extends AliasableSqlTable<UserRoleRel> {
        public final SqlColumn<Long> USER_ID = column("USER_ID", JDBCType.BIGINT);

        public final SqlColumn<Long> ROLE_ID = column("ROLE_ID", JDBCType.BIGINT);

        public final SqlColumn<Date> CREATED_DT = column("CREATED_DT", JDBCType.TIMESTAMP);

        public final SqlColumn<String> CREATED_BY = column("CREATED_BY", JDBCType.VARCHAR);

        public final SqlColumn<Date> UPDATED_DT = column("UPDATED_DT", JDBCType.TIMESTAMP);

        public final SqlColumn<String> UPDATED_BY = column("UPDATED_BY", JDBCType.VARCHAR);

        public final SqlColumn<String> STATE = column("STATE", JDBCType.VARCHAR);

        public UserRoleRel() {
            super("USER_ROLE_REL", UserRoleRel::new);
        }
    }
}