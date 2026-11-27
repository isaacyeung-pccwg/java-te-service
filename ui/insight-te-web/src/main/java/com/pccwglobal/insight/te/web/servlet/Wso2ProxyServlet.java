package com.pccwglobal.insight.te.web.servlet;

import org.slf4j.Logger;

import org.slf4j.LoggerFactory;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import com.pccwglobal.insight.te.web.client.OAuthClient;
import com.pccwglobal.insight.te.web.client.TykRestClient;
import com.pccw.insight2.jwt.common.JwtConstant;
import org.apache.commons.lang3.StringUtils;
import org.apache.http.HttpRequest;
import org.mitre.dsmiley.httpproxy.ProxyServlet;
import org.springframework.http.HttpHeaders;
import com.auth0.jwt.JWT;
import com.auth0.jwt.exceptions.JWTDecodeException;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.Claim;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Base64;
import java.util.Map;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import javax.crypto.spec.SecretKeySpec;
import java.security.Key;
import com.pccw.insight2.jwt.dao.ConnectionManager;
import java.sql.Connection;
import java.sql.SQLException;
import com.pccwglobal.insight.te.web.dao.JWTTokenDAO;

public class Wso2ProxyServlet extends ProxyServlet {
	
	private final Logger logger = LoggerFactory.getLogger(Wso2ProxyServlet.class);

	private String oAuthToken;
  
	private TykRestClient tykRestClient = null;
	
	private String tykGWURL; //https://api.test.corp.consoleconnect.com/billingplatform 
	
	private String tokenURL; // = "https://auth.test.consoleconnect.com/oauth/token";
	 
	private String clientId; // = "xZjExfflQ8mE4U8MwQYCY3xutK4hmlZS";
	  
	private String clientSecret;// = "TfF33myv60Zf7rBFCs4C-Mn75N-yFpN9AzFgIkv_RscpFfSnCjDNO4zg11epI_Fd";
	  
	private String audience ;//= "api.test.corp.consoleconnect.com";  
	
	@Override
	public void init() throws ServletException {
		super.init();

		oAuthToken = getConfigParam("apiToken");
		tykGWURL = getConfigParam("tykGWURL");
		tokenURL = getConfigParam("tokenURL");
		clientId = getConfigParam("clientId");
		clientSecret = getConfigParam("clientSecret");
		audience = getConfigParam("audience");
    
	}

	@Override
	protected void copyRequestHeaders(HttpServletRequest servletRequest, HttpRequest proxyRequest) {
		super.copyRequestHeaders(servletRequest, proxyRequest);
    
		//Pass Token to WSO2
		if (StringUtils.isNotEmpty(oAuthToken)) {
			proxyRequest.addHeader("Authorization", String.format("Bearer %s", oAuthToken));
		}

		HttpSession session = servletRequest.getSession();
		String userKey = (String)session.getAttribute(JwtConstant.JWT_REMOTE_USER);
		if (StringUtils.isNotEmpty(userKey)) {
			proxyRequest.addHeader("userkey", userKey);
		}
		
		String username = (String)session.getAttribute(JwtConstant.JWT_REMOTE_USER_LOGIN);
		if (StringUtils.isNotEmpty(username)) {
			proxyRequest.addHeader("username", username);
		}
		
		Connection conn = null;
		
		try {
			conn = ConnectionManager.getConnection();
			JWTTokenDAO dao = new JWTTokenDAO(conn);
			
			String existToken = dao.getValidToken(username);
			
			if ( existToken == null ) {
				tykRestClient = new TykRestClient(tykGWURL, tokenURL, clientId, clientSecret, audience);
				HttpHeaders header = this.tykRestClient.getHeaders();
				
				String tykToken = (String)header.getFirst("Authorization");
				
				proxyRequest.addHeader("Authorization", tykToken);
				
				tykToken = tykToken.replace("Bearer ", "");
				tykToken = tykToken.replace("bearer ", "");
				
				dao.addToken(tykToken, username);
			} else {
				
				//Pass Token to TYK
				//proxyRequest.addHeader("Authorization", String.format("Bearer %s", existToken));
			}
			
		} catch (Exception e ) {
			logger.error("TE Exception : {}", e.getMessage());
		} finally {
			try {
				if ( conn != null )
					conn.close();
			} catch (SQLException sqle) {
				logger.error("TE DB Close Connection Exception : {}", sqle.getMessage());
			}
		}

		
	}
}
