package com.pccwglobal.insight.te.filter;

import com.pccwglobal.insight.te.service.AuthorizationService;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.json.simple.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.HttpClientErrorException;

import java.util.Enumeration;

@Component
public class RequestFilter implements Filter {
	
	private final Logger logger = LoggerFactory.getLogger(RequestFilter.class);
	
	final AuthorizationService authorizationService;		
	
	public RequestFilter(AuthorizationService authorizationService) {
		this.authorizationService = authorizationService;
	}	

	@Override
	public void doFilter(
	      ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain)
	      throws IOException, ServletException {
	    HttpServletRequest request = (HttpServletRequest) servletRequest;
	    HttpServletResponse response = (HttpServletResponse) servletResponse;
	    RequestWrapper reqWrapper = new RequestWrapper(request);
	
	    String url = request.getRequestURI();
	    String method = request.getMethod();
	    String authorization = request.getHeader("authorization");
	    
	    String token = extractJWT(request);
	    String username = null;
	    	    
	    if ( token != null ) {
		    logger.debug("TE authorization come from TYK");
		    try {
		    	username = authorizationService.isAuthorized(method, url, token);
		    } catch (HttpClientErrorException.Unauthorized ex ) {
	        	logger.error("Unauthorized! Status: {}, Body: {}", ex.getStatusCode(), ex.getResponseBodyAsString());
	        	response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "USER IS NOT AUTHORIZATION TO CALl THE API");
	        	return;
	    	} catch (Exception e) {
	    		logger.error("TE Authorization Error : {}", e.getMessage());
	    		response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Authorization service error");
	    	    return;
	    	}
		    reqWrapper.putHeader("username", username);
			
		    filterChain.doFilter(reqWrapper, servletResponse);		     

	    } else {
	    	logger.debug("TE authorization come from WSO2");
	    	filterChain.doFilter(servletRequest, servletResponse);		
	    }
	    


	}
	
	public String extractJWT(HttpServletRequest request) {
        String bearerToken = request.getHeader(HttpHeaders.AUTHORIZATION);
        if (StringUtils.isNotBlank(bearerToken) && StringUtils.startsWith(bearerToken,"Bearer")) {
            return bearerToken.substring(7);
        }
        return null;
    }
  
}
