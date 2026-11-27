package com.pccwglobal.insight.te.jdbc.mapper;

import java.io.Serializable;

public class RoleWebRscRel {
	
	private Integer webResourceID;
	
	private Integer roleID;
	
	private Integer state;
	
	public Integer getID() {
		return webResourceID;
	}
		  
	public void setwebResourceID (Integer webResourceID) {
		this.webResourceID = webResourceID;  
	}
	
	public Integer getroleID() {
		return roleID;
	}
	
	public void roleID(Integer roleID) {
		this.roleID = roleID;
	}
	
	public Integer State() {
		return state;
	}
	
	public void setState(Integer state) {
		this.state = state;
	}
	
}