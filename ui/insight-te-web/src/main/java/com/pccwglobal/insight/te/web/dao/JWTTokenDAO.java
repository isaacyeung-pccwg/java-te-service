package com.pccwglobal.insight.te.web.dao;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JWTTokenDAO {
	
	private final Logger logger = LoggerFactory.getLogger(JWTTokenDAO.class);
	//private final String ADD_TOKEN = "INSERT INTO tblTYKTokenSession (USERNAME, TYK_TOKEN, EXPIRY_TIME) VALUES (?, ?, DATE_ADD(now(), INTERVAL 1 MINUTE))";
	private final String ADD_TOKEN = "INSERT INTO tblTYKTokenSession (USERNAME, TYK_TOKEN, EXPIRY_TIME, CREATED_DATE, CREATED_BY) VALUES (?, ?, now(), now(), 'sys')";
	private final String GET_VALID_TOKEN = "SELECT TYK_TOKEN FROM tblTYKTokenSession WHERE USERNAME = ? AND DATE_ADD(EXPIRY_TIME, INTERVAL 60 MINUTE) > now() ORDER BY EXPIRY_TIME DESC LIMIT 1";
	
	Connection conn;
	
	public JWTTokenDAO(Connection conn) {
		this.conn = conn;
	}
	
	/*public void close() throws SQLException {
		try {
			if ( this.conn != null )
				this.conn.close();
		} catch (SQLException sqle) {
			throw new SQLException(sqle.getMessage());
		}
	}*/
	
	public void addToken(String token, String username) {
		
		PreparedStatement stmt = null;
		
		try {
			stmt = conn.prepareStatement(ADD_TOKEN);
			stmt.setString(1, username);			
			stmt.setString(2, token);
			stmt.executeUpdate();
		} catch (Exception e) {
			logger.info("TE Insert Error : {}", e.getMessage());
		} finally {
			try {
				if ( stmt != null)
					stmt.close();
			} catch (Exception e) {
				logger.info("TE Close Stmt/RS Error : {}", e.getMessage());
			}
		}
		
		
	}
	
	public String getValidToken(String username) {
		
		PreparedStatement stmt = null;
		ResultSet rs = null;
		
		try {
			stmt = conn.prepareStatement(GET_VALID_TOKEN);
			stmt.setString(1, username);			
			rs = stmt.executeQuery();
			if ( rs.next() ) {
				return rs.getString(1);	
			}
		} catch (Exception e) {
			logger.info("TE Get Token Error : {}", e.getMessage());
		} finally {
			try {
				if ( rs != null )
					rs.close();
				if ( stmt != null)
					stmt.close();
			} catch (Exception e) {
				logger.info("TE Close Stmt/RS Error : {}", e.getMessage());
			}
		}
		return null;
		
		
	}
}