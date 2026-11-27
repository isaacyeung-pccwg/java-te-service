package com.pccwglobal.insight.te.service;


import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import com.pccwglobal.insight.te.jdbc.mapper.WebServiceDynamicSqlSupport;
import com.pccwglobal.insight.te.jdbc.mapper.WebServiceMapper;
import com.pccwglobal.insight.te.jdbc.mapper.WebService;
import com.pccwglobal.insight.te.jdbc.mapper.RoleWebRscRelDynamicSqlSupport;
import com.pccwglobal.insight.te.jdbc.mapper.RoleWebRscRelMapper;
import com.pccwglobal.insight.te.jdbc.mapper.RoleWebRscRel;
import com.pccwglobal.insight.te.jdbc.mapper.RoleDynamicSqlSupport;
import com.pccwglobal.insight.te.jdbc.mapper.RoleMapper;
import com.pccwglobal.insight.te.jdbc.mapper.Role;
import com.pccwglobal.insight.te.jdbc.mapper.UserDynamicSqlSupport;
import com.pccwglobal.insight.te.jdbc.mapper.UserRoleRelDynamicSqlSupport;
import com.pccwglobal.insight.te.jdbc.mapper.TYKTokenSession;
import com.pccwglobal.insight.te.jdbc.mapper.TYKTokenSessionDynamicSqlSupport;
import com.pccwglobal.insight.te.jdbc.mapper.TYKTokenSessionMapper;
import java.util.stream.Collectors;
import java.util.Collections;
import java.util.Optional;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import org.apache.ibatis.session.SqlSession;
import org.mybatis.dynamic.sql.SortSpecification;
import org.mybatis.dynamic.sql.render.RenderingStrategies;
import org.mybatis.dynamic.sql.select.render.SelectStatementProvider;
import org.mybatis.dynamic.sql.where.WhereApplier;

