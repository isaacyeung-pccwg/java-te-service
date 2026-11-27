package com.pccwglobal.insight.te.jdbc.mapper;

import java.sql.JDBCType;
import javax.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

public final class DepartmentDynamicSqlSupport {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.743+08:00", comments="Source Table: tblDepartment")
    public static final Department department = new Department();

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.743+08:00", comments="Source field: tblDepartment.ID")
    public static final SqlColumn<String> ID = department.ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.743+08:00", comments="Source field: tblDepartment.deptname")
    public static final SqlColumn<String> deptname = department.deptname;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.743+08:00", comments="Source field: tblDepartment.Active")
    public static final SqlColumn<Integer> active = department.active;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.743+08:00", comments="Source field: tblDepartment.module")
    public static final SqlColumn<String> module = department.module;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.743+08:00", comments="Source Table: tblDepartment")
    public static final class Department extends AliasableSqlTable<Department> {
        public final SqlColumn<String> ID = column("ID", JDBCType.CHAR);

        public final SqlColumn<String> deptname = column("deptname", JDBCType.CHAR);

        public final SqlColumn<Integer> active = column("Active", JDBCType.INTEGER);

        public final SqlColumn<String> module = column("module", JDBCType.VARCHAR);

        public Department() {
            super("tblDepartment", Department::new);
        }
    }
}