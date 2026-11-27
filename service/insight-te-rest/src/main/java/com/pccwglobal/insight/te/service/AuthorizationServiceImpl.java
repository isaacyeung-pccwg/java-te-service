package com.pccwglobal.insight.te.service;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.util.MultiValueMap;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.http.ResponseEntity;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import com.pccwglobal.insight.te.client.TykRestClient;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Component
public class AuthorizationServiceImpl implements AuthorizationService {
	
    public static final String CACHE_KEY = "isAuthorized";
    private final Logger logger = LoggerFactory.getLogger(this.getClass());	
	
	private TykRestClient tykRestClient = null;
	
	@Value("${tyk.base-uri}")
    private String tykeBaseUri;  
	
    @Value("${tyk.app.te.oauth-token-uri}")
    private String tokenURL;
   
    @Value("${tyk.app.te.client-id}")
    private String clientId;
    
    @Value("${tyk.app.te.client-secret}")
    private String clientSecret;
    
    @Value("${tyk.app.te.audience}")
    private String audience ;
    
    @Value("${tyk.app.bond-common.authorization-api}")
    private String authAPI;

    @Override
    public String isAuthorized(String method, String uri, String token) {

        
        if ( tykRestClient == null ) {
        	this.tykRestClient = new TykRestClient(tykeBaseUri, tokenURL, clientId, clientSecret, audience);
        }
        
        JSONObject bodyJson = new JSONObject();
        bodyJson.put("method", method);
        bodyJson.put("uri", uri);
        
        Map<String, String> uriVariables = new HashMap<>();
        MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
        params.add("requireUsername", "Y");

    	ResponseEntity<String> result = this.tykRestClient.postRes(authAPI, uriVariables, params, token, bodyJson.toString().replace("\\/", "/"));
    	if ( result != null ) {
        	JSONParser parser = new JSONParser();
    		try {
    			JSONObject json = (JSONObject) parser.parse(result.getBody());
                String username = (String)json.get("username");
                return username;
    		} catch (ParseException pe) {
        		logger.error("PE Exception : {}", pe.getMessage());
        	}
        }
    	
    	return null;

    }
}
