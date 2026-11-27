package com.pccwglobal.insight.te.jdbc.mapper;

import com.pccwglobal.insight.te.common.vo.EventVo;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.SelectProvider;
import org.mybatis.dynamic.sql.select.render.SelectStatementProvider;
import org.mybatis.dynamic.sql.util.SqlProviderAdapter;

@Mapper
public interface EventVoMapper {

  @SelectProvider(type = SqlProviderAdapter.class, method = "select")
  @ResultMap("SimpleJoinResult")
  List<EventVo> selectEventVo(SelectStatementProvider selectStatement);
}
