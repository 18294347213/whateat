package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;

import com.bean.UserBean;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.util.DbHelper;

public class UserDaoImpl implements UserDao {

    @Override
    public List<UserBean> getAllUsers() {
        List<UserBean> userList = new ArrayList<>();
        DbHelper db = new DbHelper();
        String sql = "SELECT username, foodlist, likes, Email FROM user"; // 查询所有字段
        ResultSet rs = db.executeQuery(sql);

        try {
            while (rs.next()) {
                UserBean user = new UserBean();
                user.setUsername(rs.getString("username")); // 获取用户名

                // 解析 JSON 格式的 foodlist
                String foodlistJson = rs.getString("foodlist");
                ObjectMapper objectMapper = new ObjectMapper();
                List<String> foodlist = objectMapper.readValue(foodlistJson, new TypeReference<List<String>>() {});
                user.setFoodlist(foodlist);

                user.setLikes(rs.getLong("likes")); // 获取点赞数
                user.setEmail(rs.getString("Email")); // 获取邮箱

                userList.add(user);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            db.close();
        }

        return userList;
    }

    @Override
	public boolean getUserBean(String userName, String uerPassword) {
		Connection conn = null;
        PreparedStatement pstmt = null;
        DbHelper db = new DbHelper();
        ResultSet rs = null;
        try {
            // 获取数据库连接
            conn = DbHelper.getConnection();

            // 查询 SQL
            String sql = "SELECT * FROM user WHERE userName = ? AND userPassword = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, userName);
            pstmt.setString(2, uerPassword);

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


    @Override
	public List<String> getFoodList(String username) {//获取食物列表所有
		String sql = "SELECT foodlist  FROM user WHERE username = ?;";
		DbHelper db = new DbHelper();
        try (Connection conn = DbHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            // 设置 SQL 参数
            pstmt.setString(1, username);
            // 执行查询
            ResultSet rs = pstmt.executeQuery();
         // 解析结果
            if (rs.next()) {
                String jsonFoodList = rs.getString("foodList");

                // 使用 Jackson 将 JSON 字符串解析为 List<Food>
                ObjectMapper mapper = new ObjectMapper();
                List<String> foodList = mapper.readValue(jsonFoodList, new TypeReference<List<String>>() {});
                return foodList;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }finally {
        	db.close();
        }
		return null;
    }




    public boolean addFood(String username, String foodName) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        DbHelper db = new DbHelper();

        try {
            conn = DbHelper.getConnection();
            String query = "SELECT foodlist FROM user WHERE username = ?";
            pstmt = conn.prepareStatement(query);
            pstmt.setString(1, username);
            rs = pstmt.executeQuery();

            JSONArray foodList = new JSONArray();
            if (rs.next()) {
                String foodListStr = rs.getString("foodlist");
                if (foodListStr != null && !foodListStr.trim().isEmpty()) {
                    foodList = new JSONArray(foodListStr);
                }
            }

            // 检查食物是否已存在
            if (foodList.toList().contains(foodName)) {
                return false; // 食物已存在
            }

            // 添加新食物
            foodList.put(foodName);

            // 更新数据库中的 foodlist
            String updateQuery = "UPDATE user SET foodlist = ? WHERE username = ?";
            pstmt = conn.prepareStatement(updateQuery);
            pstmt.setString(1, foodList.toString());
            pstmt.setString(2, username);
            int rowsUpdated = pstmt.executeUpdate();

            return rowsUpdated > 0; // 返回更新是否成功
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            // 关闭资源
            db.close();
        }
    }
    
    
    public String deleteFood(String foodName, String username) {
	    DbHelper db = new DbHelper();
	    try (Connection conn = DbHelper.getConnection()) {
	        // 构造删除指定食物的SQL语句
	        String deleteQuery = "UPDATE user SET foodlist = JSON_REMOVE(foodlist, JSON_UNQUOTE(JSON_SEARCH(foodlist, 'one', ?))) WHERE username = ?";
	        try (PreparedStatement updateStmt = conn.prepareStatement(deleteQuery)) {
	            updateStmt.setString(1, foodName);
	            updateStmt.setString(2, username);
	            int affectedRows = updateStmt.executeUpdate();

	            if (affectedRows > 0) {
	                return "success"; // 删除成功
	            } else {
	                return "failure"; // 删除失败
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	            return "failure";
	        }
	    } catch (SQLException e1) {
	        e1.printStackTrace();
	        return "failure";
	    } finally {
	        // 关闭资源
	        db.close();
	    }
	}
    
    
    public String editFood(String currentFoodName, String newFoodName, String username) {
		DbHelper db = new DbHelper();
        try (Connection conn = DbHelper.getConnection()) {
            // 检查新的食物名称是否已存在
            String checkQuery = "SELECT COUNT(*) FROM user WHERE username = ? AND JSON_SEARCH(foodlist, 'one', ?) IS NOT NULL";
            try (PreparedStatement checkStmt = conn.prepareStatement(checkQuery)) {
                checkStmt.setString(1, username);
                checkStmt.setString(2, newFoodName);
                ResultSet rs = checkStmt.executeQuery();
                if (rs.next() && rs.getInt(1) > 0) {
                    return "exists"; // 新的食物名称已存在
                }
            } catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				return "failure";
			} 
            // 更新食物名称
            String updateQuery = "UPDATE user SET foodlist = JSON_REPLACE(foodlist, JSON_UNQUOTE(JSON_SEARCH(foodlist, 'one', ?)), ?)WHERE username = ?";
            try (PreparedStatement updateStmt = conn.prepareStatement(updateQuery)) {
            	updateStmt.setString(1, currentFoodName);
                updateStmt.setString(2, newFoodName);
                updateStmt.setString(3, username);
                int affectedRows=updateStmt.executeUpdate();
                if (affectedRows > 0) {
                	return "success"; // 更新成功
                } else {
                	return "failure"; // 更新失败
            		}
            	} catch (Exception e) {
            e.printStackTrace();
            return "failure";
            	}
         
    } catch (SQLException e1) {
		// TODO Auto-generated catch block
		e1.printStackTrace();
		return "failure";
	}  finally {
        // 关闭资源
        db.close();
    }   
}
    
    @Override
    public boolean registerUser(String username, String password, String email) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        DbHelper db = new DbHelper();

        try {
            // 获取数据库连接
            conn = DbHelper.getConnection();

            // 检查用户名是否已存在
            String checkQuery = "SELECT * FROM user WHERE username = ?";
            pstmt = conn.prepareStatement(checkQuery);
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                // 用户名已存在
                return false;
            }

            // 插入新用户
            String insertQuery = "INSERT INTO user (username, userpassword, foodlist, likes, Email) VALUES (?, ?, ?, 0, ?)";
            pstmt = conn.prepareStatement(insertQuery);
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            pstmt.setString(3, "[]"); // 初始化 foodlist 为空 JSON 数组
            pstmt.setString(4, email);

            int rowsInserted = pstmt.executeUpdate();

            return rowsInserted > 0; // 返回插入是否成功

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            // 关闭资源
            db.close();
        }
    }
    
    public boolean checkEmail(String username, String email) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        DbHelper db = new DbHelper();

        try {
            conn = DbHelper.getConnection();
            String sql = "SELECT * FROM user WHERE username = ? AND Email = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            pstmt.setString(2, email);
            rs = pstmt.executeQuery();

            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            db.close();
        }
    }

