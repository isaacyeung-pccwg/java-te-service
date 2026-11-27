package com.pccwglobal.insight.te.jdbc.mapper;

import java.sql.JDBCType;
import java.util.Date;
import javax.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

public final class JoinEventDynamicSqlSupport {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source Table: tblTEJoinEvent")
    public static final JoinEvent joinEvent = new JoinEvent();

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.ID")
    public static final SqlColumn<Integer> ID = joinEvent.ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.TEID")
    public static final SqlColumn<Integer> TEID = joinEvent.TEID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.TravelPlan")
    public static final SqlColumn<Integer> travelPlan = joinEvent.travelPlan;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.EventID")
    public static final SqlColumn<Integer> eventID = joinEvent.eventID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.EventName")
    public static final SqlColumn<String> eventName = joinEvent.eventName;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.JoinReasonCode")
    public static final SqlColumn<String> joinReasonCode = joinEvent.joinReasonCode;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.CreateBy")
    public static final SqlColumn<String> createBy = joinEvent.createBy;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source field: tblTEJoinEvent.CreateDate")
    public static final SqlColumn<Date> createDate = joinEvent.createDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblTEJoinEvent.UpdateBy")
    public static final SqlColumn<String> updateBy = joinEvent.updateBy;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblTEJoinEvent.UpdateDate")
    public static final SqlColumn<Date> updateDate = joinEvent.updateDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblTEJoinEvent.JoinReasonText")
    public static final SqlColumn<String> joinReasonText = joinEvent.joinReasonText;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.775+08:00", comments="Source Table: tblTEJoinEvent")
    public static final class JoinEvent extends AliasableSqlTable<JoinEvent> {
        public final SqlColumn<Integer> ID = column("ID", JDBCType.INTEGER);

        public final SqlColumn<Integer> TEID = column("TEID", JDBCType.INTEGER);

        public final SqlColumn<Integer> travelPlan = column("TravelPlan", JDBCType.INTEGER);

        public final SqlColumn<Integer> eventID = column("EventID", JDBCType.INTEGER);

        public final SqlColumn<String> eventName = column("EventName", JDBCType.VARCHAR);

        public final SqlColumn<String> joinReasonCode = column("JoinReasonCode", JDBCType.VARCHAR);

        public final SqlColumn<String> createBy = column("CreateBy", JDBCType.VARCHAR);

        public final SqlColumn<Date> createDate = column("CreateDate", JDBCType.TIMESTAMP);

        public final SqlColumn<String> updateBy = column("UpdateBy", JDBCType.VARCHAR);

        public final SqlColumn<Date> updateDate = column("UpdateDate", JDBCType.TIMESTAMP);

        public final SqlColumn<String> joinReasonText = column("JoinReasonText", JDBCType.LONGVARCHAR);

        public JoinEvent() {
            super("tblTEJoinEvent", JoinEvent::new);
        }
    }
}