package com.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.UserDaoImpl;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 设置请求和响应的字符编码
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        // 获取页面传过来的数据
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");

        // 打印日志以调试
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
        System.out.println("Email: " + email);

        // 检查用户名、密码和邮箱是否为空
        if (username == null || password == null || email == null ||
            username.trim().isEmpty() || password.trim().isEmpty() || email.trim().isEmpty()) {
            response.getWriter().write("<script>alert('用户名、密码和邮箱不能为空！'); window.location.href='Login.jsp';</script>");
            return;
        }

        // 用户名合法性校验：1-15位的数字、字母、汉字
        if (!username.matches("^[a-zA-Z0-9\\u4e00-\\u9fa5]{1,15}$")) {
            response.getWriter().write("<script>alert('用户名格式不正确，请输入1-15位的数字、字母或汉字！'); window.location.href='Login.jsp';</script>");
            return;
        }

        // 密码合法性校验：6位的数字或字母（数字、字母组合均可）
        if (!password.matches("^[a-zA-Z0-9]{6}$")) {
            response.getWriter().write("<script>alert('密码格式不正确，请输入6位的数字或字母！'); window.location.href='Login.jsp';</script>");
            return;
        }

        // 邮箱合法性校验：QQ邮箱格式（例如：1769738487@qq.com）
        if (!email.matches("^[0-9]+@qq\\.com$")) {
            response.getWriter().write("<script>alert('邮箱格式不正确，请输入正确的QQ邮箱格式！'); window.location.href='Login.jsp';</script>");
            return;
        }

        // 调用 UserDaoImpl 的 registerUser 方法
        UserDaoImpl dao = new UserDaoImpl();
        try {
            boolean isRegistered = dao.registerUser(username, password, email);
            if (isRegistered) {
                // 注册成功
                response.getWriter().write("<script>alert('注册成功！'); window.location.href='Login.jsp';</script>");
            } else {
                // 注册失败（用户名已存在）
                response.getWriter().write("<script>alert('注册失败，用户名已存在！'); window.location.href='Login.jsp';</script>");
            }
        } catch (Exception e) {
            System.err.println("注册过程出现异常：" + e.getMessage());
            response.getWriter().write("<script>alert('注册出现异常，请稍后重试！'); window.location.href='Login.jsp';</script>");
        }
    }
}