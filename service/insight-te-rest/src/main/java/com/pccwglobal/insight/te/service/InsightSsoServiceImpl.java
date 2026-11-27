package com.pccwglobal.insight.te.service;

import static org.mybatis.dynamic.sql.SqlBuilder.equalTo;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pccwglobal.insight.te.common.vo.CurrentUserVo;
import com.pccwglobal.insight.te.common.vo.RoleVo;
import com.pccwglobal.insight.te.jdbc.mapper.RoleDynamicSqlSupport;
import com.pccwglobal.insight.te.jdbc.mapper.RoleMapper;
import com.pccwglobal.insight.te.jdbc.mapper.UserDynamicSqlSupport;
import com.pccwglobal.insight.te.jdbc.mapper.UserRoleRelDynamicSqlSupport;

import java.util.List;
import java.util.stream.Collectors;

import org.apache.ibatis.session.SqlSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class InsightSsoServiceImpl implements InsightSsoService {

    private final Logger log = LoggerFactory.getLogger(this.getClass());

    private SqlSession sqlSession;

    public InsightSsoServiceImpl(SqlSession sqlSession) {
        this.sqlSession = sqlSession;
    }

    public List<RoleVo> getRolesOfLogin(String login) {
        RoleMapper mapper = sqlSession.getMapper(RoleMapper.class);
        return mapper.select(s -> s.leftJoin(UserRoleRelDynamicSqlSupport.userRoleRel)
                        .on(RoleDynamicSqlSupport.ROLE_ID, equalTo(UserRoleRelDynamicSqlSupport.ROLE_ID))
                        .leftJoin(UserDynamicSqlSupport.user)
                        .on(UserRoleRelDynamicSqlSupport.USER_ID, equalTo(UserDynamicSqlSupport.USER_ID))
                        .where(UserDynamicSqlSupport.LOGIN_NAME, isEqualTo(login))
                        .and(UserDynamicSqlSupport.STATE, isEqualTo("Active"))
                        .and(UserRoleRelDynamicSqlSupport.STATE, isEqualTo("Active"))
                        .and(RoleDynamicSqlSupport.STATE, isEqualTo("Active"))).stream()
                .map(
                        r -> {
                            RoleVo vo = new RoleVo();
                            BeanUtils.copyProperties(r, vo);
                            return vo;
                        })
                .collect(Collectors.toList());
    }
}
