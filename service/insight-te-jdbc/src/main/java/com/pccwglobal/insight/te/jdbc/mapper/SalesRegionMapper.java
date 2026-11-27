package com.pccwglobal.insight.te.jdbc.mapper;

import static com.pccwglobal.insight.te.jdbc.mapper.SalesRegionDynamicSqlSupport.*;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;

import com.pccwglobal.insight.te.jdbc.mapper.SalesRegion;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import javax.annotation.Generated;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.SelectProvider;
import org.apache.ibatis.type.JdbcType;
import org.mybatis.dynamic.sql.BasicColumn;
import org.mybatis.dynamic.sql.delete.DeleteDSLCompleter;
import org.mybatis.dynamic.sql.select.CountDSLCompleter;
import org.mybatis.dynamic.sql.select.SelectDSLCompleter;
import org.mybatis.dynamic.sql.select.render.SelectStatementProvider;
import org.mybatis.dynamic.sql.update.UpdateDSL;
import org.mybatis.dynamic.sql.update.UpdateDSLCompleter;
import org.mybatis.dynamic.sql.update.UpdateModel;
import org.mybatis.dynamic.sql.util.SqlProviderAdapter;
import org.mybatis.dynamic.sql.util.mybatis3.CommonCountMapper;
import org.mybatis.dynamic.sql.util.mybatis3.CommonDeleteMapper;
import org.mybatis.dynamic.sql.util.mybatis3.CommonInsertMapper;
import org.mybatis.dynamic.sql.util.mybatis3.CommonUpdateMapper;
import org.mybatis.dynamic.sql.util.mybatis3.MyBatis3Utils;

@Mapper
public interface SalesRegionMapper extends CommonCountMapper, CommonDeleteMapper, CommonInsertMapper<SalesRegion>, CommonUpdateMapper {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source Table: tblSalesRegion")
    BasicColumn[] selectList = BasicColumn.columnList(ID, description, orderID, serviceID);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source Table: tblSalesRegion")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @Results(id="SalesRegionResult", value = {
        @Result(column="ID", property="ID", jdbcType=JdbcType.VARCHAR, id=true),
        @Result(column="Description", property="description", jdbcType=JdbcType.VARCHAR),
        @Result(column="OrderID", property="orderID", jdbcType=JdbcType.INTEGER),
        @Result(column="ServiceID", property="serviceID", jdbcType=JdbcType.INTEGER)
    })
    List<SalesRegion> selectMany(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source Table: tblSalesRegion")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @ResultMap("SalesRegionResult")
    Optional<SalesRegion> selectOne(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source Table: tblSalesRegion")
    default long count(CountDSLCompleter completer) {
        return MyBatis3Utils.countFrom(this::count, salesRegion, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source Table: tblSalesRegion")
    default int delete(DeleteDSLCompleter completer) {
        return MyBatis3Utils.deleteFrom(this::delete, salesRegion, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source Table: tblSalesRegion")
    default int deleteByPrimaryKey(String ID_) {
        return delete(c -> 
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source Table: tblSalesRegion")
    default int insert(SalesRegion row) {
        return MyBatis3Utils.insert(this::insert, row, salesRegion, c ->
            c.map(ID).toProperty("ID")
            .map(description).toProperty("description")
            .map(orderID).toProperty("orderID")
            .map(serviceID).toProperty("serviceID")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source Table: tblSalesRegion")
    default int insertMultiple(Collection<SalesRegion> records) {
        return MyBatis3Utils.insertMultiple(this::insertMultiple, records, salesRegion, c ->
            c.map(ID).toProperty("ID")
            .map(description).toProperty("description")
            .map(orderID).toProperty("orderID")
            .map(serviceID).toProperty("serviceID")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.762+08:00", comments="Source Table: tblSalesRegion")
    default int insertSelective(SalesRegion row) {
        return MyBatis3Utils.insert(this::insert, row, salesRegion, c ->
            c.map(ID).toPropertyWhenPresent("ID", row::getID)
            .map(description).toPropertyWhenPresent("description", row::getDescription)
            .map(orderID).toPropertyWhenPresent("orderID", row::getOrderID)
            .map(serviceID).toPropertyWhenPresent("serviceID", row::getServiceID)
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source Table: tblSalesRegion")
    default Optional<SalesRegion> selectOne(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectOne(this::selectOne, selectList, salesRegion, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source Table: tblSalesRegion")
    default List<SalesRegion> select(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectList(this::selectMany, selectList, salesRegion, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source Table: tblSalesRegion")
    default List<SalesRegion> selectDistinct(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectDistinct(this::selectMany, selectList, salesRegion, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source Table: tblSalesRegion")
    default Optional<SalesRegion> selectByPrimaryKey(String ID_) {
        return selectOne(c ->
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source Table: tblSalesRegion")
    default int update(UpdateDSLCompleter completer) {
        return MyBatis3Utils.update(this::update, salesRegion, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source Table: tblSalesRegion")
    static UpdateDSL<UpdateModel> updateAllColumns(SalesRegion row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(ID).equalTo(row::getID)
                .set(description).equalTo(row::getDescription)
                .set(orderID).equalTo(row::getOrderID)
                .set(serviceID).equalTo(row::getServiceID);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source Table: tblSalesRegion")
    static UpdateDSL<UpdateModel> updateSelectiveColumns(SalesRegion row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(ID).equalToWhenPresent(row::getID)
                .set(description).equalToWhenPresent(row::getDescription)
                .set(orderID).equalToWhenPresent(row::getOrderID)
                .set(serviceID).equalToWhenPresent(row::getServiceID);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source Table: tblSalesRegion")
    default int updateByPrimaryKey(SalesRegion row) {
        return update(c ->
            c.set(description).equalTo(row::getDescription)
            .set(orderID).equalTo(row::getOrderID)
            .set(serviceID).equalTo(row::getServiceID)
            .where(ID, isEqualTo(row::getID))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.763+08:00", comments="Source Table: tblSalesRegion")
    default int updateByPrimaryKeySelective(SalesRegion row) {
        return update(c ->
            c.set(description).equalToWhenPresent(row::getDescription)
            .set(orderID).equalToWhenPresent(row::getOrderID)
            .set(serviceID).equalToWhenPresent(row::getServiceID)
            .where(ID, isEqualTo(row::getID))
        );
    }
}