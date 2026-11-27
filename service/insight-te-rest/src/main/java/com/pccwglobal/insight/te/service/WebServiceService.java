package com.pccwglobal.insight.te.service;

import java.util.List;
import com.pccwglobal.insight.te.jdbc.mapper.WebService;
import com.pccwglobal.insight.te.jdbc.mapper.WebServiceDynamicSqlSupport;

public interface WebServiceService {

	  public List<WebService> getWebServiceListByUser(String user);
	  
	  public String getUsername(String token);

}
