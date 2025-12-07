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
 * Servlet implementation class adminEditFoodServlet
 */
@WebServlet("/AdminEditFoodServlet")
public class AdminEditFoodServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AdminEditFoodServlet() {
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
        
		String currentFoodName = request.getParameter("currentFoodName");
        String newFoodName = request.getParameter("newFoodName");
        String newFoodType = request.getParameter("newFoodType");
        
        FoodBean foodBean = new FoodBean();
        foodBean.setFoodname(newFoodName);
        foodBean.setFoodtype(newFoodType);

        FoodDaoImpl foodDao = new FoodDaoImpl();
        int result = foodDao.update(currentFoodName, foodBean);

        if (result > 0) {
            response.getWriter().write("success");
        } else {
            response.getWriter().write("failure");
        }
	}

}
