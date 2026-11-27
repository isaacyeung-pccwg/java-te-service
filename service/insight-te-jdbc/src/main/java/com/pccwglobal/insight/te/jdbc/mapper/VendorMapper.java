package com.pccwglobal.insight.te.jdbc.mapper;

import static com.pccwglobal.insight.te.jdbc.mapper.VendorDynamicSqlSupport.*;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;

import com.pccwglobal.insight.te.jdbc.mapper.Vendor;
import java.util.List;
import java.util.Optional;
import javax.annotation.Generated;
import org.apache.ibatis.annotations.InsertProvider;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.SelectKey;
import org.apache.ibatis.annotations.SelectProvider;
import org.apache.ibatis.type.JdbcType;
import org.mybatis.dynamic.sql.BasicColumn;
import org.mybatis.dynamic.sql.delete.DeleteDSLCompleter;
import org.mybatis.dynamic.sql.insert.render.InsertStatementProvider;
import org.mybatis.dynamic.sql.select.CountDSLCompleter;
import org.mybatis.dynamic.sql.select.SelectDSLCompleter;
import org.mybatis.dynamic.sql.select.render.SelectStatementProvider;
import org.mybatis.dynamic.sql.update.UpdateDSL;
import org.mybatis.dynamic.sql.update.UpdateDSLCompleter;
import org.mybatis.dynamic.sql.update.UpdateModel;
import org.mybatis.dynamic.sql.util.SqlProviderAdapter;
import org.mybatis.dynamic.sql.util.mybatis3.CommonCountMapper;
import org.mybatis.dynamic.sql.util.mybatis3.CommonDeleteMapper;
import org.mybatis.dynamic.sql.util.mybatis3.CommonUpdateMapper;
import org.mybatis.dynamic.sql.util.mybatis3.MyBatis3Utils;

