package com.pccwglobal.insight.te.jdbc.mapper;

import java.sql.JDBCType;
import javax.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

public final class CompanyEntityDynamicSqlSupport {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source Table: tblCo_Entities")
    public static final CompanyEntity companyEntity = new CompanyEntity();

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source field: tblCo_Entities.CoCode")
    public static final SqlColumn<String> coCode = companyEntity.coCode;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source field: tblCo_Entities.CoName")
    public static final SqlColumn<String> coName = companyEntity.coName;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source field: tblCo_Entities.Active")
    public static final SqlColumn<Integer> active = companyEntity.active;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source field: tblCo_Entities.HvStaff")
    public static final SqlColumn<Integer> hvStaff = companyEntity.hvStaff;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source field: tblCo_Entities.ACCode")
    public static final SqlColumn<String> ACCode = companyEntity.ACCode;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source field: tblCo_Entities.SignedCo")
    public static final SqlColumn<Integer> signedCo = companyEntity.signedCo;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.74+08:00", comments="Source Table: tblCo_Entities")
    public static final class CompanyEntity extends AliasableSqlTable<CompanyEntity> {
        public final SqlColumn<String> coCode = column("CoCode", JDBCType.CHAR);

        public final SqlColumn<String> coName = column("CoName", JDBCType.VARCHAR);

        public final SqlColumn<Integer> active = column("Active", JDBCType.INTEGER);

        public final SqlColumn<Integer> hvStaff = column("HvStaff", JDBCType.INTEGER);

        public final SqlColumn<String> ACCode = column("ACCode", JDBCType.CHAR);

        public final SqlColumn<Integer> signedCo = column("SignedCo", JDBCType.INTEGER);

        public CompanyEntity() {
            super("tblCo_Entities", CompanyEntity::new);
        }
    }
}