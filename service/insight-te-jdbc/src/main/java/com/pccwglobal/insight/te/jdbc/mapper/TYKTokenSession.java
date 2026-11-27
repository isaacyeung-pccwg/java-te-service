package com.pccwglobal.insight.te.jdbc.mapper;

import java.io.Serializable;
import java.util.Date;
import java.time.LocalDateTime;

public class TYKTokenSession {
	
	private Integer ID;
	
	private String username;
	
	private String token;
	
	private LocalDateTime expiryTime;
	
	public Integer getID() {
		return ID;
	}
		  
	public void setID(Integer ID) {
		this.ID = ID;  
	}
	
	public String getUsername() {
		return username;
	}
	
	public void setUsername(String username) {
		this.username = username;
	}
	
	public String getToken() {
		return token;
	}
	
	public void setToken(String token) {
		this.token = token;
	}
	
	public LocalDateTime getExpiryTime() {
		return expiryTime;
	}
	
	public void setExpiryTime(LocalDateTime expiryTime) {
		this.expiryTime = expiryTime;
	}
	
	
}