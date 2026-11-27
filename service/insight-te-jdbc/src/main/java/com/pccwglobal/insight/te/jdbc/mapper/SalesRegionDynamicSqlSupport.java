package com.pccwglobal.insight.te.jdbc.mapper;

import java.sql.JDBCType;
import javax.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

public final class SalesRegionDynamicSqlSupport {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source Table: tblSalesRegion")
    public static final SalesRegion salesRegion = new SalesRegion();

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source field: tblSalesRegion.ID")
    public static final SqlColumn<String> ID = salesRegion.ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source field: tblSalesRegion.Description")
    public static final SqlColumn<String> description = salesRegion.description;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source field: tblSalesRegion.OrderID")
    public static final SqlColumn<Integer> orderID = salesRegion.orderID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source field: tblSalesRegion.ServiceID")
    public static final SqlColumn<Integer> serviceID = salesRegion.serviceID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source Table: tblSalesRegion")
    public static final class SalesRegion extends AliasableSqlTable<SalesRegion> {
        public final SqlColumn<String> ID = column("ID", JDBCType.VARCHAR);

        public final SqlColumn<String> description = column("Description", JDBCType.VARCHAR);

        public final SqlColumn<Integer> orderID = column("OrderID", JDBCType.INTEGER);

        public final SqlColumn<Integer> serviceID = column("ServiceID", JDBCType.INTEGER);

        public SalesRegion() {
            super("tblSalesRegion", SalesRegion::new);
        }
    }
}