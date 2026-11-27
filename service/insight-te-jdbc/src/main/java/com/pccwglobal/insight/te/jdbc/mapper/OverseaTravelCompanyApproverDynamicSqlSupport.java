package com.pccwglobal.insight.te.jdbc.mapper;

import java.sql.JDBCType;
import javax.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

public final class OverseaTravelCompanyApproverDynamicSqlSupport {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.749+08:00", comments="Source Table: tblOT_CompAppr")
    public static final OverseaTravelCompanyApprover overseaTravelCompanyApprover = new OverseaTravelCompanyApprover();

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.749+08:00", comments="Source field: tblOT_CompAppr.OTApprover")
    public static final SqlColumn<String> OTApprover = overseaTravelCompanyApprover.OTApprover;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.749+08:00", comments="Source field: tblOT_CompAppr.GroupID")
    public static final SqlColumn<String> groupID = overseaTravelCompanyApprover.groupID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.749+08:00", comments="Source Table: tblOT_CompAppr")
    public static final class OverseaTravelCompanyApprover extends AliasableSqlTable<OverseaTravelCompanyApprover> {
        public final SqlColumn<String> OTApprover = column("OTApprover", JDBCType.VARCHAR);

        public final SqlColumn<String> groupID = column("GroupID", JDBCType.VARCHAR);

        public OverseaTravelCompanyApprover() {
            super("tblOT_CompAppr", OverseaTravelCompanyApprover::new);
        }
    }
}