package com.servlet;

import java.io.IOException;
import java.util.Random;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.dao.UserDaoImpl;
import com.util.EmailUtil; // 假设你有一个发送邮件的工具类

@WebServlet("/ForgotPasswordServlet")
public class ForgotPasswordServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");

        String action = request.getParameter("action");
        if ("sendCode".equals(action)) {
            sendVerificationCode(request, response);
        }
    }

    private void sendVerificationCode(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String username = request.getParameter("username");
        String email = request.getParameter("email");
        
        
        UserDaoImpl dao = new UserDaoImpl();
        boolean isEmailMatch = dao.checkEmail(username, email);
        
        
        if (isEmailMatch) {
            String verificationCode = generateVerificationCode();
            
            request.getSession().setAttribute("verificationCode", verificationCode);
            EmailUtil.sendEmail(email, "找回密码验证码", "您的验证码是：" + verificationCode);
            response.getWriter().write("{\"success\": true}");
        } else {
            response.getWriter().write("{\"success\": false, \"message\": \"用户名或邮箱不匹配\"}");
        }
    }



    private String generateVerificationCode() {
        Random random = new Random();
        return String.format("%06d", random.nextInt(999999));
    }
}