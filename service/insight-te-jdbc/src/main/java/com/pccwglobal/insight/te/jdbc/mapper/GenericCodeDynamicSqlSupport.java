package com.pccwglobal.insight.te.jdbc.mapper;

import java.sql.JDBCType;
import javax.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

public final class GenericCodeDynamicSqlSupport {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.771+08:00", comments="Source Table: tblGenericCode")
    public static final GenericCode genericCode = new GenericCode();

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblGenericCode.ID")
    public static final SqlColumn<Integer> ID = genericCode.ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblGenericCode.CodeType")
    public static final SqlColumn<String> codeType = genericCode.codeType;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblGenericCode.CodeCat")
    public static final SqlColumn<String> codeCat = genericCode.codeCat;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblGenericCode.FilterCode")
    public static final SqlColumn<String> filterCode = genericCode.filterCode;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblGenericCode.Sequence")
    public static final SqlColumn<Integer> sequence = genericCode.sequence;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblGenericCode.CodeValue")
    public static final SqlColumn<String> codeValue = genericCode.codeValue;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblGenericCode.Description")
    public static final SqlColumn<String> description = genericCode.description;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblGenericCode.ActiveFlag")
    public static final SqlColumn<Integer> activeFlag = genericCode.activeFlag;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source field: tblGenericCode.CodeSubcat")
    public static final SqlColumn<String> codeSubcat = genericCode.codeSubcat;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.772+08:00", comments="Source Table: tblGenericCode")
    public static final class GenericCode extends AliasableSqlTable<GenericCode> {
        public final SqlColumn<Integer> ID = column("ID", JDBCType.INTEGER);

        public final SqlColumn<String> codeType = column("CodeType", JDBCType.VARCHAR);

        public final SqlColumn<String> codeCat = column("CodeCat", JDBCType.VARCHAR);

        public final SqlColumn<String> filterCode = column("FilterCode", JDBCType.VARCHAR);

        public final SqlColumn<Integer> sequence = column("Sequence", JDBCType.INTEGER);

        public final SqlColumn<String> codeValue = column("CodeValue", JDBCType.VARCHAR);

        public final SqlColumn<String> description = column("Description", JDBCType.VARCHAR);

        public final SqlColumn<Integer> activeFlag = column("ActiveFlag", JDBCType.INTEGER);

        public final SqlColumn<String> codeSubcat = column("CodeSubcat", JDBCType.VARCHAR);

        public GenericCode() {
            super("tblGenericCode", GenericCode::new);
        }
    }
}