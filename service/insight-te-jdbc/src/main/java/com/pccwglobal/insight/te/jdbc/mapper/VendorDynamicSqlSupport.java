package com.pccwglobal.insight.te.jdbc.mapper;

import java.sql.JDBCType;
import java.util.Date;
import javax.annotation.Generated;
import org.mybatis.dynamic.sql.AliasableSqlTable;
import org.mybatis.dynamic.sql.SqlColumn;

public final class VendorDynamicSqlSupport {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source Table: tblVendor")
    public static final Vendor vendor = new Vendor();

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.ID")
    public static final SqlColumn<Integer> ID = vendor.ID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.ACCode")
    public static final SqlColumn<String> ACCode = vendor.ACCode;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.EpicorCode")
    public static final SqlColumn<String> epicorCode = vendor.epicorCode;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.AccrualCode")
    public static final SqlColumn<String> accrualCode = vendor.accrualCode;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.CoName")
    public static final SqlColumn<String> coName = vendor.coName;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.Co_CityID")
    public static final SqlColumn<Integer> co_CityID = vendor.co_CityID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.Co_CountryID")
    public static final SqlColumn<String> co_CountryID = vendor.co_CountryID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.Tel")
    public static final SqlColumn<String> tel = vendor.tel;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.Fax")
    public static final SqlColumn<String> fax = vendor.fax;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.Attn")
    public static final SqlColumn<String> attn = vendor.attn;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.Email")
    public static final SqlColumn<String> email = vendor.email;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.Type")
    public static final SqlColumn<String> type = vendor.type;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.LastUpdatedBy")
    public static final SqlColumn<String> lastUpdatedBy = vendor.lastUpdatedBy;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.LastModifiedOn")
    public static final SqlColumn<Date> lastModifiedOn = vendor.lastModifiedOn;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.vendor_status")
    public static final SqlColumn<String> vendor_status = vendor.vendor_status;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.vendor_type")
    public static final SqlColumn<String> vendor_type = vendor.vendor_type;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.Verifier")
    public static final SqlColumn<String> verifier = vendor.verifier;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.GroupID")
    public static final SqlColumn<Integer> groupID = vendor.groupID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.CR_filtered")
    public static final SqlColumn<Integer> CR_filtered = vendor.CR_filtered;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.PaymentGroup")
    public static final SqlColumn<Integer> paymentGroup = vendor.paymentGroup;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.GroupPayer")
    public static final SqlColumn<Integer> groupPayer = vendor.groupPayer;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.Co_Address1")
    public static final SqlColumn<String> co_Address1 = vendor.co_Address1;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.Co_Address2")
    public static final SqlColumn<String> co_Address2 = vendor.co_Address2;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.Co_Address3")
    public static final SqlColumn<String> co_Address3 = vendor.co_Address3;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.Address")
    public static final SqlColumn<String> address = vendor.address;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source field: tblVendor.VIMID")
    public static final SqlColumn<byte[]> VIMID = vendor.VIMID;

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source Table: tblVendor")
    public static final class Vendor extends AliasableSqlTable<Vendor> {
        public final SqlColumn<Integer> ID = column("ID", JDBCType.INTEGER);

        public final SqlColumn<String> ACCode = column("ACCode", JDBCType.VARCHAR);

        public final SqlColumn<String> epicorCode = column("EpicorCode", JDBCType.VARCHAR);

        public final SqlColumn<String> accrualCode = column("AccrualCode", JDBCType.VARCHAR);

        public final SqlColumn<String> coName = column("CoName", JDBCType.VARCHAR);

        public final SqlColumn<Integer> co_CityID = column("Co_CityID", JDBCType.INTEGER);

        public final SqlColumn<String> co_CountryID = column("Co_CountryID", JDBCType.CHAR);

        public final SqlColumn<String> tel = column("Tel", JDBCType.VARCHAR);

        public final SqlColumn<String> fax = column("Fax", JDBCType.VARCHAR);

        public final SqlColumn<String> attn = column("Attn", JDBCType.VARCHAR);

        public final SqlColumn<String> email = column("Email", JDBCType.VARCHAR);

        public final SqlColumn<String> type = column("Type", JDBCType.VARCHAR);

        public final SqlColumn<String> lastUpdatedBy = column("LastUpdatedBy", JDBCType.VARCHAR);

        public final SqlColumn<Date> lastModifiedOn = column("LastModifiedOn", JDBCType.TIMESTAMP);

        public final SqlColumn<String> vendor_status = column("vendor_status", JDBCType.VARCHAR);

        public final SqlColumn<String> vendor_type = column("vendor_type", JDBCType.VARCHAR);

        public final SqlColumn<String> verifier = column("Verifier", JDBCType.VARCHAR);

        public final SqlColumn<Integer> groupID = column("GroupID", JDBCType.INTEGER);

        public final SqlColumn<Integer> CR_filtered = column("CR_filtered", JDBCType.INTEGER);

        public final SqlColumn<Integer> paymentGroup = column("PaymentGroup", JDBCType.INTEGER);

        public final SqlColumn<Integer> groupPayer = column("GroupPayer", JDBCType.INTEGER);

        public final SqlColumn<String> co_Address1 = column("Co_Address1", JDBCType.LONGVARCHAR);

        public final SqlColumn<String> co_Address2 = column("Co_Address2", JDBCType.LONGVARCHAR);

        public final SqlColumn<String> co_Address3 = column("Co_Address3", JDBCType.LONGVARCHAR);

        public final SqlColumn<String> address = column("Address", JDBCType.LONGVARCHAR);

        public final SqlColumn<byte[]> VIMID = column("VIMID", JDBCType.BINARY);

        public Vendor() {
            super("tblVendor", Vendor::new);
        }
    }
}