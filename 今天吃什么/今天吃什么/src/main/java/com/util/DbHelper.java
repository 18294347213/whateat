package com.util;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

public class DbHelper {
	private static Connection conn = null;
	private Statement stmt = null;
	private PreparedStatement pstmt =null;

	/**
	 * 获得数据库的连接对象
	 * 
	 * @return 数据库连接对象Connection
	 * @throws SQLException 
	 */
	public static Connection getConnection() throws SQLException {
	    if (conn == null || conn.isClosed()) {
	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            conn = DriverManager.getConnection(
	                    "jdbc:mysql://localhost:3306/whattoeat?useSSL=false&serverTimezone=UTC", "root", "123456");
	            if (conn != null) {
	                System.out.println("数据库连接成功！");
	            } else {
	                System.out.println("数据库连接失败，conn为null！");
	            }
	        } catch (ClassNotFoundException e) {
	            System.out.println("数据库连接失败！");
	            e.printStackTrace();
	        } catch (SQLException e) {
	            System.out.println("数据库连接失败！");
	            e.printStackTrace();
	        }
	    }
	    if (conn == null) {
	        throw new SQLException("无法建立数据库连接");
	    }
	    return conn;
	}
	
	
	//Add , Del ,Update
	
	public int executeUpdate(String sql){
		int result = 0;
		try {
			conn = getConnection();
			stmt = conn.createStatement();
			result = stmt.executeUpdate(sql);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return result;	
	}
	
	public int executeTrans(List<String> sqlList) {
		int result = 0;
		try {
			conn = getConnection();
			conn.setAutoCommit(false);
			stmt = conn.createStatement();
			
			 for(String item:sqlList) {
				 result += stmt.executeUpdate(item);
			 }
			 conn.commit();
		}catch(Exception e) {
			result = 0;
			try {
				conn.rollback();
			}catch(Exception e1) {
				e1.printStackTrace();
			}
			e.printStackTrace();
		}
		return result;
	}
	
	public int executeUpdate(String sql,Object... obj){
		int result = 0;
		try {
			conn = getConnection();
			pstmt =  conn.prepareStatement(sql);
			for(int i = 0; i<obj.length;i++) {
				pstmt.setObject(i+1, obj[i]);
			}
			result = pstmt.executeUpdate(sql);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return result;	
	}
	
	
	public ResultSet executeQuery(String sql){
		ResultSet rs = null;
		try {
			conn = getConnection();
			stmt = conn.createStatement();
			rs = stmt.executeQuery(sql);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rs;	
	}
	
	public ResultSet executeQuery(String sql,Object... obj){
		ResultSet rs = null;
		try {
			conn = getConnection();
			pstmt = conn.prepareStatement(sql);
			for(int i=0; i<obj.length;i++) {
				pstmt.setObject(i+1, obj[i]);
			}
			rs =  pstmt.executeQuery(sql);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return rs;	
	}
	
	
	public Object getScalar(String sql) {
		Object result = null;
		ResultSet rs = null;
		
		try {
			conn = getConnection();
			rs = executeQuery(sql);
			if(rs.next()) {
				result = rs.getObject(1);
			}
		}catch(Exception ex) {
			ex.printStackTrace();
		}
		return result;
	}
	
	public  Object getScalar(String sql,Object... obj){
		Object result = null;
		ResultSet rs = null;
		
		try {
			conn = getConnection();
			pstmt = conn.prepareStatement(sql);
			for(int i=0; i<obj.length;i++) {
				pstmt.setObject(i+1, obj[i]);
			}
			rs =  pstmt.executeQuery(sql);
			
			if(rs.next()) {
				result = rs.getObject(1);
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return result;	
	}
	
	public int getIntScalar(String sql) {
		
		return Integer.parseInt(getScalar(sql).toString());
	}
	
	public int getIntScalar(String sql,Object... obj) {
		return Integer.parseInt(getScalar(sql,obj).toString());
	}
	
	public double getDoubleScalar(String sql) {
		return 	Double.parseDouble(getScalar(sql).toString());
	}
	
	
	public void close() {
		try {
			if(stmt != null) stmt.close();
			if(pstmt != null) pstmt.close();
			if(conn != null) conn.close();
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
}