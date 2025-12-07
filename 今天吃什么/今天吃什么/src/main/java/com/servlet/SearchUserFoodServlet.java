package com.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.dao.UserDaoImpl;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Servlet implementation class SearchUserFoodServlet
 */
@WebServlet(description = "获取用户食物列表", urlPatterns = { "/SearchUserFoodServlet" })
public class SearchUserFoodServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SearchUserFoodServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false); // 获取当前会话，如果不存在则返回null
        if (session != null) {
            String username = (String) session.getAttribute("username"); // 从会话中获取用户名
            if (username != null) {
                UserDaoImpl userDao = new UserDaoImpl();
                List<String> foodList = userDao.getFoodList(username); // 获取食物列表

                ObjectMapper mapper = new ObjectMapper();
                String json = mapper.writeValueAsString(foodList); // 将食物列表转换为JSON

                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().write(json); // 写入响应
            } else {
                response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "未登录或用户名未存储在会话中");
            }
        } else {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "未登录或会话已过期");
        }
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
