package com.pccwglobal.insight.te.jdbc.mapper;

import java.math.BigDecimal;
import java.sql.JDBCType;
import java.util.Date;
import javax.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

public final class ExchangeDynamicSqlSupport {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source Table: tblExchange")
    public static final Exchange exchange = new Exchange();

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source field: tblExchange.ID")
    public static final SqlColumn<Integer> ID = exchange.ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source field: tblExchange.CurrencyFrom")
    public static final SqlColumn<String> currencyFrom = exchange.currencyFrom;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.746+08:00", comments="Source field: tblExchange.CurrencyTo")
    public static final SqlColumn<String> currencyTo = exchange.currencyTo;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.746+08:00", comments="Source field: tblExchange.Period")
    public static final SqlColumn<Date> period = exchange.period;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.746+08:00", comments="Source field: tblExchange.Rate")
    public static final SqlColumn<BigDecimal> rate = exchange.rate;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.746+08:00", comments="Source field: tblExchange.LastUpdatedBy")
    public static final SqlColumn<String> lastUpdatedBy = exchange.lastUpdatedBy;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.746+08:00", comments="Source field: tblExchange.LastModifiedOn")
    public static final SqlColumn<Date> lastModifiedOn = exchange.lastModifiedOn;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.744+08:00", comments="Source Table: tblExchange")
    public static final class Exchange extends AliasableSqlTable<Exchange> {
        public final SqlColumn<Integer> ID = column("ID", JDBCType.INTEGER);

        public final SqlColumn<String> currencyFrom = column("CurrencyFrom", JDBCType.CHAR);

        public final SqlColumn<String> currencyTo = column("CurrencyTo", JDBCType.CHAR);

        public final SqlColumn<Date> period = column("Period", JDBCType.TIMESTAMP);

        public final SqlColumn<BigDecimal> rate = column("Rate", JDBCType.DECIMAL);

        public final SqlColumn<String> lastUpdatedBy = column("LastUpdatedBy", JDBCType.VARCHAR);

        public final SqlColumn<Date> lastModifiedOn = column("LastModifiedOn", JDBCType.TIMESTAMP);

        public Exchange() {
            super("tblExchange", Exchange::new);
        }
    }
}