import static org.mybatis.dynamic.sql.SqlBuilder.and;
import static org.mybatis.dynamic.sql.SqlBuilder.equalTo;
import static org.mybatis.dynamic.sql.SqlBuilder.isBetween;
import static org.mybatis.dynamic.sql.SqlBuilder.isEqualTo;
import static org.mybatis.dynamic.sql.SqlBuilder.isGreaterThan;
import static org.mybatis.dynamic.sql.SqlBuilder.isGreaterThanOrEqualTo;
import static org.mybatis.dynamic.sql.SqlBuilder.isIn;
import static org.mybatis.dynamic.sql.SqlBuilder.isInCaseInsensitive;
import static org.mybatis.dynamic.sql.SqlBuilder.isInWhenPresent;
import static org.mybatis.dynamic.sql.SqlBuilder.isNotInCaseInsensitive;
import static org.mybatis.dynamic.sql.SqlBuilder.isNotNull;
import static org.mybatis.dynamic.sql.SqlBuilder.isNull;
import static org.mybatis.dynamic.sql.SqlBuilder.multiply;
import static org.mybatis.dynamic.sql.SqlBuilder.or;
import static org.mybatis.dynamic.sql.SqlBuilder.selectDistinct;
import static org.mybatis.dynamic.sql.SqlBuilder.sortColumn;
import static org.mybatis.dynamic.sql.SqlBuilder.stringConstant;
import static org.mybatis.dynamic.sql.select.SelectDSL.select;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class WebServiceServiceImpl implements WebServiceService {

	private WebServiceMapper webServiceMapper;
	private RoleWebRscRelMapper roleWebRscRelMapper;
	private RoleMapper roleMapper;
	private TYKTokenSessionMapper tokenSessionMapper;
    private SqlSession sqlSession;
    
    private final Logger log = LoggerFactory.getLogger(this.getClass());
    
    public WebServiceServiceImpl(SqlSession sqlSession) {
    	this.sqlSession = sqlSession;
    }
  
    @Override
	public List<WebService> getWebServiceListByUser(String username) {

		if (username == null) {
			return Collections.emptyList();
		}
		
		/*List<Role> roles = getRoleMapper().selectMany(
			s -> select(RoleDynamicSqlSupport.role.allColumns())
				.from(RoleDynamicSqlSupport.role)
				.where()
				.build()
				.render(RenderingStrategies.MYBATIS3));*/
				
	    /*List<Role> roles = getRoleMapper().select(
	    		s -> s.leftJoin(UserRoleRelDynamicSqlSupport.userRoleRel)
	                        .on(RoleDynamicSqlSupport.ROLE_ID, equalTo(UserRoleRelDynamicSqlSupport.ROLE_ID))
	                        .leftJoin(UserDynamicSqlSupport.user)
	                        .on(UserRoleRelDynamicSqlSupport.USER_ID, equalTo(UserDynamicSqlSupport.USER_ID))
	                        .where(UserDynamicSqlSupport.LOGIN_NAME, isEqualTo(username))
	                        .and(UserDynamicSqlSupport.STATE, isEqualTo("Active"))
	                        .and(UserRoleRelDynamicSqlSupport.STATE, isEqualTo("Active"))
	                        .and(RoleDynamicSqlSupport.STATE, isEqualTo("Active")).stream()
                .collect(Collectors.toList());*/
		
		SelectStatementProvider statement =
				select(WebServiceDynamicSqlSupport.webService.allColumns())
				.from(WebServiceDynamicSqlSupport.webService)
                .leftJoin(RoleWebRscRelDynamicSqlSupport.roleWebRscRel)
                .on(WebServiceDynamicSqlSupport.ID, equalTo(RoleWebRscRelDynamicSqlSupport.webResourceID))
        		.leftJoin(UserRoleRelDynamicSqlSupport.userRoleRel)
        		.on(RoleWebRscRelDynamicSqlSupport.roleID, equalTo(UserRoleRelDynamicSqlSupport.ROLE_ID))
        		.leftJoin(UserDynamicSqlSupport.user)
        		.on(UserRoleRelDynamicSqlSupport.USER_ID, equalTo(UserDynamicSqlSupport.USER_ID))
        		.where(UserDynamicSqlSupport.LOGIN_NAME, isEqualTo(username))
        		.and(UserRoleRelDynamicSqlSupport.STATE, isEqualTo("Active"))
        		.and(UserDynamicSqlSupport.STATE, isEqualTo("Active"))
        		.and(RoleWebRscRelDynamicSqlSupport.state, isEqualTo(1))
                .build()
                .render(RenderingStrategies.MYBATIS3);
		
		//List<RoleWebRscRel> roles = getRoleWebRscRelMapper().selectMany(statement);
		
		/*List<RoleWebRscRel> roles = getRoleWebRscRelMapper().select(
				s -> s.lefJoin(UseRoleRelDynamicSqlSupport.userRoleRel)
						.on(RoleWebRscRelDynamicSqlSupport.roleID, equalTo(UserRoleRelDynamicSqlSupport.ROLE_ID))
						.leftJoin
                .from(RoleWebRscRelDynamicSqlSupport.roleWebRscRel)
                .where(RoleWebRscRelDynamicSqlSupport.webResourceID, isEqualTo(168295), and(RoleWebRscRelDynamicSqlSupport.roleID, isEqualTo(1)))
                .build()
                .render(RenderingStrategies.MYBATIS3));*/
		
		//log.info("Result : {}", roles);
		//log.info("No. of Roles : {}", roles.size());
		
		List<WebService> webResources = getWebServiceMapper().selectMany(statement);
		//log.info("No. of WebResources : {}", webResources.size());
		
		return webResources;
		
		/*return getWebServiceMapper()
        .selectMany(
        		select(WebServiceDynamicSqlSupport.webService.allColumns())
                .from(WebServiceDynamicSqlSupport.webService)
                .where(WebServiceDynamicSqlSupport.ID, isEqualTo(168295))
                .build()
                .render(RenderingStrategies.MYBATIS3));*/

	}
    
    public String getUsername(String token) {
    	if ( token == null) {
    		return null;
    	}
    	
    	//ZoneId zoneId = ZoneId.of("Asia/Hong_Kong");
    	//ZonedDateTime currentDateTimeInZone = ZonedDateTime.now(zoneId);
    	Instant now = Instant.now();
    	//log.info("Current Date and Time : {} " + now);
    	
    	//LocalDateTime oneMinuteEarlier = LocalDateTime.ofInstant(now.minusSeconds(300), ZoneId.systemDefault());
    	
    	LocalDateTime oneHourEarlier = LocalDateTime.ofInstant(now.minusSeconds(36000), ZoneId.systemDefault());
    	
    	SelectStatementProvider statement =
				select(TYKTokenSessionDynamicSqlSupport.tokenSession.allColumns())
				.from(TYKTokenSessionDynamicSqlSupport.tokenSession)
        		.where(TYKTokenSessionDynamicSqlSupport.token, isEqualTo(token))
        		.and(TYKTokenSessionDynamicSqlSupport.expiryTime, isGreaterThan(oneHourEarlier))
        		//.and(TYKTokenSessionDynamicSqlSupport.expiryTime, isLessThan(oneHourEarlier))
        		.orderBy(TYKTokenSessionDynamicSqlSupport.expiryTime.descending())
        		.limit(1)
                .build()
                .render(RenderingStrategies.MYBATIS3);
    	
    	TYKTokenSession tokenSession = getTYKTokenSessionMapper().selectOne(statement).orElse(null);
    	if ( tokenSession != null) {
    		log.info("TE TOKEN Session : {}", tokenSession.getUsername());
    		return tokenSession.getUsername();
    	} else {
    		log.info("TE NO TOKEN SESSION");
    	}
    	return null;
    	
    	
    }
	
    private WebServiceMapper getWebServiceMapper() {
        if (webServiceMapper == null) {	
        	webServiceMapper = sqlSession.getMapper(WebServiceMapper.class);
        }
        return webServiceMapper;
    }
    
    private RoleWebRscRelMapper getRoleWebRscRelMapper() {
        if (roleWebRscRelMapper == null) {
        	roleWebRscRelMapper = sqlSession.getMapper(RoleWebRscRelMapper.class);
        }
        return roleWebRscRelMapper;
    }
    
    private RoleMapper getRoleMapper() {
        if (roleMapper == null) {
        	roleMapper = sqlSession.getMapper(RoleMapper.class);
        }
        return roleMapper;
    }
    
    private TYKTokenSessionMapper getTYKTokenSessionMapper() {
        if (tokenSessionMapper == null) {
        	tokenSessionMapper = sqlSession.getMapper(TYKTokenSessionMapper.class);
        }
        return tokenSessionMapper;
    }    

}
