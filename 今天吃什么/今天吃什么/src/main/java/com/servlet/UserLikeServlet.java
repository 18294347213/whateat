package com.servlet;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

import com.dao.UserDaoImpl;

@WebServlet("/UserLikeServlet")
public class UserLikeServlet extends HttpServlet {
  /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
@Override
  protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    response.setContentType("application/json");
    String username = request.getParameter("username");
    UserDaoImpl userdao = new UserDaoImpl();
    String result  = userdao.like(username);
    int likeCount = userdao.getLikes();
    HttpSession session = request.getSession();
    session.setAttribute("likeCount", likeCount);
    session.setAttribute("role", "user");
    response.setContentType("text/plain");
    response.setCharacterEncoding("UTF-8");
    response.getWriter().write(result);
  }
}