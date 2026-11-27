package com.pccwglobal.insight.te.jdbc.mapper;

import java.sql.JDBCType;

import javax.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

public final class RoleWebRscRelDynamicSqlSupport {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source Table: tblRoleWebRscRel")
    public static final RoleWebRscRel roleWebRscRel = new RoleWebRscRel();

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source field: tblRoleWebRscRel.WEB_RESOURCE_ID")
    public static final SqlColumn<Integer> webResourceID = roleWebRscRel.webResourceID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source field: tblRoleWebRscRel.ROLE_ID")
    public static final SqlColumn<Integer> roleID = roleWebRscRel.roleID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source field: tblRoleWebRscRel.STATE")
    public static final SqlColumn<Integer> state = roleWebRscRel.state;


    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source Table: tblRoleWebRscRel")
    public static final class RoleWebRscRel extends AliasableSqlTable<RoleWebRscRel> {
        public final SqlColumn<Integer> webResourceID = column("WEB_RESOURCE_ID", JDBCType.INTEGER);

        public final SqlColumn<Integer> roleID = column("ROLE_ID", JDBCType.INTEGER);

        public final SqlColumn<Integer> state = column("STATE", JDBCType.INTEGER);

        public RoleWebRscRel() {
            super("tblRoleWebRscRel", RoleWebRscRel::new);
        }
    }
}