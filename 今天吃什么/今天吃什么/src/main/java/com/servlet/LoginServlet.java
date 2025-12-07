package com.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.dao.AdminDaoImpl;
import com.dao.UserDaoImpl;

@WebServlet("/Login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        if ("admin".equals(role)) {
            AdminDaoImpl dao = new AdminDaoImpl();
            if (dao.getAdministratorBean(username, password)) {
                HttpSession session = request.getSession();
                session.setAttribute("username", username);
                session.setAttribute("role", "admin");
                response.getWriter().write("<script>alert('登录成功！'); window.location.href='Admin.jsp';</script>");
            } else {
                response.getWriter().write("<script>alert('用户名或密码错误！'); window.location.href='Login.jsp';</script>");
            }
        } else if ("user".equals(role)) {
            UserDaoImpl dao = new UserDaoImpl();
            if (dao.getUserBean(username, password)) {
                // 获取用户的食物列表
                UserDaoImpl userDao = new UserDaoImpl();
                List<String> foodList = userDao.getFoodList(username); // 获取用户的食物列表
              //获取点赞状态
                boolean result = userDao.getLikeStatue(username);
                HttpSession session = request.getSession();
                session.setAttribute("username", username);
                session.setAttribute("role", "user");
                session.setAttribute("FoodList", foodList); // 将食物列表存储在会话中
                session.setAttribute("result", result);
                response.getWriter().write("<script>alert('登录成功！'); window.location.href='User.jsp';</script>");
            } else {
                response.getWriter().write("<script>alert('用户名或密码错误！'); window.location.href='Login.jsp';</script>");
            }
        }
    }
}