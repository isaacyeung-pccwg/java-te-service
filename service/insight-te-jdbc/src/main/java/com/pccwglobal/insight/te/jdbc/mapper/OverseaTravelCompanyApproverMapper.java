package com.pccwglobal.insight.te.jdbc.mapper;

import static com.pccwglobal.insight.te.jdbc.mapper.OverseaTravelCompanyApproverDynamicSqlSupport.*;

import com.pccwglobal.insight.te.jdbc.mapper.OverseaTravelCompanyApprover;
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
public interface OverseaTravelCompanyApproverMapper extends CommonCountMapper, CommonDeleteMapper, CommonInsertMapper<OverseaTravelCompanyApprover>, CommonUpdateMapper {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source Table: tblOT_CompAppr")
    BasicColumn[] selectList = BasicColumn.columnList(OTApprover, groupID);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.749+08:00", comments="Source Table: tblOT_CompAppr")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @Results(id="OverseaTravelCompanyApproverResult", value = {
        @Result(column="OTApprover", property="OTApprover", jdbcType=JdbcType.VARCHAR),
        @Result(column="GroupID", property="groupID", jdbcType=JdbcType.VARCHAR)
    })
    List<OverseaTravelCompanyApprover> selectMany(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.749+08:00", comments="Source Table: tblOT_CompAppr")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @ResultMap("OverseaTravelCompanyApproverResult")
    Optional<OverseaTravelCompanyApprover> selectOne(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.749+08:00", comments="Source Table: tblOT_CompAppr")
    default long count(CountDSLCompleter completer) {
        return MyBatis3Utils.countFrom(this::count, overseaTravelCompanyApprover, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.749+08:00", comments="Source Table: tblOT_CompAppr")
    default int delete(DeleteDSLCompleter completer) {
        return MyBatis3Utils.deleteFrom(this::delete, overseaTravelCompanyApprover, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source Table: tblOT_CompAppr")
    default int insert(OverseaTravelCompanyApprover row) {
        return MyBatis3Utils.insert(this::insert, row, overseaTravelCompanyApprover, c ->
            c.map(OTApprover).toProperty("OTApprover")
            .map(groupID).toProperty("groupID")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source Table: tblOT_CompAppr")
    default int insertMultiple(Collection<OverseaTravelCompanyApprover> records) {
        return MyBatis3Utils.insertMultiple(this::insertMultiple, records, overseaTravelCompanyApprover, c ->
            c.map(OTApprover).toProperty("OTApprover")
            .map(groupID).toProperty("groupID")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source Table: tblOT_CompAppr")
    default int insertSelective(OverseaTravelCompanyApprover row) {
        return MyBatis3Utils.insert(this::insert, row, overseaTravelCompanyApprover, c ->
            c.map(OTApprover).toPropertyWhenPresent("OTApprover", row::getOTApprover)
            .map(groupID).toPropertyWhenPresent("groupID", row::getGroupID)
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source Table: tblOT_CompAppr")
    default Optional<OverseaTravelCompanyApprover> selectOne(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectOne(this::selectOne, selectList, overseaTravelCompanyApprover, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source Table: tblOT_CompAppr")
    default List<OverseaTravelCompanyApprover> select(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectList(this::selectMany, selectList, overseaTravelCompanyApprover, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source Table: tblOT_CompAppr")
    default List<OverseaTravelCompanyApprover> selectDistinct(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectDistinct(this::selectMany, selectList, overseaTravelCompanyApprover, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source Table: tblOT_CompAppr")
    default int update(UpdateDSLCompleter completer) {
        return MyBatis3Utils.update(this::update, overseaTravelCompanyApprover, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source Table: tblOT_CompAppr")
    static UpdateDSL<UpdateModel> updateAllColumns(OverseaTravelCompanyApprover row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(OTApprover).equalTo(row::getOTApprover)
                .set(groupID).equalTo(row::getGroupID);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.75+08:00", comments="Source Table: tblOT_CompAppr")
    static UpdateDSL<UpdateModel> updateSelectiveColumns(OverseaTravelCompanyApprover row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(OTApprover).equalToWhenPresent(row::getOTApprover)
                .set(groupID).equalToWhenPresent(row::getGroupID);
    }
}