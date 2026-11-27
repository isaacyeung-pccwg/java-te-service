package com.pccwglobal.insight.te.web.client;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class OAuthClientImpl implements OAuthClient{
	
	private static final Logger logger = LoggerFactory.getLogger(OAuthClientImpl.class);
	
	private TykRestClient tykRestClient = null;
	
	@Value("${tyk.app.te.gw-uri}")
    private String tykGWURL; //https://api.test.corp.consoleconnect.com/billingplatform 
	
    @Value("${tyk.app.te.oauth-token-uri}")
    private String tokenUrl; // = "https://auth.test.consoleconnect.com/oauth/token";
   
    @Value("${tyk.app.te.client-id}")
    private String clientId; // = "xZjExfflQ8mE4U8MwQYCY3xutK4hmlZS";
    
    @Value("${tyk.app.te.client-secret}")
    private String clientSecret;// = "TfF33myv60Zf7rBFCs4C-Mn75N-yFpN9AzFgIkv_RscpFfSnCjDNO4zg11epI_Fd";
    
    @Value("${tyk.app.te.audience}")
    private String audience ;//= "api.test.corp.consoleconnect.com";
	
    @Override
    public void getToken() {
    	this.tykRestClient = new TykRestClient(tykGWURL, tokenUrl, clientId, clientSecret, audience);

    }
}

