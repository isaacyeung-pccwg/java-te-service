package com.pccwglobal.insight.te.jdbc.mapper;

import static com.pccwglobal.insight.te.jdbc.mapper.PCActFlowDynamicSqlSupport.*;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;

import com.pccwglobal.insight.te.jdbc.mapper.PCActFlow;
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
public interface PCActFlowMapper extends CommonCountMapper, CommonDeleteMapper, CommonUpdateMapper {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    BasicColumn[] selectList = BasicColumn.columnList(ID, levelInd, referenceID, sequence, role, actionUser, statusName, amount1, amount2, filter1);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    @InsertProvider(type=SqlProviderAdapter.class, method="insert")
    @SelectKey(statement="SELECT LAST_INSERT_ID()", keyProperty="row.ID", before=false, resultType=Integer.class)
    int insert(InsertStatementProvider<PCActFlow> insertStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @Results(id="PCActFlowResult", value = {
        @Result(column="ID", property="ID", jdbcType=JdbcType.INTEGER, id=true),
        @Result(column="LevelInd", property="levelInd", jdbcType=JdbcType.VARCHAR),
        @Result(column="ReferenceID", property="referenceID", jdbcType=JdbcType.INTEGER),
        @Result(column="Sequence", property="sequence", jdbcType=JdbcType.INTEGER),
        @Result(column="Role", property="role", jdbcType=JdbcType.VARCHAR),
        @Result(column="ActionUser", property="actionUser", jdbcType=JdbcType.VARCHAR),
        @Result(column="StatusName", property="statusName", jdbcType=JdbcType.VARCHAR),
        @Result(column="Amount1", property="amount1", jdbcType=JdbcType.DECIMAL),
        @Result(column="Amount2", property="amount2", jdbcType=JdbcType.DECIMAL),
        @Result(column="Filter1", property="filter1", jdbcType=JdbcType.VARCHAR)
    })
    List<PCActFlow> selectMany(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @ResultMap("PCActFlowResult")
    Optional<PCActFlow> selectOne(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    default long count(CountDSLCompleter completer) {
        return MyBatis3Utils.countFrom(this::count, PCActFlow, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    default int delete(DeleteDSLCompleter completer) {
        return MyBatis3Utils.deleteFrom(this::delete, PCActFlow, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    default int deleteByPrimaryKey(Integer ID_) {
        return delete(c -> 
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    default int insert(PCActFlow row) {
        return MyBatis3Utils.insert(this::insert, row, PCActFlow, c ->
            c.map(levelInd).toProperty("levelInd")
            .map(referenceID).toProperty("referenceID")
            .map(sequence).toProperty("sequence")
            .map(role).toProperty("role")
            .map(actionUser).toProperty("actionUser")
            .map(statusName).toProperty("statusName")
            .map(amount1).toProperty("amount1")
            .map(amount2).toProperty("amount2")
            .map(filter1).toProperty("filter1")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    default int insertSelective(PCActFlow row) {
        return MyBatis3Utils.insert(this::insert, row, PCActFlow, c ->
            c.map(levelInd).toPropertyWhenPresent("levelInd", row::getLevelInd)
            .map(referenceID).toPropertyWhenPresent("referenceID", row::getReferenceID)
            .map(sequence).toPropertyWhenPresent("sequence", row::getSequence)
            .map(role).toPropertyWhenPresent("role", row::getRole)
            .map(actionUser).toPropertyWhenPresent("actionUser", row::getActionUser)
            .map(statusName).toPropertyWhenPresent("statusName", row::getStatusName)
            .map(amount1).toPropertyWhenPresent("amount1", row::getAmount1)
            .map(amount2).toPropertyWhenPresent("amount2", row::getAmount2)
            .map(filter1).toPropertyWhenPresent("filter1", row::getFilter1)
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    default Optional<PCActFlow> selectOne(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectOne(this::selectOne, selectList, PCActFlow, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    default List<PCActFlow> select(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectList(this::selectMany, selectList, PCActFlow, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    default List<PCActFlow> selectDistinct(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectDistinct(this::selectMany, selectList, PCActFlow, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    default Optional<PCActFlow> selectByPrimaryKey(Integer ID_) {
        return selectOne(c ->
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    default int update(UpdateDSLCompleter completer) {
        return MyBatis3Utils.update(this::update, PCActFlow, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    static UpdateDSL<UpdateModel> updateAllColumns(PCActFlow row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(levelInd).equalTo(row::getLevelInd)
                .set(referenceID).equalTo(row::getReferenceID)
                .set(sequence).equalTo(row::getSequence)
                .set(role).equalTo(row::getRole)
                .set(actionUser).equalTo(row::getActionUser)
                .set(statusName).equalTo(row::getStatusName)
                .set(amount1).equalTo(row::getAmount1)
                .set(amount2).equalTo(row::getAmount2)
                .set(filter1).equalTo(row::getFilter1);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    static UpdateDSL<UpdateModel> updateSelectiveColumns(PCActFlow row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(levelInd).equalToWhenPresent(row::getLevelInd)
                .set(referenceID).equalToWhenPresent(row::getReferenceID)
                .set(sequence).equalToWhenPresent(row::getSequence)
                .set(role).equalToWhenPresent(row::getRole)
                .set(actionUser).equalToWhenPresent(row::getActionUser)
                .set(statusName).equalToWhenPresent(row::getStatusName)
                .set(amount1).equalToWhenPresent(row::getAmount1)
                .set(amount2).equalToWhenPresent(row::getAmount2)
                .set(filter1).equalToWhenPresent(row::getFilter1);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    default int updateByPrimaryKey(PCActFlow row) {
        return update(c ->
            c.set(levelInd).equalTo(row::getLevelInd)
            .set(referenceID).equalTo(row::getReferenceID)
            .set(sequence).equalTo(row::getSequence)
            .set(role).equalTo(row::getRole)
            .set(actionUser).equalTo(row::getActionUser)
            .set(statusName).equalTo(row::getStatusName)
            .set(amount1).equalTo(row::getAmount1)
            .set(amount2).equalTo(row::getAmount2)
            .set(filter1).equalTo(row::getFilter1)
            .where(ID, isEqualTo(row::getID))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.783+08:00", comments="Source Table: tblPCActFlow")
    default int updateByPrimaryKeySelective(PCActFlow row) {
        return update(c ->
            c.set(levelInd).equalToWhenPresent(row::getLevelInd)
            .set(referenceID).equalToWhenPresent(row::getReferenceID)
            .set(sequence).equalToWhenPresent(row::getSequence)
            .set(role).equalToWhenPresent(row::getRole)
            .set(actionUser).equalToWhenPresent(row::getActionUser)
            .set(statusName).equalToWhenPresent(row::getStatusName)
            .set(amount1).equalToWhenPresent(row::getAmount1)
            .set(amount2).equalToWhenPresent(row::getAmount2)
            .set(filter1).equalToWhenPresent(row::getFilter1)
            .where(ID, isEqualTo(row::getID))
        );
    }
}