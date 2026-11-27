package com.pccwglobal.insight.te.client;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;

public class TykRestClient {
	private static final Logger logger = LoggerFactory.getLogger(TykRestClient.class);
  
  private ObjectMapper objectMapper = new ObjectMapper();
  private RestTemplate restTemplate = new RestTemplate(getClientHttpRequestFactory());

  private String apiGwUrl;
  private String tokenUrl;
  private String clientId;
  private String clientSecret;
  private String audience;
  private String personUuid;

  private OpenIDConnectClient openIDConnectClient = null;

  public TykRestClient(
      String apiGwUrl, String tokenUrl, String clientId, String clientSecret, String audience, String personUuid) {
    this.apiGwUrl = apiGwUrl;
    this.tokenUrl = tokenUrl;
    this.clientId = clientId;
    this.clientSecret = clientSecret;
    this.audience = audience;
    this.personUuid = personUuid;
    this.openIDConnectClient = new OpenIDConnectClient(tokenUrl, clientId, clientSecret, audience, personUuid);
  }
  
  public TykRestClient(String apiGwUrl, String tokenUrl, String clientId, String clientSecret, String audience) {
	    this.apiGwUrl = apiGwUrl;
	    this.tokenUrl = tokenUrl;
	    this.clientId = clientId;
	    this.clientSecret = clientSecret;
	    this.audience = audience;
	    this.openIDConnectClient = new OpenIDConnectClient(tokenUrl, clientId, clientSecret, audience);
	  }  

  public TykRestClient(String apiGwUrl, String tokenUrl, String clientId, String clientSecret) {
    this.apiGwUrl = apiGwUrl;
    this.tokenUrl = tokenUrl;
    this.clientId = clientId;
    this.clientSecret = clientSecret;
    this.openIDConnectClient = new OpenIDConnectClient(tokenUrl, clientId, clientSecret);
  }

  private HttpComponentsClientHttpRequestFactory getClientHttpRequestFactory() {
	PoolingHttpClientConnectionManager connManager = new PoolingHttpClientConnectionManager();
	  	connManager.setMaxTotal(50);
	    connManager.setValidateAfterInactivity(2000); // 2 seconds
	    
	CloseableHttpClient httpClient =
	        HttpClientBuilder.create()
	            .setConnectionManager(connManager)
	            .evictIdleConnections(30, TimeUnit.SECONDS)
	            .evictExpiredConnections()
	            .build();    
    HttpComponentsClientHttpRequestFactory clientHttpRequestFactory =
        new HttpComponentsClientHttpRequestFactory(httpClient);
    // TODO: config value in yaml
    clientHttpRequestFactory.setConnectTimeout(60000);
    clientHttpRequestFactory.setReadTimeout(60000);
    return clientHttpRequestFactory;
  }

  public HttpHeaders getHeaders() {
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);
    headers.set("Authorization", "Bearer " + openIDConnectClient.getAccessToken());
    return headers;
  }

  public ResponseEntity<String> getRes(
      String path, Map<String, String> uriVariables, MultiValueMap<String, String> params)
      throws RestClientException {
    HttpEntity<String> entity = new HttpEntity<>("", getHeaders());
    String url =
        UriComponentsBuilder.fromHttpUrl(apiGwUrl + "/" + path)
            .queryParams(params)
            .buildAndExpand(uriVariables)
            .toUriString();
    return restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
  }
  
  public ResponseEntity<String> postRes(
	      String path, Map<String, String> uriVariables, MultiValueMap<String, String> params, String existToken, String bodyJson)
	      throws RestClientException {
	  
	  	HttpHeaders headers = new HttpHeaders();
	    headers.setContentType(MediaType.APPLICATION_JSON);
	    headers.set("Authorization", "Bearer " + existToken);
	    
	  	HttpEntity<String> entity = new HttpEntity<>(bodyJson, headers);
	    String url =
	        UriComponentsBuilder.fromHttpUrl(apiGwUrl + "/" + path)
	            .queryParams(params)
	            .buildAndExpand(uriVariables)
	            .toUriString();
	    return restTemplate.exchange(url, HttpMethod.POST, entity, String.class);
	  }
  
  public ResponseEntity<String> postRes(
	      String path, Map<String, String> uriVariables, MultiValueMap<String, String> params, Map<String, String> extraHeaders, String bodyJson)
	      throws RestClientException {
	  
	  	HttpHeaders httpHeaders = getHeaders();
	  	if (extraHeaders != null) {
	        for (Map.Entry<String, String> entry : extraHeaders.entrySet()) {
	            httpHeaders.set(entry.getKey(), entry.getValue()); // replace if exists
	        }
	    }
	    HttpEntity<String> entity = new HttpEntity<>(bodyJson, httpHeaders);
	    String url =
	        UriComponentsBuilder.fromHttpUrl(apiGwUrl + "/" + path)
	            .queryParams(params)
	            .buildAndExpand(uriVariables)
	            .toUriString();
	    return restTemplate.exchange(url, HttpMethod.POST, entity, String.class);
	  }  
  
  public ResponseEntity<String> putRes(
      String path, Map<String, String> uriVariables, MultiValueMap<String, String> params,	 String bodyJson)
      throws RestClientException {
    HttpEntity<String> entity = new HttpEntity<>(bodyJson, getHeaders());
    String url =
        UriComponentsBuilder.fromHttpUrl(apiGwUrl + "/" + path)
            .queryParams(params)
            .buildAndExpand(uriVariables)
            .toUriString();
    return restTemplate.exchange(url, HttpMethod.PUT, entity, String.class);
  }

  public String getApiGwUrl() {
    return apiGwUrl;
  }

  public void setApiGwUrl(String apiGwUrl) {
    this.apiGwUrl = apiGwUrl;
  }

  public String getTokenUrl() {
    return tokenUrl;
  }

  public void setTokenUrl(String tokenUrl) {
    this.tokenUrl = tokenUrl;
  }

  public String getClientId() {
    return clientId;
  }

  public void setClientId(String clientId) {
    this.clientId = clientId;
  }

  public String getClientSecret() {
    return clientSecret;
  }

  public void setClientSecret(String clientSecret) {
    this.clientSecret = clientSecret;
  }

  public String getAudience() {
    return audience;
  }

  public void setAudience(String audience) {
		this.audience = audience;
  }	
  
  public String getPersonUuid() {
    return personUuid;
  }

  public void setPersonUuid(String personUuid) {
		this.personUuid = personUuid;
  }	  

}
