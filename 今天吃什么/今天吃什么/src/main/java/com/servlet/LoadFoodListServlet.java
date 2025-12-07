package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.bean.FoodBean;
import com.dao.FoodDaoImpl;

/**
 * Servlet implementation class foodServlet
 */
@WebServlet("/LoadFoodListServlet")
public class LoadFoodListServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        FoodDaoImpl foodDao = new FoodDaoImpl();
        List<FoodBean> list = foodDao.getList();
        for (FoodBean food : list) {
            out.println("<div class='food-item' data-foodtype='" + food.getFoodtype() + "'>");
            out.println("<span>食物名称: " + food.getFoodname() + ", 食物类型: " + food.getFoodtype() + "</span>");
            out.println("<button class='button delete-button' onclick='deleteFood(\"" + food.getFoodname() + "\")'>删除</button>");
            out.println("<button class='button edit-button' onclick='editFood(\"" + food.getFoodname() + "\")'>修改</button>");

            out.println("</div>");
        }
        out.close();
	}

	

}
