package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.bean.FoodBean;
import com.util.DbHelper;

public class FoodDaoImpl implements FoodDao {

	@Override
    public int add(FoodBean bean) {
        String sql = "INSERT INTO food (foodname, foodtype) VALUES (?, ?)";
        DbHelper db = new DbHelper();
        int result = 0;
        try {
            PreparedStatement ps = DbHelper.getConnection().prepareStatement(sql);
            ps.setString(1, bean.getFoodname());
            ps.setString(2, bean.getFoodtype());
            result = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }
        return result;
    }

	
	@Override
    public int update(String currentFoodName, FoodBean bean) {
        String sql = "UPDATE food SET foodname = ?, foodtype = ? WHERE foodname = ?";
        DbHelper db = new DbHelper();
        int result = 0;
        try (Connection conn = DbHelper.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, bean.getFoodname());
            ps.setString(2, bean.getFoodtype());
            ps.setString(3, currentFoodName);
            result = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }
        return result;
    }
	
	

	@Override
    public int delete(String foodName) {
        String sql = "DELETE FROM food WHERE foodname = ?";
        DbHelper db = new DbHelper();
        int result = 0;
        try {
            PreparedStatement ps = DbHelper.getConnection().prepareStatement(sql);
            ps.setString(1, foodName);
            result = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            db.close();
        }
        return result;
    }

	
	@Override
	public List<FoodBean> getList() {// 获取食物列表所有
	    List<FoodBean> list = new ArrayList<FoodBean>();
	    DbHelper db = new DbHelper();
	    String sql = "SELECT foodname, foodtype FROM food"; // 更新 SQL 查询语句
	    ResultSet rs = db.executeQuery(sql);
	    try {
	        while (rs.next()) {
	            FoodBean bean = new FoodBean();
	            bean.setFoodname(rs.getString("foodname")); // 获取 foodname
	            bean.setFoodtype(rs.getString("foodtype")); // 获取 foodtype
	            list.add(bean);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        db.close();
	    }
	    return list;
	}

	@Override
	public FoodBean getBean(String foodName) {
		return null;
	}
}