@Mapper
public interface VendorMapper extends CommonCountMapper, CommonDeleteMapper, CommonUpdateMapper {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblVendor")
    BasicColumn[] selectList = BasicColumn.columnList(ID, ACCode, epicorCode, accrualCode, coName, co_CityID, co_CountryID, tel, fax, attn, email, type, lastUpdatedBy, lastModifiedOn, vendor_status, vendor_type, verifier, groupID, CR_filtered, paymentGroup, groupPayer, co_Address1, co_Address2, co_Address3, address, VIMID);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source Table: tblVendor")
    @InsertProvider(type=SqlProviderAdapter.class, method="insert")
    @SelectKey(statement="SELECT LAST_INSERT_ID()", keyProperty="row.ID", before=false, resultType=Integer.class)
    int insert(InsertStatementProvider<Vendor> insertStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.782+08:00", comments="Source Table: tblVendor")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @Results(id="VendorResult", value = {
        @Result(column="ID", property="ID", jdbcType=JdbcType.INTEGER, id=true),
        @Result(column="ACCode", property="ACCode", jdbcType=JdbcType.VARCHAR),
        @Result(column="EpicorCode", property="epicorCode", jdbcType=JdbcType.VARCHAR),
        @Result(column="AccrualCode", property="accrualCode", jdbcType=JdbcType.VARCHAR),
        @Result(column="CoName", property="coName", jdbcType=JdbcType.VARCHAR),
        @Result(column="Co_CityID", property="co_CityID", jdbcType=JdbcType.INTEGER),
        @Result(column="Co_CountryID", property="co_CountryID", jdbcType=JdbcType.CHAR),
        @Result(column="Tel", property="tel", jdbcType=JdbcType.VARCHAR),
        @Result(column="Fax", property="fax", jdbcType=JdbcType.VARCHAR),
        @Result(column="Attn", property="attn", jdbcType=JdbcType.VARCHAR),
        @Result(column="Email", property="email", jdbcType=JdbcType.VARCHAR),
        @Result(column="Type", property="type", jdbcType=JdbcType.VARCHAR),
        @Result(column="LastUpdatedBy", property="lastUpdatedBy", jdbcType=JdbcType.VARCHAR),
        @Result(column="LastModifiedOn", property="lastModifiedOn", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="vendor_status", property="vendor_status", jdbcType=JdbcType.VARCHAR),
        @Result(column="vendor_type", property="vendor_type", jdbcType=JdbcType.VARCHAR),
        @Result(column="Verifier", property="verifier", jdbcType=JdbcType.VARCHAR),
        @Result(column="GroupID", property="groupID", jdbcType=JdbcType.INTEGER),
        @Result(column="CR_filtered", property="CR_filtered", jdbcType=JdbcType.INTEGER),
        @Result(column="PaymentGroup", property="paymentGroup", jdbcType=JdbcType.INTEGER),
        @Result(column="GroupPayer", property="groupPayer", jdbcType=JdbcType.INTEGER),
        @Result(column="Co_Address1", property="co_Address1", jdbcType=JdbcType.LONGVARCHAR),
        @Result(column="Co_Address2", property="co_Address2", jdbcType=JdbcType.LONGVARCHAR),
        @Result(column="Co_Address3", property="co_Address3", jdbcType=JdbcType.LONGVARCHAR),
        @Result(column="Address", property="address", jdbcType=JdbcType.LONGVARCHAR),
        @Result(column="VIMID", property="VIMID", jdbcType=JdbcType.BINARY)
    })
    List<Vendor> selectMany(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblVendor")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @ResultMap("VendorResult")
    Optional<Vendor> selectOne(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblVendor")
    default long count(CountDSLCompleter completer) {
        return MyBatis3Utils.countFrom(this::count, vendor, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblVendor")
    default int delete(DeleteDSLCompleter completer) {
        return MyBatis3Utils.deleteFrom(this::delete, vendor, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblVendor")
    default int deleteByPrimaryKey(Integer ID_) {
        return delete(c -> 
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblVendor")
    default int insert(Vendor row) {
        return MyBatis3Utils.insert(this::insert, row, vendor, c ->
            c.map(ACCode).toProperty("ACCode")
            .map(epicorCode).toProperty("epicorCode")
            .map(accrualCode).toProperty("accrualCode")
            .map(coName).toProperty("coName")
            .map(co_CityID).toProperty("co_CityID")
            .map(co_CountryID).toProperty("co_CountryID")
            .map(tel).toProperty("tel")
            .map(fax).toProperty("fax")
            .map(attn).toProperty("attn")
            .map(email).toProperty("email")
            .map(type).toProperty("type")
            .map(lastUpdatedBy).toProperty("lastUpdatedBy")
            .map(lastModifiedOn).toProperty("lastModifiedOn")
            .map(vendor_status).toProperty("vendor_status")
            .map(vendor_type).toProperty("vendor_type")
            .map(verifier).toProperty("verifier")
            .map(groupID).toProperty("groupID")
            .map(CR_filtered).toProperty("CR_filtered")
            .map(paymentGroup).toProperty("paymentGroup")
            .map(groupPayer).toProperty("groupPayer")
            .map(co_Address1).toProperty("co_Address1")
            .map(co_Address2).toProperty("co_Address2")
            .map(co_Address3).toProperty("co_Address3")
            .map(address).toProperty("address")
            .map(VIMID).toProperty("VIMID")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblVendor")
    default int insertSelective(Vendor row) {
        return MyBatis3Utils.insert(this::insert, row, vendor, c ->
            c.map(ACCode).toPropertyWhenPresent("ACCode", row::getACCode)
            .map(epicorCode).toPropertyWhenPresent("epicorCode", row::getEpicorCode)
            .map(accrualCode).toPropertyWhenPresent("accrualCode", row::getAccrualCode)
            .map(coName).toPropertyWhenPresent("coName", row::getCoName)
            .map(co_CityID).toPropertyWhenPresent("co_CityID", row::getCo_CityID)
            .map(co_CountryID).toPropertyWhenPresent("co_CountryID", row::getCo_CountryID)
            .map(tel).toPropertyWhenPresent("tel", row::getTel)
            .map(fax).toPropertyWhenPresent("fax", row::getFax)
            .map(attn).toPropertyWhenPresent("attn", row::getAttn)
            .map(email).toPropertyWhenPresent("email", row::getEmail)
            .map(type).toPropertyWhenPresent("type", row::getType)
            .map(lastUpdatedBy).toPropertyWhenPresent("lastUpdatedBy", row::getLastUpdatedBy)
            .map(lastModifiedOn).toPropertyWhenPresent("lastModifiedOn", row::getLastModifiedOn)
            .map(vendor_status).toPropertyWhenPresent("vendor_status", row::getVendor_status)
            .map(vendor_type).toPropertyWhenPresent("vendor_type", row::getVendor_type)
            .map(verifier).toPropertyWhenPresent("verifier", row::getVerifier)
            .map(groupID).toPropertyWhenPresent("groupID", row::getGroupID)
            .map(CR_filtered).toPropertyWhenPresent("CR_filtered", row::getCR_filtered)
            .map(paymentGroup).toPropertyWhenPresent("paymentGroup", row::getPaymentGroup)
            .map(groupPayer).toPropertyWhenPresent("groupPayer", row::getGroupPayer)
            .map(co_Address1).toPropertyWhenPresent("co_Address1", row::getCo_Address1)
            .map(co_Address2).toPropertyWhenPresent("co_Address2", row::getCo_Address2)
            .map(co_Address3).toPropertyWhenPresent("co_Address3", row::getCo_Address3)
            .map(address).toPropertyWhenPresent("address", row::getAddress)
            .map(VIMID).toPropertyWhenPresent("VIMID", row::getVIMID)
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblVendor")
    default Optional<Vendor> selectOne(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectOne(this::selectOne, selectList, vendor, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblVendor")
    default List<Vendor> select(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectList(this::selectMany, selectList, vendor, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblVendor")
    default List<Vendor> selectDistinct(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectDistinct(this::selectMany, selectList, vendor, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblVendor")
    default Optional<Vendor> selectByPrimaryKey(Integer ID_) {
        return selectOne(c ->
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblVendor")
    default int update(UpdateDSLCompleter completer) {
        return MyBatis3Utils.update(this::update, vendor, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblVendor")
    static UpdateDSL<UpdateModel> updateAllColumns(Vendor row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(ACCode).equalTo(row::getACCode)
                .set(epicorCode).equalTo(row::getEpicorCode)
                .set(accrualCode).equalTo(row::getAccrualCode)
                .set(coName).equalTo(row::getCoName)
                .set(co_CityID).equalTo(row::getCo_CityID)
                .set(co_CountryID).equalTo(row::getCo_CountryID)
                .set(tel).equalTo(row::getTel)
                .set(fax).equalTo(row::getFax)
                .set(attn).equalTo(row::getAttn)
                .set(email).equalTo(row::getEmail)
                .set(type).equalTo(row::getType)
                .set(lastUpdatedBy).equalTo(row::getLastUpdatedBy)
                .set(lastModifiedOn).equalTo(row::getLastModifiedOn)
                .set(vendor_status).equalTo(row::getVendor_status)
                .set(vendor_type).equalTo(row::getVendor_type)
                .set(verifier).equalTo(row::getVerifier)
                .set(groupID).equalTo(row::getGroupID)
                .set(CR_filtered).equalTo(row::getCR_filtered)
                .set(paymentGroup).equalTo(row::getPaymentGroup)
                .set(groupPayer).equalTo(row::getGroupPayer)
                .set(co_Address1).equalTo(row::getCo_Address1)
                .set(co_Address2).equalTo(row::getCo_Address2)
                .set(co_Address3).equalTo(row::getCo_Address3)
                .set(address).equalTo(row::getAddress)
                .set(VIMID).equalTo(row::getVIMID);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblVendor")
    static UpdateDSL<UpdateModel> updateSelectiveColumns(Vendor row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(ACCode).equalToWhenPresent(row::getACCode)
                .set(epicorCode).equalToWhenPresent(row::getEpicorCode)
                .set(accrualCode).equalToWhenPresent(row::getAccrualCode)
                .set(coName).equalToWhenPresent(row::getCoName)
                .set(co_CityID).equalToWhenPresent(row::getCo_CityID)
                .set(co_CountryID).equalToWhenPresent(row::getCo_CountryID)
                .set(tel).equalToWhenPresent(row::getTel)
                .set(fax).equalToWhenPresent(row::getFax)
                .set(attn).equalToWhenPresent(row::getAttn)
                .set(email).equalToWhenPresent(row::getEmail)
                .set(type).equalToWhenPresent(row::getType)
                .set(lastUpdatedBy).equalToWhenPresent(row::getLastUpdatedBy)
                .set(lastModifiedOn).equalToWhenPresent(row::getLastModifiedOn)
                .set(vendor_status).equalToWhenPresent(row::getVendor_status)
                .set(vendor_type).equalToWhenPresent(row::getVendor_type)
                .set(verifier).equalToWhenPresent(row::getVerifier)
                .set(groupID).equalToWhenPresent(row::getGroupID)
                .set(CR_filtered).equalToWhenPresent(row::getCR_filtered)
                .set(paymentGroup).equalToWhenPresent(row::getPaymentGroup)
                .set(groupPayer).equalToWhenPresent(row::getGroupPayer)
                .set(co_Address1).equalToWhenPresent(row::getCo_Address1)
                .set(co_Address2).equalToWhenPresent(row::getCo_Address2)
                .set(co_Address3).equalToWhenPresent(row::getCo_Address3)
                .set(address).equalToWhenPresent(row::getAddress)
                .set(VIMID).equalToWhenPresent(row::getVIMID);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblVendor")
    default int updateByPrimaryKey(Vendor row) {
        return update(c ->
            c.set(ACCode).equalTo(row::getACCode)
            .set(epicorCode).equalTo(row::getEpicorCode)
            .set(accrualCode).equalTo(row::getAccrualCode)
            .set(coName).equalTo(row::getCoName)
            .set(co_CityID).equalTo(row::getCo_CityID)
            .set(co_CountryID).equalTo(row::getCo_CountryID)
            .set(tel).equalTo(row::getTel)
            .set(fax).equalTo(row::getFax)
            .set(attn).equalTo(row::getAttn)
            .set(email).equalTo(row::getEmail)
            .set(type).equalTo(row::getType)
            .set(lastUpdatedBy).equalTo(row::getLastUpdatedBy)
            .set(lastModifiedOn).equalTo(row::getLastModifiedOn)
            .set(vendor_status).equalTo(row::getVendor_status)
            .set(vendor_type).equalTo(row::getVendor_type)
            .set(verifier).equalTo(row::getVerifier)
            .set(groupID).equalTo(row::getGroupID)
            .set(CR_filtered).equalTo(row::getCR_filtered)
            .set(paymentGroup).equalTo(row::getPaymentGroup)
            .set(groupPayer).equalTo(row::getGroupPayer)
            .set(co_Address1).equalTo(row::getCo_Address1)
            .set(co_Address2).equalTo(row::getCo_Address2)
            .set(co_Address3).equalTo(row::getCo_Address3)
            .set(address).equalTo(row::getAddress)
            .set(VIMID).equalTo(row::getVIMID)
            .where(ID, isEqualTo(row::getID))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblVendor")
    default int updateByPrimaryKeySelective(Vendor row) {
        return update(c ->
            c.set(ACCode).equalToWhenPresent(row::getACCode)
            .set(epicorCode).equalToWhenPresent(row::getEpicorCode)
            .set(accrualCode).equalToWhenPresent(row::getAccrualCode)
            .set(coName).equalToWhenPresent(row::getCoName)
            .set(co_CityID).equalToWhenPresent(row::getCo_CityID)
            .set(co_CountryID).equalToWhenPresent(row::getCo_CountryID)
            .set(tel).equalToWhenPresent(row::getTel)
            .set(fax).equalToWhenPresent(row::getFax)
            .set(attn).equalToWhenPresent(row::getAttn)
            .set(email).equalToWhenPresent(row::getEmail)
            .set(type).equalToWhenPresent(row::getType)
            .set(lastUpdatedBy).equalToWhenPresent(row::getLastUpdatedBy)
            .set(lastModifiedOn).equalToWhenPresent(row::getLastModifiedOn)
            .set(vendor_status).equalToWhenPresent(row::getVendor_status)
            .set(vendor_type).equalToWhenPresent(row::getVendor_type)
            .set(verifier).equalToWhenPresent(row::getVerifier)
            .set(groupID).equalToWhenPresent(row::getGroupID)
            .set(CR_filtered).equalToWhenPresent(row::getCR_filtered)
            .set(paymentGroup).equalToWhenPresent(row::getPaymentGroup)
            .set(groupPayer).equalToWhenPresent(row::getGroupPayer)
            .set(co_Address1).equalToWhenPresent(row::getCo_Address1)
            .set(co_Address2).equalToWhenPresent(row::getCo_Address2)
            .set(co_Address3).equalToWhenPresent(row::getCo_Address3)
            .set(address).equalToWhenPresent(row::getAddress)
            .set(VIMID).equalToWhenPresent(row::getVIMID)
            .where(ID, isEqualTo(row::getID))
        );
    }
}