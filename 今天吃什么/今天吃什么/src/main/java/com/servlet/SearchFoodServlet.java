package com.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.bean.FoodBean;
import com.dao.FoodDaoImpl;
import com.google.gson.Gson;

/**
 * Servlet implementation class searchFoodServlet
 */
@WebServlet(description = "食物", urlPatterns = { "/SearchFoodServlet" })
public class SearchFoodServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    /**
     * @see HttpServlet#HttpServlet()
     */
    public SearchFoodServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

    /**
     * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        FoodDaoImpl dao = new FoodDaoImpl();
        List<FoodBean> list = dao.getList();

        // 将食物列表转换为 JSON 格式
        String json = new Gson().toJson(list);

        // 设置响应类型为 JSON
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(json);
    }

    /**
     * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        FoodDaoImpl dao = new FoodDaoImpl();
        List<FoodBean> list = dao.getList();
        request.setAttribute("foodList", list);
        request.getRequestDispatcher("/Main.jsp").forward(request, response);
    }
}