package com.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.UserDaoImpl;

/**
 * Servlet implementation class LoadUserFoodListServlet
 */
@WebServlet("/LoadUserFoodListServlet")
public class LoadUserFoodListServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoadUserFoodListServlet() {
        super();
    }

    /**
     * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String username = request.getParameter("username");
        UserDaoImpl userDao = new UserDaoImpl();
        List<String> foodList = userDao.getFoodList(username);

        for (String food : foodList) {
            response.getWriter().write("<div class='food-item'>");
            response.getWriter().write("<span>" + food + "</span>");
            response.getWriter().write("<button class='button edit-button' onclick=\"editFood('" + food + "')\">修改</button>");
            response.getWriter().write("<button class='button delete-button' onclick=\"deleteFood('" + food + "')\">删除</button>");
            response.getWriter().write("</div>");
        }
    }

    /**
     * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}