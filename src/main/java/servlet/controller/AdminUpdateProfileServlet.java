package servlet.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.*;
import servlet.service.AdminService;
/**
 * Servlet implementation class AdminUpdateProfileServlet
 */
@WebServlet("/admin/AdminUpdateProfileServlet")
public class AdminUpdateProfileServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AdminUpdateProfileServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.sendRedirect(request.getContextPath() + "/admin/admin_profile.jsp");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		 HttpSession session = request.getSession();
	        Integer userId = (Integer) session.getAttribute("userId");
	        if (userId == null) {
	            response.sendRedirect(request.getContextPath() + "/login.jsp");
	            return;
	        }

	        String name = request.getParameter("name");
	        Date dob = Date.valueOf(request.getParameter("dob"));
	        String email = request.getParameter("email");
	        String address = request.getParameter("address");
	        String description = request.getParameter("description");

	        AdminService adminService = new AdminService(getServletContext());
	        try {
	            boolean updated = adminService.updateProfile(userId, name, dob, email, address, description);
	            if (updated) {
	            	session.setAttribute("success", "Profile updated successfully.");
	            }
	            else {
	            	session.setAttribute("error", "No changes were made.");
	            }
	            response.sendRedirect(request.getContextPath() + "/admin/AdminProfileServlet");
	        } catch (SQLException e) {
	            e.printStackTrace();
	            request.setAttribute("error", "Error updating profile: " + e.getMessage());
	            request.getRequestDispatcher("/admin/admin_profile.jsp").forward(request, response);
	        }
	}

}
