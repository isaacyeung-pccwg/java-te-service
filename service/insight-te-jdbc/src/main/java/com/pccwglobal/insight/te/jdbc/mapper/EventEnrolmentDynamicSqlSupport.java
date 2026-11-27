package com.pccwglobal.insight.te.jdbc.mapper;

import java.sql.JDBCType;
import java.util.Date;
import javax.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

public final class EventEnrolmentDynamicSqlSupport {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblEMEventEnroll")
    public static final EventEnrolment eventEnrolment = new EventEnrolment();

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.ID")
    public static final SqlColumn<Integer> ID = eventEnrolment.ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.EventID")
    public static final SqlColumn<Integer> eventID = eventEnrolment.eventID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.RequesterLogin")
    public static final SqlColumn<String> requesterLogin = eventEnrolment.requesterLogin;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.Status")
    public static final SqlColumn<String> status = eventEnrolment.status;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.ReasonCode")
    public static final SqlColumn<String> reasonCode = eventEnrolment.reasonCode;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.ReasonOthers")
    public static final SqlColumn<String> reasonOthers = eventEnrolment.reasonOthers;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.Justification")
    public static final SqlColumn<String> justification = eventEnrolment.justification;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.Attend")
    public static final SqlColumn<Boolean> attend = eventEnrolment.attend;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.SubmittedDate")
    public static final SqlColumn<Date> submittedDate = eventEnrolment.submittedDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.AgreedTncID")
    public static final SqlColumn<Integer> agreedTncID = eventEnrolment.agreedTncID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.CreatedBy")
    public static final SqlColumn<String> createdBy = eventEnrolment.createdBy;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.CreatedDate")
    public static final SqlColumn<Date> createdDate = eventEnrolment.createdDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.UpdatedBy")
    public static final SqlColumn<String> updatedBy = eventEnrolment.updatedBy;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source field: tblEMEventEnroll.UpdatedDate")
    public static final SqlColumn<Date> updatedDate = eventEnrolment.updatedDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.776+08:00", comments="Source Table: tblEMEventEnroll")
    public static final class EventEnrolment extends AliasableSqlTable<EventEnrolment> {
        public final SqlColumn<Integer> ID = column("ID", JDBCType.INTEGER);

        public final SqlColumn<Integer> eventID = column("EventID", JDBCType.INTEGER);

        public final SqlColumn<String> requesterLogin = column("RequesterLogin", JDBCType.VARCHAR);

        public final SqlColumn<String> status = column("Status", JDBCType.VARCHAR);

        public final SqlColumn<String> reasonCode = column("ReasonCode", JDBCType.VARCHAR);

        public final SqlColumn<String> reasonOthers = column("ReasonOthers", JDBCType.VARCHAR);

        public final SqlColumn<String> justification = column("Justification", JDBCType.VARCHAR);

        public final SqlColumn<Boolean> attend = column("Attend", JDBCType.BIT);

        public final SqlColumn<Date> submittedDate = column("SubmittedDate", JDBCType.TIMESTAMP);

        public final SqlColumn<Integer> agreedTncID = column("AgreedTncID", JDBCType.INTEGER);

        public final SqlColumn<String> createdBy = column("CreatedBy", JDBCType.VARCHAR);

        public final SqlColumn<Date> createdDate = column("CreatedDate", JDBCType.TIMESTAMP);

        public final SqlColumn<String> updatedBy = column("UpdatedBy", JDBCType.VARCHAR);

        public final SqlColumn<Date> updatedDate = column("UpdatedDate", JDBCType.TIMESTAMP);

        public EventEnrolment() {
            super("tblEMEventEnroll", EventEnrolment::new);
        }
    }
}