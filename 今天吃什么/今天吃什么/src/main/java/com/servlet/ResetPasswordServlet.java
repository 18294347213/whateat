package com.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.UserDaoImpl;

@WebServlet("/ResetPasswordServlet")
public class ResetPasswordServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 设置请求和响应的字符编码
        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");

        // 获取页面传过来的数据
        String username = request.getParameter("username");
        String verificationCode = request.getParameter("verificationCode");
        String newPassword = request.getParameter("newPassword");
        String confirmNewPassword = request.getParameter("confirmNewPassword");

        // 打印日志以调试
        System.out.println("用户名: " + username);
        System.out.println("验证码: " + verificationCode);
        System.out.println("新密码: " + newPassword);
        System.out.println("确认密码: " + confirmNewPassword);

        // 检查用户名、验证码、新密码和确认密码是否为空
        if (username == null || verificationCode == null || newPassword == null || confirmNewPassword == null ||
            username.trim().isEmpty() || verificationCode.trim().isEmpty() || newPassword.trim().isEmpty() || confirmNewPassword.trim().isEmpty()) {
            response.getWriter().write("{\"success\": false, \"message\": \"用户名、验证码、新密码和确认密码不能为空！\"}");
            return;
        }

        // 检查新密码和确认密码是否一致
        if (!newPassword.equals(confirmNewPassword)) {
            response.getWriter().write("{\"success\": false, \"message\": \"新密码和确认密码不一致！\"}");
            return;
        }

        // 获取存储在会话中的验证码
        String storedVerificationCode = (String) request.getSession().getAttribute("verificationCode");

        // 检查验证码是否匹配
        if (!verificationCode.equals(storedVerificationCode)) {
            response.getWriter().write("{\"success\": false, \"message\": \"验证码错误！\"}");
            return;
        }

        // 调用 UserDaoImpl 的 updatePassword 方法
        UserDaoImpl dao = new UserDaoImpl();
        try {
            boolean isPasswordUpdated = dao.updatePassword(username, newPassword);
            if (isPasswordUpdated) {
                // 密码修改成功
                response.getWriter().write("{\"success\": true, \"message\": \"密码修改成功！\"}");
            } else {
                // 密码修改失败
                response.getWriter().write("{\"success\": false, \"message\": \"密码修改失败，请稍后重试！\"}");
            }
        } catch (Exception e) {
            System.err.println("密码修改过程出现异常：" + e.getMessage());
            response.getWriter().write("{\"success\": false, \"message\": \"密码修改出现异常，请稍后重试！\"}");
        }
    }
}