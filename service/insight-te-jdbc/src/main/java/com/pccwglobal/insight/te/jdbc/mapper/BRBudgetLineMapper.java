package com.pccwglobal.insight.te.jdbc.mapper;

import static com.pccwglobal.insight.te.jdbc.mapper.BRBudgetLineDynamicSqlSupport.*;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;

import com.pccwglobal.insight.te.jdbc.mapper.BRBudgetLine;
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
public interface BRBudgetLineMapper extends CommonCountMapper, CommonDeleteMapper, CommonUpdateMapper {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source Table: tblBRBudgetLine")
    BasicColumn[] selectList = BasicColumn.columnList(ID, BRID, MALineID, lineNum, orderType, budgetType, vendorCode, newVendorName, costType, costCat, costSubcat, nomenclate, SRNum, description, CCC, signedCo, fromAddress1, fromAddress2, fromAddress3, fromCountry, fromCity, toAddress1, toAddress2, toAddress3, toCountry, toCity, currency, exRate_USD, unitCost, UOM, quantity, contractPeriod, contractStart, contractEnd, WONum, refNum, createUser, createDate, lastUpdUser, lastUpdDate, prevCostItemID, costSaving, productCode);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source Table: tblBRBudgetLine")
    @InsertProvider(type=SqlProviderAdapter.class, method="insert")
    @SelectKey(statement="SELECT LAST_INSERT_ID()", keyProperty="row.ID", before=false, resultType=Integer.class)
    int insert(InsertStatementProvider<BRBudgetLine> insertStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source Table: tblBRBudgetLine")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @Results(id="BRBudgetLineResult", value = {
        @Result(column="ID", property="ID", jdbcType=JdbcType.INTEGER, id=true),
        @Result(column="BRID", property="BRID", jdbcType=JdbcType.INTEGER),
        @Result(column="MALineID", property="MALineID", jdbcType=JdbcType.INTEGER),
        @Result(column="LineNum", property="lineNum", jdbcType=JdbcType.INTEGER),
        @Result(column="OrderType", property="orderType", jdbcType=JdbcType.VARCHAR),
        @Result(column="BudgetType", property="budgetType", jdbcType=JdbcType.VARCHAR),
        @Result(column="VendorCode", property="vendorCode", jdbcType=JdbcType.VARCHAR),
        @Result(column="NewVendorName", property="newVendorName", jdbcType=JdbcType.VARCHAR),
        @Result(column="CostType", property="costType", jdbcType=JdbcType.VARCHAR),
        @Result(column="CostCat", property="costCat", jdbcType=JdbcType.VARCHAR),
        @Result(column="CostSubcat", property="costSubcat", jdbcType=JdbcType.VARCHAR),
        @Result(column="Nomenclate", property="nomenclate", jdbcType=JdbcType.VARCHAR),
        @Result(column="SRNum", property="SRNum", jdbcType=JdbcType.VARCHAR),
        @Result(column="Description", property="description", jdbcType=JdbcType.VARCHAR),
        @Result(column="CCC", property="CCC", jdbcType=JdbcType.VARCHAR),
        @Result(column="SignedCo", property="signedCo", jdbcType=JdbcType.INTEGER),
        @Result(column="FromAddress1", property="fromAddress1", jdbcType=JdbcType.VARCHAR),
        @Result(column="FromAddress2", property="fromAddress2", jdbcType=JdbcType.VARCHAR),
        @Result(column="FromAddress3", property="fromAddress3", jdbcType=JdbcType.VARCHAR),
        @Result(column="FromCountry", property="fromCountry", jdbcType=JdbcType.VARCHAR),
        @Result(column="FromCity", property="fromCity", jdbcType=JdbcType.VARCHAR),
        @Result(column="ToAddress1", property="toAddress1", jdbcType=JdbcType.VARCHAR),
        @Result(column="ToAddress2", property="toAddress2", jdbcType=JdbcType.VARCHAR),
        @Result(column="ToAddress3", property="toAddress3", jdbcType=JdbcType.VARCHAR),
        @Result(column="ToCountry", property="toCountry", jdbcType=JdbcType.VARCHAR),
        @Result(column="ToCity", property="toCity", jdbcType=JdbcType.VARCHAR),
        @Result(column="Currency", property="currency", jdbcType=JdbcType.VARCHAR),
        @Result(column="ExRate_USD", property="exRate_USD", jdbcType=JdbcType.DECIMAL),
        @Result(column="UnitCost", property="unitCost", jdbcType=JdbcType.DECIMAL),
        @Result(column="UOM", property="UOM", jdbcType=JdbcType.VARCHAR),
        @Result(column="Quantity", property="quantity", jdbcType=JdbcType.DECIMAL),
        @Result(column="ContractPeriod", property="contractPeriod", jdbcType=JdbcType.DECIMAL),
        @Result(column="ContractStart", property="contractStart", jdbcType=JdbcType.DATE),
        @Result(column="ContractEnd", property="contractEnd", jdbcType=JdbcType.DATE),
        @Result(column="WONum", property="WONum", jdbcType=JdbcType.VARCHAR),
        @Result(column="RefNum", property="refNum", jdbcType=JdbcType.VARCHAR),
        @Result(column="CreateUser", property="createUser", jdbcType=JdbcType.VARCHAR),
        @Result(column="CreateDate", property="createDate", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="LastUpdUser", property="lastUpdUser", jdbcType=JdbcType.VARCHAR),
        @Result(column="LastUpdDate", property="lastUpdDate", jdbcType=JdbcType.TIMESTAMP),
        @Result(column="PrevCostItemID", property="prevCostItemID", jdbcType=JdbcType.INTEGER),
        @Result(column="CostSaving", property="costSaving", jdbcType=JdbcType.DECIMAL),
        @Result(column="ProductCode", property="productCode", jdbcType=JdbcType.VARCHAR)
    })
    List<BRBudgetLine> selectMany(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source Table: tblBRBudgetLine")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @ResultMap("BRBudgetLineResult")
    Optional<BRBudgetLine> selectOne(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source Table: tblBRBudgetLine")
    default long count(CountDSLCompleter completer) {
        return MyBatis3Utils.countFrom(this::count, BRBudgetLine, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source Table: tblBRBudgetLine")
    default int delete(DeleteDSLCompleter completer) {
        return MyBatis3Utils.deleteFrom(this::delete, BRBudgetLine, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source Table: tblBRBudgetLine")
    default int deleteByPrimaryKey(Integer ID_) {
        return delete(c -> 
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.784+08:00", comments="Source Table: tblBRBudgetLine")
    default int insert(BRBudgetLine row) {
        return MyBatis3Utils.insert(this::insert, row, BRBudgetLine, c ->
            c.map(BRID).toProperty("BRID")
            .map(MALineID).toProperty("MALineID")
            .map(lineNum).toProperty("lineNum")
            .map(orderType).toProperty("orderType")
            .map(budgetType).toProperty("budgetType")
            .map(vendorCode).toProperty("vendorCode")
            .map(newVendorName).toProperty("newVendorName")
            .map(costType).toProperty("costType")
            .map(costCat).toProperty("costCat")
            .map(costSubcat).toProperty("costSubcat")
            .map(nomenclate).toProperty("nomenclate")
            .map(SRNum).toProperty("SRNum")
            .map(description).toProperty("description")
            .map(CCC).toProperty("CCC")
            .map(signedCo).toProperty("signedCo")
            .map(fromAddress1).toProperty("fromAddress1")
            .map(fromAddress2).toProperty("fromAddress2")
            .map(fromAddress3).toProperty("fromAddress3")
            .map(fromCountry).toProperty("fromCountry")
            .map(fromCity).toProperty("fromCity")
            .map(toAddress1).toProperty("toAddress1")
            .map(toAddress2).toProperty("toAddress2")
            .map(toAddress3).toProperty("toAddress3")
            .map(toCountry).toProperty("toCountry")
            .map(toCity).toProperty("toCity")
            .map(currency).toProperty("currency")
            .map(exRate_USD).toProperty("exRate_USD")
            .map(unitCost).toProperty("unitCost")
            .map(UOM).toProperty("UOM")
            .map(quantity).toProperty("quantity")
            .map(contractPeriod).toProperty("contractPeriod")
            .map(contractStart).toProperty("contractStart")
            .map(contractEnd).toProperty("contractEnd")
            .map(WONum).toProperty("WONum")
            .map(refNum).toProperty("refNum")
            .map(createUser).toProperty("createUser")
            .map(createDate).toProperty("createDate")
            .map(lastUpdUser).toProperty("lastUpdUser")
            .map(lastUpdDate).toProperty("lastUpdDate")
            .map(prevCostItemID).toProperty("prevCostItemID")
            .map(costSaving).toProperty("costSaving")
            .map(productCode).toProperty("productCode")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source Table: tblBRBudgetLine")
    default int insertSelective(BRBudgetLine row) {
        return MyBatis3Utils.insert(this::insert, row, BRBudgetLine, c ->
            c.map(BRID).toPropertyWhenPresent("BRID", row::getBRID)
            .map(MALineID).toPropertyWhenPresent("MALineID", row::getMALineID)
            .map(lineNum).toPropertyWhenPresent("lineNum", row::getLineNum)
            .map(orderType).toPropertyWhenPresent("orderType", row::getOrderType)
            .map(budgetType).toPropertyWhenPresent("budgetType", row::getBudgetType)
            .map(vendorCode).toPropertyWhenPresent("vendorCode", row::getVendorCode)
            .map(newVendorName).toPropertyWhenPresent("newVendorName", row::getNewVendorName)
            .map(costType).toPropertyWhenPresent("costType", row::getCostType)
            .map(costCat).toPropertyWhenPresent("costCat", row::getCostCat)
            .map(costSubcat).toPropertyWhenPresent("costSubcat", row::getCostSubcat)
            .map(nomenclate).toPropertyWhenPresent("nomenclate", row::getNomenclate)
            .map(SRNum).toPropertyWhenPresent("SRNum", row::getSRNum)
            .map(description).toPropertyWhenPresent("description", row::getDescription)
            .map(CCC).toPropertyWhenPresent("CCC", row::getCCC)
            .map(signedCo).toPropertyWhenPresent("signedCo", row::getSignedCo)
            .map(fromAddress1).toPropertyWhenPresent("fromAddress1", row::getFromAddress1)
            .map(fromAddress2).toPropertyWhenPresent("fromAddress2", row::getFromAddress2)
            .map(fromAddress3).toPropertyWhenPresent("fromAddress3", row::getFromAddress3)
            .map(fromCountry).toPropertyWhenPresent("fromCountry", row::getFromCountry)
            .map(fromCity).toPropertyWhenPresent("fromCity", row::getFromCity)
            .map(toAddress1).toPropertyWhenPresent("toAddress1", row::getToAddress1)
            .map(toAddress2).toPropertyWhenPresent("toAddress2", row::getToAddress2)
            .map(toAddress3).toPropertyWhenPresent("toAddress3", row::getToAddress3)
            .map(toCountry).toPropertyWhenPresent("toCountry", row::getToCountry)
            .map(toCity).toPropertyWhenPresent("toCity", row::getToCity)
            .map(currency).toPropertyWhenPresent("currency", row::getCurrency)
            .map(exRate_USD).toPropertyWhenPresent("exRate_USD", row::getExRate_USD)
            .map(unitCost).toPropertyWhenPresent("unitCost", row::getUnitCost)
            .map(UOM).toPropertyWhenPresent("UOM", row::getUOM)
            .map(quantity).toPropertyWhenPresent("quantity", row::getQuantity)
            .map(contractPeriod).toPropertyWhenPresent("contractPeriod", row::getContractPeriod)
            .map(contractStart).toPropertyWhenPresent("contractStart", row::getContractStart)
            .map(contractEnd).toPropertyWhenPresent("contractEnd", row::getContractEnd)
            .map(WONum).toPropertyWhenPresent("WONum", row::getWONum)
            .map(refNum).toPropertyWhenPresent("refNum", row::getRefNum)
            .map(createUser).toPropertyWhenPresent("createUser", row::getCreateUser)
            .map(createDate).toPropertyWhenPresent("createDate", row::getCreateDate)
            .map(lastUpdUser).toPropertyWhenPresent("lastUpdUser", row::getLastUpdUser)
            .map(lastUpdDate).toPropertyWhenPresent("lastUpdDate", row::getLastUpdDate)
            .map(prevCostItemID).toPropertyWhenPresent("prevCostItemID", row::getPrevCostItemID)
            .map(costSaving).toPropertyWhenPresent("costSaving", row::getCostSaving)
            .map(productCode).toPropertyWhenPresent("productCode", row::getProductCode)
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source Table: tblBRBudgetLine")
    default Optional<BRBudgetLine> selectOne(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectOne(this::selectOne, selectList, BRBudgetLine, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source Table: tblBRBudgetLine")
    default List<BRBudgetLine> select(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectList(this::selectMany, selectList, BRBudgetLine, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source Table: tblBRBudgetLine")
    default List<BRBudgetLine> selectDistinct(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectDistinct(this::selectMany, selectList, BRBudgetLine, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source Table: tblBRBudgetLine")
    default Optional<BRBudgetLine> selectByPrimaryKey(Integer ID_) {
        return selectOne(c ->
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source Table: tblBRBudgetLine")
    default int update(UpdateDSLCompleter completer) {
        return MyBatis3Utils.update(this::update, BRBudgetLine, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source Table: tblBRBudgetLine")
    static UpdateDSL<UpdateModel> updateAllColumns(BRBudgetLine row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(BRID).equalTo(row::getBRID)
                .set(MALineID).equalTo(row::getMALineID)
                .set(lineNum).equalTo(row::getLineNum)
                .set(orderType).equalTo(row::getOrderType)
                .set(budgetType).equalTo(row::getBudgetType)
                .set(vendorCode).equalTo(row::getVendorCode)
                .set(newVendorName).equalTo(row::getNewVendorName)
                .set(costType).equalTo(row::getCostType)
                .set(costCat).equalTo(row::getCostCat)
                .set(costSubcat).equalTo(row::getCostSubcat)
                .set(nomenclate).equalTo(row::getNomenclate)
                .set(SRNum).equalTo(row::getSRNum)
                .set(description).equalTo(row::getDescription)
                .set(CCC).equalTo(row::getCCC)
                .set(signedCo).equalTo(row::getSignedCo)
                .set(fromAddress1).equalTo(row::getFromAddress1)
                .set(fromAddress2).equalTo(row::getFromAddress2)
                .set(fromAddress3).equalTo(row::getFromAddress3)
                .set(fromCountry).equalTo(row::getFromCountry)
                .set(fromCity).equalTo(row::getFromCity)
                .set(toAddress1).equalTo(row::getToAddress1)
                .set(toAddress2).equalTo(row::getToAddress2)
                .set(toAddress3).equalTo(row::getToAddress3)
                .set(toCountry).equalTo(row::getToCountry)
                .set(toCity).equalTo(row::getToCity)
                .set(currency).equalTo(row::getCurrency)
                .set(exRate_USD).equalTo(row::getExRate_USD)
                .set(unitCost).equalTo(row::getUnitCost)
                .set(UOM).equalTo(row::getUOM)
                .set(quantity).equalTo(row::getQuantity)
                .set(contractPeriod).equalTo(row::getContractPeriod)
                .set(contractStart).equalTo(row::getContractStart)
                .set(contractEnd).equalTo(row::getContractEnd)
                .set(WONum).equalTo(row::getWONum)
                .set(refNum).equalTo(row::getRefNum)
                .set(createUser).equalTo(row::getCreateUser)
                .set(createDate).equalTo(row::getCreateDate)
                .set(lastUpdUser).equalTo(row::getLastUpdUser)
                .set(lastUpdDate).equalTo(row::getLastUpdDate)
                .set(prevCostItemID).equalTo(row::getPrevCostItemID)
                .set(costSaving).equalTo(row::getCostSaving)
                .set(productCode).equalTo(row::getProductCode);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source Table: tblBRBudgetLine")
    static UpdateDSL<UpdateModel> updateSelectiveColumns(BRBudgetLine row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(BRID).equalToWhenPresent(row::getBRID)
                .set(MALineID).equalToWhenPresent(row::getMALineID)
                .set(lineNum).equalToWhenPresent(row::getLineNum)
                .set(orderType).equalToWhenPresent(row::getOrderType)
                .set(budgetType).equalToWhenPresent(row::getBudgetType)
                .set(vendorCode).equalToWhenPresent(row::getVendorCode)
                .set(newVendorName).equalToWhenPresent(row::getNewVendorName)
                .set(costType).equalToWhenPresent(row::getCostType)
                .set(costCat).equalToWhenPresent(row::getCostCat)
                .set(costSubcat).equalToWhenPresent(row::getCostSubcat)
                .set(nomenclate).equalToWhenPresent(row::getNomenclate)
                .set(SRNum).equalToWhenPresent(row::getSRNum)
                .set(description).equalToWhenPresent(row::getDescription)
                .set(CCC).equalToWhenPresent(row::getCCC)
                .set(signedCo).equalToWhenPresent(row::getSignedCo)
                .set(fromAddress1).equalToWhenPresent(row::getFromAddress1)
                .set(fromAddress2).equalToWhenPresent(row::getFromAddress2)
                .set(fromAddress3).equalToWhenPresent(row::getFromAddress3)
                .set(fromCountry).equalToWhenPresent(row::getFromCountry)
                .set(fromCity).equalToWhenPresent(row::getFromCity)
                .set(toAddress1).equalToWhenPresent(row::getToAddress1)
                .set(toAddress2).equalToWhenPresent(row::getToAddress2)
                .set(toAddress3).equalToWhenPresent(row::getToAddress3)
                .set(toCountry).equalToWhenPresent(row::getToCountry)
                .set(toCity).equalToWhenPresent(row::getToCity)
                .set(currency).equalToWhenPresent(row::getCurrency)
                .set(exRate_USD).equalToWhenPresent(row::getExRate_USD)
                .set(unitCost).equalToWhenPresent(row::getUnitCost)
                .set(UOM).equalToWhenPresent(row::getUOM)
                .set(quantity).equalToWhenPresent(row::getQuantity)
                .set(contractPeriod).equalToWhenPresent(row::getContractPeriod)
                .set(contractStart).equalToWhenPresent(row::getContractStart)
                .set(contractEnd).equalToWhenPresent(row::getContractEnd)
                .set(WONum).equalToWhenPresent(row::getWONum)
                .set(refNum).equalToWhenPresent(row::getRefNum)
                .set(createUser).equalToWhenPresent(row::getCreateUser)
                .set(createDate).equalToWhenPresent(row::getCreateDate)
                .set(lastUpdUser).equalToWhenPresent(row::getLastUpdUser)
                .set(lastUpdDate).equalToWhenPresent(row::getLastUpdDate)
                .set(prevCostItemID).equalToWhenPresent(row::getPrevCostItemID)
                .set(costSaving).equalToWhenPresent(row::getCostSaving)
                .set(productCode).equalToWhenPresent(row::getProductCode);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source Table: tblBRBudgetLine")
    default int updateByPrimaryKey(BRBudgetLine row) {
        return update(c ->
            c.set(BRID).equalTo(row::getBRID)
            .set(MALineID).equalTo(row::getMALineID)
            .set(lineNum).equalTo(row::getLineNum)
            .set(orderType).equalTo(row::getOrderType)
            .set(budgetType).equalTo(row::getBudgetType)
            .set(vendorCode).equalTo(row::getVendorCode)
            .set(newVendorName).equalTo(row::getNewVendorName)
            .set(costType).equalTo(row::getCostType)
            .set(costCat).equalTo(row::getCostCat)
            .set(costSubcat).equalTo(row::getCostSubcat)
            .set(nomenclate).equalTo(row::getNomenclate)
            .set(SRNum).equalTo(row::getSRNum)
            .set(description).equalTo(row::getDescription)
            .set(CCC).equalTo(row::getCCC)
            .set(signedCo).equalTo(row::getSignedCo)
            .set(fromAddress1).equalTo(row::getFromAddress1)
            .set(fromAddress2).equalTo(row::getFromAddress2)
            .set(fromAddress3).equalTo(row::getFromAddress3)
            .set(fromCountry).equalTo(row::getFromCountry)
            .set(fromCity).equalTo(row::getFromCity)
            .set(toAddress1).equalTo(row::getToAddress1)
            .set(toAddress2).equalTo(row::getToAddress2)
            .set(toAddress3).equalTo(row::getToAddress3)
            .set(toCountry).equalTo(row::getToCountry)
            .set(toCity).equalTo(row::getToCity)
            .set(currency).equalTo(row::getCurrency)
            .set(exRate_USD).equalTo(row::getExRate_USD)
            .set(unitCost).equalTo(row::getUnitCost)
            .set(UOM).equalTo(row::getUOM)
            .set(quantity).equalTo(row::getQuantity)
            .set(contractPeriod).equalTo(row::getContractPeriod)
            .set(contractStart).equalTo(row::getContractStart)
            .set(contractEnd).equalTo(row::getContractEnd)
            .set(WONum).equalTo(row::getWONum)
            .set(refNum).equalTo(row::getRefNum)
            .set(createUser).equalTo(row::getCreateUser)
            .set(createDate).equalTo(row::getCreateDate)
            .set(lastUpdUser).equalTo(row::getLastUpdUser)
            .set(lastUpdDate).equalTo(row::getLastUpdDate)
            .set(prevCostItemID).equalTo(row::getPrevCostItemID)
            .set(costSaving).equalTo(row::getCostSaving)
            .set(productCode).equalTo(row::getProductCode)
            .where(ID, isEqualTo(row::getID))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.785+08:00", comments="Source Table: tblBRBudgetLine")
    default int updateByPrimaryKeySelective(BRBudgetLine row) {
        return update(c ->
            c.set(BRID).equalToWhenPresent(row::getBRID)
            .set(MALineID).equalToWhenPresent(row::getMALineID)
            .set(lineNum).equalToWhenPresent(row::getLineNum)
            .set(orderType).equalToWhenPresent(row::getOrderType)
            .set(budgetType).equalToWhenPresent(row::getBudgetType)
            .set(vendorCode).equalToWhenPresent(row::getVendorCode)
            .set(newVendorName).equalToWhenPresent(row::getNewVendorName)
            .set(costType).equalToWhenPresent(row::getCostType)
            .set(costCat).equalToWhenPresent(row::getCostCat)
            .set(costSubcat).equalToWhenPresent(row::getCostSubcat)
            .set(nomenclate).equalToWhenPresent(row::getNomenclate)
            .set(SRNum).equalToWhenPresent(row::getSRNum)
            .set(description).equalToWhenPresent(row::getDescription)
            .set(CCC).equalToWhenPresent(row::getCCC)
            .set(signedCo).equalToWhenPresent(row::getSignedCo)
            .set(fromAddress1).equalToWhenPresent(row::getFromAddress1)
            .set(fromAddress2).equalToWhenPresent(row::getFromAddress2)
            .set(fromAddress3).equalToWhenPresent(row::getFromAddress3)
            .set(fromCountry).equalToWhenPresent(row::getFromCountry)
            .set(fromCity).equalToWhenPresent(row::getFromCity)
            .set(toAddress1).equalToWhenPresent(row::getToAddress1)
            .set(toAddress2).equalToWhenPresent(row::getToAddress2)
            .set(toAddress3).equalToWhenPresent(row::getToAddress3)
            .set(toCountry).equalToWhenPresent(row::getToCountry)
            .set(toCity).equalToWhenPresent(row::getToCity)
            .set(currency).equalToWhenPresent(row::getCurrency)
            .set(exRate_USD).equalToWhenPresent(row::getExRate_USD)
            .set(unitCost).equalToWhenPresent(row::getUnitCost)
            .set(UOM).equalToWhenPresent(row::getUOM)
            .set(quantity).equalToWhenPresent(row::getQuantity)
            .set(contractPeriod).equalToWhenPresent(row::getContractPeriod)
            .set(contractStart).equalToWhenPresent(row::getContractStart)
            .set(contractEnd).equalToWhenPresent(row::getContractEnd)
            .set(WONum).equalToWhenPresent(row::getWONum)
            .set(refNum).equalToWhenPresent(row::getRefNum)
            .set(createUser).equalToWhenPresent(row::getCreateUser)
            .set(createDate).equalToWhenPresent(row::getCreateDate)
            .set(lastUpdUser).equalToWhenPresent(row::getLastUpdUser)
            .set(lastUpdDate).equalToWhenPresent(row::getLastUpdDate)
            .set(prevCostItemID).equalToWhenPresent(row::getPrevCostItemID)
            .set(costSaving).equalToWhenPresent(row::getCostSaving)
            .set(productCode).equalToWhenPresent(row::getProductCode)
            .where(ID, isEqualTo(row::getID))
        );
    }
}