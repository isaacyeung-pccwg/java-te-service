package com.pccwglobal.insight.te.jdbc.mapper;

import java.sql.JDBCType;
import javax.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;
import java.util.Date;
import java.time.LocalDateTime;

public final class TYKTokenSessionDynamicSqlSupport {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source Table: tblTYKTokenSession")
    public static final TYKTokenSession tokenSession = new TYKTokenSession();

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source field: tblTYKTokenSession.ID")
    public static final SqlColumn<Integer> ID = tokenSession.ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source field: tblTYKTokenSession.USERNAME")
    public static final SqlColumn<String> username = tokenSession.username;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source field: tblTYKTokenSession.TYK_TOKEN")
    public static final SqlColumn<String> token = tokenSession.token;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source field: tblTYKTokenSession.EXPIRY_TIME")
    public static final SqlColumn<LocalDateTime> expiryTime = tokenSession.expiryTime;


    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.734+08:00", comments="Source Table: tblTYKTokenSession")
    public static final class TYKTokenSession extends AliasableSqlTable<TYKTokenSession> {
        public final SqlColumn<Integer> ID = column("ID", JDBCType.INTEGER);

        public final SqlColumn<String> username = column("USERNAME", JDBCType.VARCHAR);

        public final SqlColumn<String> token = column("TYK_TOKEN", JDBCType.VARCHAR);

        public final SqlColumn<LocalDateTime> expiryTime = column("EXPIRY_TIME", JDBCType.TIMESTAMP);

        public TYKTokenSession() {
            super("tblTYKTokenSession", TYKTokenSession::new);
        }
    }
}