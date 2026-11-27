package com.pccwglobal.insight.te.web.config;

import com.pccwglobal.insight.te.web.servlet.Wso2ProxyServlet;
import com.pccwglobal.insight.te.web.servlet.TYKProxyServlet;

import org.mitre.dsmiley.httpproxy.ProxyServlet;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class ServletRegistration {

  @Value("${apiServletUrlMappings}")
  private String apiServletUrlMappings;

  @Value("${apiServleEnable}")
  private String apiServletEnable;

  @Value("${apiPathMapping}")
  private String apiPathMapping;

  @Value("${devMode}")
  private String devMode;

  @Value("${apiToken}")
  private String apiToken;

  @Value("${apiServer}")
  private String apiServer;
  
	@Value("${tyk.app.te.gw-uri}")
    private String tykGWURL; //https://api.test.corp.consoleconnect.com/billingplatform   
	
    @Value("${tyk.app.te.oauth-token-uri}")
    private String tokenURL; // = "https://auth.test.consoleconnect.com/oauth/token";
   
    @Value("${tyk.app.te.client-id}")
    private String clientId; // = "xZjExfflQ8mE4U8MwQYCY3xutK4hmlZS";
    
    @Value("${tyk.app.te.client-secret}")
    private String clientSecret;// = "TfF33myv60Zf7rBFCs4C-Mn75N-yFpN9AzFgIkv_RscpFfSnCjDNO4zg11epI_Fd";
    
    @Value("${tyk.app.te.audience}")
    private String audience ;//= "api.test.corp.consoleconnect.com";	

  @Bean
  public ServletRegistrationBean<ProxyServlet> servletRegistrationBean(){
    //ServletRegistrationBean servletRegistrationBean = new ServletRegistrationBean(new Wso2ProxyServlet(), "/restful/app/*", "/restful/esb/*");
    ServletRegistrationBean servletRegistrationBean = new ServletRegistrationBean(new TYKProxyServlet(), "/restful/app/*", "/restful/esb/*");
	servletRegistrationBean.addInitParameter(ProxyServlet.P_LOG, "true");

	//WSO2 Require Parameters
	//servletRegistrationBean.addInitParameter("targetUri", apiServer);
	servletRegistrationBean.addInitParameter("apiToken", apiToken);

	//TYK Require Parameters
    servletRegistrationBean.addInitParameter("targetUri", tykGWURL);
    servletRegistrationBean.addInitParameter("tykGWURL", tykGWURL);
    servletRegistrationBean.addInitParameter("tokenURL", tokenURL);
    servletRegistrationBean.addInitParameter("clientId", clientId);
    servletRegistrationBean.addInitParameter("clientSecret", clientSecret);
    servletRegistrationBean.addInitParameter("audience", audience);
    return servletRegistrationBean;
  }
}
