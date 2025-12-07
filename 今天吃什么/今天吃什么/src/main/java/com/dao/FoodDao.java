package com.dao;

import java.util.List;

import com.bean.FoodBean;

public interface FoodDao {

	public int add(FoodBean bean);
	public int update(String currentFoodName, FoodBean bean);
	public int delete(String foodName);
	public List<FoodBean> getList();
	public FoodBean getBean(String foodName);
}
