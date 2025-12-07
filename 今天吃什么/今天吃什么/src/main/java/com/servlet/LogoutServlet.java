package com.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/LogoutServlet")
public class LogoutServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public LogoutServlet() {
        super();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 获取当前会话
        HttpSession session = request.getSession();      
        // 清空会话中的用户名和角色
        session.removeAttribute("username");
        session.removeAttribute("role");
        
        // 销毁会话（可选，如果你想在用户退出时结束会话）
        // session.invalidate();
        // 重定向到登录界面
        response.sendRedirect("Login.jsp");
    }
}