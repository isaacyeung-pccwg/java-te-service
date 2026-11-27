package com.pccwglobal.insight.te.jdbc.mapper;

import java.sql.JDBCType;
import java.util.Date;
import javax.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

public final class EventManagementEventDynamicSqlSupport {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    public static final EventManagementEvent eventManagementEvent = new EventManagementEvent();

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.ID")
    public static final SqlColumn<Integer> ID = eventManagementEvent.ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.Name")
    public static final SqlColumn<String> name = eventManagementEvent.name;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.Type")
    public static final SqlColumn<String> type = eventManagementEvent.type;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.Status")
    public static final SqlColumn<String> status = eventManagementEvent.status;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.CountryID")
    public static final SqlColumn<String> countryID = eventManagementEvent.countryID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.City")
    public static final SqlColumn<String> city = eventManagementEvent.city;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.Address")
    public static final SqlColumn<String> address = eventManagementEvent.address;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.ShortDesc")
    public static final SqlColumn<String> shortDesc = eventManagementEvent.shortDesc;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.StartDate")
    public static final SqlColumn<Date> startDate = eventManagementEvent.startDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.EndDate")
    public static final SqlColumn<Date> endDate = eventManagementEvent.endDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.PublishedDate")
    public static final SqlColumn<Date> publishedDate = eventManagementEvent.publishedDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.EnrollDeadlineDate")
    public static final SqlColumn<Date> enrollDeadlineDate = eventManagementEvent.enrollDeadlineDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.URL")
    public static final SqlColumn<String> URL = eventManagementEvent.URL;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.RequireCEOAppr")
    public static final SqlColumn<Boolean> requireCEOAppr = eventManagementEvent.requireCEOAppr;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.RequireEventAppr")
    public static final SqlColumn<Boolean> requireEventAppr = eventManagementEvent.requireEventAppr;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.SMTApprDeadlineDate")
    public static final SqlColumn<Date> SMTApprDeadlineDate = eventManagementEvent.SMTApprDeadlineDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.EnableEnroll")
    public static final SqlColumn<Boolean> enableEnroll = eventManagementEvent.enableEnroll;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.Category")
    public static final SqlColumn<String> category = eventManagementEvent.category;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.IsInternal")
    public static final SqlColumn<Boolean> isInternal = eventManagementEvent.isInternal;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.CreatedBy")
    public static final SqlColumn<String> createdBy = eventManagementEvent.createdBy;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.CreatedDate")
    public static final SqlColumn<Date> createdDate = eventManagementEvent.createdDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.UpdatedBy")
    public static final SqlColumn<String> updatedBy = eventManagementEvent.updatedBy;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.UpdatedDate")
    public static final SqlColumn<Date> updatedDate = eventManagementEvent.updatedDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source field: tblEMEvent.DetailedDesc")
    public static final SqlColumn<String> detailedDesc = eventManagementEvent.detailedDesc;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.774+08:00", comments="Source Table: tblEMEvent")
    public static final class EventManagementEvent extends AliasableSqlTable<EventManagementEvent> {
        public final SqlColumn<Integer> ID = column("ID", JDBCType.INTEGER);

        public final SqlColumn<String> name = column("Name", JDBCType.VARCHAR);

        public final SqlColumn<String> type = column("Type", JDBCType.VARCHAR);

        public final SqlColumn<String> status = column("Status", JDBCType.VARCHAR);

        public final SqlColumn<String> countryID = column("CountryID", JDBCType.VARCHAR);

        public final SqlColumn<String> city = column("City", JDBCType.VARCHAR);

        public final SqlColumn<String> address = column("Address", JDBCType.VARCHAR);

        public final SqlColumn<String> shortDesc = column("ShortDesc", JDBCType.VARCHAR);

        public final SqlColumn<Date> startDate = column("StartDate", JDBCType.TIMESTAMP);

        public final SqlColumn<Date> endDate = column("EndDate", JDBCType.TIMESTAMP);

        public final SqlColumn<Date> publishedDate = column("PublishedDate", JDBCType.TIMESTAMP);

        public final SqlColumn<Date> enrollDeadlineDate = column("EnrollDeadlineDate", JDBCType.TIMESTAMP);

        public final SqlColumn<String> URL = column("URL", JDBCType.VARCHAR);

        public final SqlColumn<Boolean> requireCEOAppr = column("RequireCEOAppr", JDBCType.BIT);

        public final SqlColumn<Boolean> requireEventAppr = column("RequireEventAppr", JDBCType.BIT);

        public final SqlColumn<Date> SMTApprDeadlineDate = column("SMTApprDeadlineDate", JDBCType.TIMESTAMP);

        public final SqlColumn<Boolean> enableEnroll = column("EnableEnroll", JDBCType.BIT);

        public final SqlColumn<String> category = column("Category", JDBCType.VARCHAR);

        public final SqlColumn<Boolean> isInternal = column("IsInternal", JDBCType.BIT);

        public final SqlColumn<String> createdBy = column("CreatedBy", JDBCType.VARCHAR);

        public final SqlColumn<Date> createdDate = column("CreatedDate", JDBCType.TIMESTAMP);

        public final SqlColumn<String> updatedBy = column("UpdatedBy", JDBCType.VARCHAR);

        public final SqlColumn<Date> updatedDate = column("UpdatedDate", JDBCType.TIMESTAMP);

        public final SqlColumn<String> detailedDesc = column("DetailedDesc", JDBCType.LONGVARCHAR);

        public EventManagementEvent() {
            super("tblEMEvent", EventManagementEvent::new);
        }
    }
}