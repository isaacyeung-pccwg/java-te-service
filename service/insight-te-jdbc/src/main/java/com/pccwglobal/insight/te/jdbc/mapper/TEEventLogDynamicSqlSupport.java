package com.pccwglobal.insight.te.jdbc.mapper;

import java.sql.JDBCType;
import java.util.Date;
import javax.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

public final class TEEventLogDynamicSqlSupport {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEEventLog")
    public static final TEEventLog TEEventLog = new TEEventLog();

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source field: tblTEEventLog.ID")
    public static final SqlColumn<Integer> ID = TEEventLog.ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.787+08:00", comments="Source field: tblTEEventLog.ReferenceID")
    public static final SqlColumn<Integer> referenceID = TEEventLog.referenceID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.787+08:00", comments="Source field: tblTEEventLog.LogDate")
    public static final SqlColumn<Date> logDate = TEEventLog.logDate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.787+08:00", comments="Source field: tblTEEventLog.LogUser")
    public static final SqlColumn<String> logUser = TEEventLog.logUser;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.787+08:00", comments="Source field: tblTEEventLog.DocType")
    public static final SqlColumn<String> docType = TEEventLog.docType;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.787+08:00", comments="Source field: tblTEEventLog.Action")
    public static final SqlColumn<String> action = TEEventLog.action;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.787+08:00", comments="Source field: tblTEEventLog.Attachment")
    public static final SqlColumn<String> attachment = TEEventLog.attachment;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.787+08:00", comments="Source field: tblTEEventLog.Filter1")
    public static final SqlColumn<String> filter1 = TEEventLog.filter1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.787+08:00", comments="Source field: tblTEEventLog.Hidden")
    public static final SqlColumn<Boolean> hidden = TEEventLog.hidden;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.787+08:00", comments="Source field: tblTEEventLog.OriginalFile")
    public static final SqlColumn<String> originalFile = TEEventLog.originalFile;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.787+08:00", comments="Source field: tblTEEventLog.Description")
    public static final SqlColumn<String> description = TEEventLog.description;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.786+08:00", comments="Source Table: tblTEEventLog")
    public static final class TEEventLog extends AliasableSqlTable<TEEventLog> {
        public final SqlColumn<Integer> ID = column("ID", JDBCType.INTEGER);

        public final SqlColumn<Integer> referenceID = column("ReferenceID", JDBCType.INTEGER);

        public final SqlColumn<Date> logDate = column("LogDate", JDBCType.TIMESTAMP);

        public final SqlColumn<String> logUser = column("LogUser", JDBCType.VARCHAR);

        public final SqlColumn<String> docType = column("DocType", JDBCType.VARCHAR);

        public final SqlColumn<String> action = column("Action", JDBCType.VARCHAR);

        public final SqlColumn<String> attachment = column("Attachment", JDBCType.VARCHAR);

        public final SqlColumn<String> filter1 = column("Filter1", JDBCType.VARCHAR);

        public final SqlColumn<Boolean> hidden = column("Hidden", JDBCType.BIT);

        public final SqlColumn<String> originalFile = column("OriginalFile", JDBCType.VARCHAR);

        public final SqlColumn<String> description = column("Description", JDBCType.LONGVARCHAR);

        public TEEventLog() {
            super("tblTEEventLog", TEEventLog::new);
        }
    }
}