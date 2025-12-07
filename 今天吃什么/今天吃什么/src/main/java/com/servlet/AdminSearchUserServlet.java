package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.bean.UserBean;
import com.dao.UserDaoImpl;

/**
 * Servlet implementation class AdminFindUser
 */
@WebServlet("/AdminSearchUserServlet")
public class AdminSearchUserServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AdminSearchUserServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        UserDaoImpl userDao = new UserDaoImpl();
        List<UserBean> userList = userDao.getAllUsers();

        // 生成用户列表的 HTML
        for (UserBean user : userList) {
            out.println("<div class='user-item'>");
            out.println("<span>用户名: " + user.getUsername() + "</span>");
            
            // 邮箱和食物列表放在同一个 div 中
            out.println("<div style='display: flex; align-items: center;'>");
            out.println("<span style='margin-right: 10px;'>邮箱: " + user.getEmail() + "</span>");
            out.println("<span>食物列表: ");
            for (String food : user.getFoodlist()) {
                out.println(food + " ");
            }
            out.println("</span>");
            out.println("</div>");
            
            out.println("</div>");
        }

        out.close();
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}