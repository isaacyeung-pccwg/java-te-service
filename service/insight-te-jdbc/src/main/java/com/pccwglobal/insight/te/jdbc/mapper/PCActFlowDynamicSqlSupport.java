package com.pccwglobal.insight.te.jdbc.mapper;

import java.math.BigDecimal;
import java.sql.JDBCType;
import javax.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

public final class PCActFlowDynamicSqlSupport {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    public static final PCActFlow PCActFlow = new PCActFlow();

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.ID")
    public static final SqlColumn<Integer> ID = PCActFlow.ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.LevelInd")
    public static final SqlColumn<String> levelInd = PCActFlow.levelInd;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.ReferenceID")
    public static final SqlColumn<Integer> referenceID = PCActFlow.referenceID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.Sequence")
    public static final SqlColumn<Integer> sequence = PCActFlow.sequence;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.Role")
    public static final SqlColumn<String> role = PCActFlow.role;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.ActionUser")
    public static final SqlColumn<String> actionUser = PCActFlow.actionUser;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.StatusName")
    public static final SqlColumn<String> statusName = PCActFlow.statusName;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.Amount1")
    public static final SqlColumn<BigDecimal> amount1 = PCActFlow.amount1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.Amount2")
    public static final SqlColumn<BigDecimal> amount2 = PCActFlow.amount2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source field: tblPCActFlow.Filter1")
    public static final SqlColumn<String> filter1 = PCActFlow.filter1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    public static final class PCActFlow extends AliasableSqlTable<PCActFlow> {
        public final SqlColumn<Integer> ID = column("ID", JDBCType.INTEGER);

        public final SqlColumn<String> levelInd = column("LevelInd", JDBCType.VARCHAR);

        public final SqlColumn<Integer> referenceID = column("ReferenceID", JDBCType.INTEGER);

        public final SqlColumn<Integer> sequence = column("Sequence", JDBCType.INTEGER);

        public final SqlColumn<String> role = column("Role", JDBCType.VARCHAR);

        public final SqlColumn<String> actionUser = column("ActionUser", JDBCType.VARCHAR);

        public final SqlColumn<String> statusName = column("StatusName", JDBCType.VARCHAR);

        public final SqlColumn<BigDecimal> amount1 = column("Amount1", JDBCType.DECIMAL);

        public final SqlColumn<BigDecimal> amount2 = column("Amount2", JDBCType.DECIMAL);

        public final SqlColumn<String> filter1 = column("Filter1", JDBCType.VARCHAR);

        public PCActFlow() {
            super("tblPCActFlow", PCActFlow::new);
        }
    }
}