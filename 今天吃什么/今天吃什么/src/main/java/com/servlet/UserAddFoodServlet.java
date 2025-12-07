package com.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


import com.dao.UserDaoImpl;

@WebServlet("/UserAddFoodServlet")
public class UserAddFoodServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	
    	// 设置请求的编码格式为 UTF-8
        request.setCharacterEncoding("UTF-8");
        
        String username = request.getParameter("username");
        String foodName = request.getParameter("foodName");

        UserDaoImpl userDao = new UserDaoImpl();
        boolean success = userDao.addFood(username, foodName);

        response.setContentType("text/plain");
        if (success) {
            response.getWriter().write("success");
        } else {
            response.getWriter().write("exists");
        }
    }
}