package com.pccwglobal.insight.te.jdbc.mapper;

import java.sql.JDBCType;
import java.util.Date;
import javax.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

public final class TEJustificationDynamicSqlSupport {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source Table: tblTEJustification")
    public static final TEJustification TEJustification = new TEJustification();

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source field: tblTEJustification.ID")
    public static final SqlColumn<Integer> ID = TEJustification.ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEJustification.TEID")
    public static final SqlColumn<Integer> TEID = TEJustification.TEID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEJustification.Type")
    public static final SqlColumn<String> type = TEJustification.type;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEJustification.CreateBy")
    public static final SqlColumn<String> createBy = TEJustification.createBy;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEJustification.CreateDate")
    public static final SqlColumn<Date> createDate = TEJustification.createDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEJustification.UpdateBy")
    public static final SqlColumn<String> updateBy = TEJustification.updateBy;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEJustification.UpdateDate")
    public static final SqlColumn<Date> updateDate = TEJustification.updateDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEJustification.Justification")
    public static final SqlColumn<String> justification = TEJustification.justification;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source Table: tblTEJustification")
    public static final class TEJustification extends AliasableSqlTable<TEJustification> {
        public final SqlColumn<Integer> ID = column("ID", JDBCType.INTEGER);

        public final SqlColumn<Integer> TEID = column("TEID", JDBCType.INTEGER);

        public final SqlColumn<String> type = column("Type", JDBCType.VARCHAR);

        public final SqlColumn<String> createBy = column("CreateBy", JDBCType.VARCHAR);

        public final SqlColumn<Date> createDate = column("CreateDate", JDBCType.TIMESTAMP);

        public final SqlColumn<String> updateBy = column("UpdateBy", JDBCType.VARCHAR);

        public final SqlColumn<Date> updateDate = column("UpdateDate", JDBCType.TIMESTAMP);

        public final SqlColumn<String> justification = column("Justification", JDBCType.LONGVARCHAR);

        public TEJustification() {
            super("tblTEJustification", TEJustification::new);
        }
    }
}