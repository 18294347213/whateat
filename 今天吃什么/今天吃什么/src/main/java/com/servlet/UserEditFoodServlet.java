package com.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.UserDaoImpl;

@WebServlet("/UserEditFoodServlet")
public class UserEditFoodServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        
        String currentFoodName = request.getParameter("currentFoodName");
        String newFoodName = request.getParameter("newFoodName");
        String username = request.getParameter("username");
        UserDaoImpl userDao = new UserDaoImpl();
        String result = userDao.editFood(currentFoodName, newFoodName, username);
        response.setContentType("text/plain");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(result);
    }
}