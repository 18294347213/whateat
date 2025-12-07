package com.dao;

import java.util.List;
import com.bean.UserBean;

public interface UserDao {
    // 获取所有用户的列表
    List<UserBean> getAllUsers();
    
    boolean getUserBean(String userName, String uerPassword);
    
	List<String> getFoodList(String username);
		
	boolean registerUser(String username, String password, String email);
	
	boolean checkEmail(String username, String email);
	
	boolean addFood(String username, String foodname);
	
	boolean updatePassword(String username, String newPassword);
    
    String deleteFood(String foodName, String username);
    
    String editFood(String currentFoodName, String newFoodName, String username);
    
    int getLikes();
    
	String like(String username);
}