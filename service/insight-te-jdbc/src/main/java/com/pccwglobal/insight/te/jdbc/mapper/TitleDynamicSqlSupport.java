package com.pccwglobal.insight.te.jdbc.mapper;

import java.sql.JDBCType;
import javax.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

public final class TitleDynamicSqlSupport {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblTitle")
    public static final Title title = new Title();

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source field: tblTitle.ID")
    public static final SqlColumn<String> ID = title.ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source field: tblTitle.TitleName")
    public static final SqlColumn<String> titleName = title.titleName;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.77+08:00", comments="Source Table: tblTitle")
    public static final class Title extends AliasableSqlTable<Title> {
        public final SqlColumn<String> ID = column("ID", JDBCType.CHAR);

        public final SqlColumn<String> titleName = column("TitleName", JDBCType.CHAR);

        public Title() {
            super("tblTitle", Title::new);
        }
    }
}