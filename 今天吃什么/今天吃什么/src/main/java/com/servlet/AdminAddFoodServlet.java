package com.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.bean.FoodBean;
import com.dao.FoodDaoImpl;

/**
 * Servlet implementation class AdminAddFoodServlet
 */
@WebServlet("/AdminAddFoodServlet")
public class AdminAddFoodServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AdminAddFoodServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		// 设置请求的编码格式为 UTF-8
        request.setCharacterEncoding("UTF-8");

        String foodName = request.getParameter("foodName");
        String foodType = request.getParameter("foodType");

        FoodBean foodBean = new FoodBean();
        foodBean.setFoodname(foodName);
        foodBean.setFoodtype(foodType);

        FoodDaoImpl foodDao = new FoodDaoImpl();
        int result = foodDao.add(foodBean);

        if (result > 0) {
            response.getWriter().write("success");
        } else {
            response.getWriter().write("failure");
        }
	}

}