    public boolean updatePassword(String username, String newPassword) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        DbHelper db = new DbHelper();

        try {
            conn = DbHelper.getConnection();
            String sql = "UPDATE user SET userpassword = ? WHERE username = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, newPassword);
            pstmt.setString(2, username);

            int rowsUpdated = pstmt.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            db.close();
        }
        
    }
    
    @Override
	public int getLikes() {
	    Connection conn = null;
	    PreparedStatement pstmt = null;
	    ResultSet rs = null;
	    int likeCount = 0;
	    DbHelper db = new DbHelper();
	    try {
	        // 获取数据库连接
	        conn = DbHelper.getConnection();

	        // 查询 SQL，假设点赞记录表名为 user
	        String sql =  "SELECT COUNT(*) AS total_likes FROM user WHERE likes = 1";
	        pstmt = conn.prepareStatement(sql);
	        // 执行查询
	        rs = pstmt.executeQuery();
	        // 如果查询结果不为空，则获取点赞数量
	        if (rs.next()) {
	            likeCount = rs.getInt("total_likes");
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        db.close();
	    }
	    return likeCount;
	}	
	
	public String like(String username) {
		Connection conn = null;
        PreparedStatement pstmt = null;
        DbHelper db = new DbHelper();
        ResultSet rs = null;
        int likeCount = 0;
        try {
            // 获取数据库连接
            conn = DbHelper.getConnection();
            // 查询 SQL
            String sql = "SELECT likes FROM user where username = ?";
            pstmt = conn.prepareStatement(sql);
         // 设置 SQL 参数
            pstmt.setString(1, username);
            // 执行查询
            rs = pstmt.executeQuery();
            // 如果查询结果不为空，则验证成功
            if (rs.next()) {
                likeCount = rs.getInt("likes");
            }
            if(likeCount == 1) {
            	String sql2 = "UPDATE user SET likes = 0 WHERE username = ?";
            			pstmt = conn.prepareStatement(sql2);
            			pstmt.setString(1, username);
            			pstmt.executeUpdate(); 
            			return "1";
            }else {
            	String sql3 = "UPDATE user SET likes = 1 WHERE username = ?";
            	pstmt = conn.prepareStatement(sql3);
    			pstmt.setString(1, username);
    			pstmt.executeUpdate();
    			return "2";
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "failure";
        }finally {
            // 关闭资源
        	db.close();
        }
	    
	  }
	
	public boolean getLikeStatue(String username) {
		Connection conn = null;
        PreparedStatement pstmt = null;
        DbHelper db = new DbHelper();
        ResultSet rs = null;
        int likeCount = 0;
        try {
            // 获取数据库连接
            conn = DbHelper.getConnection();
            // 查询 SQL
            String sql = "SELECT likes FROM user where username = ?";
            pstmt = conn.prepareStatement(sql);
         // 设置 SQL 参数
            pstmt.setString(1, username);
            // 执行查询
            rs = pstmt.executeQuery();
            // 如果查询结果不为空，则验证成功
            if (rs.next()) {
                likeCount = rs.getInt("likes");
            }
            if(likeCount == 1) {
            	return true;
            }else {
    			return false;
            }
        }catch (SQLException e) {
            e.printStackTrace();
        }finally {
            // 关闭资源
        	db.close();
        }
        return false;
	  }
}