package com.pccwglobal.insight.te.jdbc.mapper;

import static com.pccwglobal.insight.te.jdbc.mapper.GroupDynamicSqlSupport.*;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;

import com.pccwglobal.insight.te.jdbc.mapper.Group;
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
public interface GroupMapper extends CommonCountMapper, CommonDeleteMapper, CommonUpdateMapper {
    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.748+08:00", comments="Source Table: tblGroups")
    BasicColumn[] selectList = BasicColumn.columnList(ID, groupsDescription, label, budget_significance, region_significance, read_write, groupsDescriptionDetail);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.748+08:00", comments="Source Table: tblGroups")
    @InsertProvider(type=SqlProviderAdapter.class, method="insert")
    @SelectKey(statement="SELECT LAST_INSERT_ID()", keyProperty="row.ID", before=false, resultType=String.class)
    int insert(InsertStatementProvider<Group> insertStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.748+08:00", comments="Source Table: tblGroups")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @Results(id="GroupResult", value = {
        @Result(column="ID", property="ID", jdbcType=JdbcType.VARCHAR, id=true),
        @Result(column="GroupsDescription", property="groupsDescription", jdbcType=JdbcType.VARCHAR),
        @Result(column="Label", property="label", jdbcType=JdbcType.INTEGER),
        @Result(column="budget_significance", property="budget_significance", jdbcType=JdbcType.BIT),
        @Result(column="region_significance", property="region_significance", jdbcType=JdbcType.BIT),
        @Result(column="read_write", property="read_write", jdbcType=JdbcType.TINYINT),
        @Result(column="GroupsDescriptionDetail", property="groupsDescriptionDetail", jdbcType=JdbcType.VARCHAR)
    })
    List<Group> selectMany(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.748+08:00", comments="Source Table: tblGroups")
    @SelectProvider(type=SqlProviderAdapter.class, method="select")
    @ResultMap("GroupResult")
    Optional<Group> selectOne(SelectStatementProvider selectStatement);

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.748+08:00", comments="Source Table: tblGroups")
    default long count(CountDSLCompleter completer) {
        return MyBatis3Utils.countFrom(this::count, group, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.748+08:00", comments="Source Table: tblGroups")
    default int delete(DeleteDSLCompleter completer) {
        return MyBatis3Utils.deleteFrom(this::delete, group, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.748+08:00", comments="Source Table: tblGroups")
    default int deleteByPrimaryKey(String ID_) {
        return delete(c -> 
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.748+08:00", comments="Source Table: tblGroups")
    default int insert(Group row) {
        return MyBatis3Utils.insert(this::insert, row, group, c ->
            c.map(groupsDescription).toProperty("groupsDescription")
            .map(label).toProperty("label")
            .map(budget_significance).toProperty("budget_significance")
            .map(region_significance).toProperty("region_significance")
            .map(read_write).toProperty("read_write")
            .map(groupsDescriptionDetail).toProperty("groupsDescriptionDetail")
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.748+08:00", comments="Source Table: tblGroups")
    default int insertSelective(Group row) {
        return MyBatis3Utils.insert(this::insert, row, group, c ->
            c.map(groupsDescription).toPropertyWhenPresent("groupsDescription", row::getGroupsDescription)
            .map(label).toPropertyWhenPresent("label", row::getLabel)
            .map(budget_significance).toPropertyWhenPresent("budget_significance", row::getBudget_significance)
            .map(region_significance).toPropertyWhenPresent("region_significance", row::getRegion_significance)
            .map(read_write).toPropertyWhenPresent("read_write", row::getRead_write)
            .map(groupsDescriptionDetail).toPropertyWhenPresent("groupsDescriptionDetail", row::getGroupsDescriptionDetail)
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.748+08:00", comments="Source Table: tblGroups")
    default Optional<Group> selectOne(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectOne(this::selectOne, selectList, group, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.748+08:00", comments="Source Table: tblGroups")
    default List<Group> select(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectList(this::selectMany, selectList, group, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.748+08:00", comments="Source Table: tblGroups")
    default List<Group> selectDistinct(SelectDSLCompleter completer) {
        return MyBatis3Utils.selectDistinct(this::selectMany, selectList, group, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.749+08:00", comments="Source Table: tblGroups")
    default Optional<Group> selectByPrimaryKey(String ID_) {
        return selectOne(c ->
            c.where(ID, isEqualTo(ID_))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.749+08:00", comments="Source Table: tblGroups")
    default int update(UpdateDSLCompleter completer) {
        return MyBatis3Utils.update(this::update, group, completer);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.749+08:00", comments="Source Table: tblGroups")
    static UpdateDSL<UpdateModel> updateAllColumns(Group row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(groupsDescription).equalTo(row::getGroupsDescription)
                .set(label).equalTo(row::getLabel)
                .set(budget_significance).equalTo(row::getBudget_significance)
                .set(region_significance).equalTo(row::getRegion_significance)
                .set(read_write).equalTo(row::getRead_write)
                .set(groupsDescriptionDetail).equalTo(row::getGroupsDescriptionDetail);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.749+08:00", comments="Source Table: tblGroups")
    static UpdateDSL<UpdateModel> updateSelectiveColumns(Group row, UpdateDSL<UpdateModel> dsl) {
        return dsl.set(groupsDescription).equalToWhenPresent(row::getGroupsDescription)
                .set(label).equalToWhenPresent(row::getLabel)
                .set(budget_significance).equalToWhenPresent(row::getBudget_significance)
                .set(region_significance).equalToWhenPresent(row::getRegion_significance)
                .set(read_write).equalToWhenPresent(row::getRead_write)
                .set(groupsDescriptionDetail).equalToWhenPresent(row::getGroupsDescriptionDetail);
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.749+08:00", comments="Source Table: tblGroups")
    default int updateByPrimaryKey(Group row) {
        return update(c ->
            c.set(groupsDescription).equalTo(row::getGroupsDescription)
            .set(label).equalTo(row::getLabel)
            .set(budget_significance).equalTo(row::getBudget_significance)
            .set(region_significance).equalTo(row::getRegion_significance)
            .set(read_write).equalTo(row::getRead_write)
            .set(groupsDescriptionDetail).equalTo(row::getGroupsDescriptionDetail)
            .where(ID, isEqualTo(row::getID))
        );
    }

    @Generated(value="org.mybatis.generator.api.MyBatisGenerator", date="2023-02-24T20:00:51.749+08:00", comments="Source Table: tblGroups")
    default int updateByPrimaryKeySelective(Group row) {
        return update(c ->
            c.set(groupsDescription).equalToWhenPresent(row::getGroupsDescription)
            .set(label).equalToWhenPresent(row::getLabel)
            .set(budget_significance).equalToWhenPresent(row::getBudget_significance)
            .set(region_significance).equalToWhenPresent(row::getRegion_significance)
            .set(read_write).equalToWhenPresent(row::getRead_write)
            .set(groupsDescriptionDetail).equalToWhenPresent(row::getGroupsDescriptionDetail)
            .where(ID, isEqualTo(row::getID))
        );
    }
}