package servlet.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;
import servlet.service.AdminService;
/**
 * Servlet implementation class AdminProfileServlet
 */
@WebServlet("/admin/AdminProfileServlet")
public class AdminProfileServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AdminProfileServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		 HttpSession session = request.getSession(false);
	        if (null == session || null == session.getAttribute("userId")) {
	            response.sendRedirect(request.getContextPath() + "/login.jsp");
	            return;
	        }

	        int userId = (Integer) session.getAttribute("userId");
	        AdminService adminService = new AdminService(getServletContext());
	        Map<String, Object> profile = adminService.getAdminProfile(userId);

	        request.setAttribute("name", profile.get("name"));
	        request.setAttribute("dob", profile.get("dob"));
	        request.setAttribute("email", profile.get("email"));
	        request.setAttribute("address", profile.get("address"));
	        request.setAttribute("description", profile.get("description"));

	        request.getRequestDispatcher("/admin/admin_profile.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
