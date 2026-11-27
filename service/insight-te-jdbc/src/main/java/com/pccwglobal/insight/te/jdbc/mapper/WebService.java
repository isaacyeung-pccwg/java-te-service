package com.pccwglobal.insight.te.jdbc.mapper;

import java.io.Serializable;

public class WebService {
	
	private Integer ID;
	
	private String method;
	
	private String URI;
	
	private Boolean isActive;
	
	private Boolean allow_Wildcard;
	
	private Boolean require_Auth;
	
	public Integer getID() {
		return ID;
	}
		  
	public void setID(Integer ID) {
		this.ID = ID;  
	}
	
	public String getMethod() {
		return method;
	}
	
	public void setMethod(String method) {
		this.method = method;
	}
	
	public String getURI() {
		return URI;
	}
	
	public void setURI(String URI) {
		this.URI = URI;
	}
	
	public Boolean getIsActive() {
		return isActive;
	}
	
	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}
	
	public Boolean getallow_Wildcard() {
		return allow_Wildcard;
	}
	
	public void setAllow_Wildcard(Boolean allow_Wildcard) {
		this.allow_Wildcard = allow_Wildcard;
	}
	
	public Boolean getRequire_Auth() {
		return require_Auth;
	}
	
	public void setRequire_Auth(Boolean require_Auth) {
		this.require_Auth = require_Auth;
	}	
	
}