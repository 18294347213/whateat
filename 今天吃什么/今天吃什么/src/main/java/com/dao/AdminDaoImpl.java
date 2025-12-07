package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.util.DbHelper;

public class AdminDaoImpl implements AdminDao{

	//用于登录，参数为管理员的用户名和密码，然后去数据库匹配是否有该管理员
	@Override
	public boolean getAdministratorBean(String administratorName, String administratorPassword) {
		Connection conn = null;
        PreparedStatement pstmt = null;
        DbHelper db = new DbHelper();
        ResultSet rs = null;
        try {
            // 获取数据库连接
            conn = DbHelper.getConnection();

            // 查询 SQL
            String sql = "SELECT * FROM administrator WHERE administratorName = ? AND administratorPassword = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, administratorName);
            pstmt.setString(2, administratorPassword);

            // 执行查询
            rs = pstmt.executeQuery();

            // 如果查询结果不为空，则验证成功
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            // 关闭资源
        	db.close();
        }
    }

}
