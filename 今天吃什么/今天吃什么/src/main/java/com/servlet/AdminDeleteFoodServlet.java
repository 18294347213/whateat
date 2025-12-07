package com.servlet;

import com.dao.FoodDaoImpl;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/AdminDeleteFoodServlet")
public class AdminDeleteFoodServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	
    	
    	// 设置请求的编码格式为 UTF-8
        request.setCharacterEncoding("UTF-8");
        // 获取参数
        String foodName = request.getParameter("foodName");

        // 调用 DAO 层删除数据
        FoodDaoImpl foodDao = new FoodDaoImpl();
        int result = foodDao.delete(foodName);

        // 返回结果
        if (result > 0) {
            response.getWriter().write("删除成功");
        } else {
            response.getWriter().write("删除失败");
        }
    }
    
    
    
}