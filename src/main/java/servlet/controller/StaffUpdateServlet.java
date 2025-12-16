package servlet.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.*;
import servlet.service.StaffService;
import java.util.*;
/**
 * Servlet implementation class StaffUpdateServlet
 */
@WebServlet("/staff/StaffUpdateServlet")
public class StaffUpdateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StaffUpdateServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.sendRedirect(request.getContextPath() + "/staff/staff_profile.jsp");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		 HttpSession session = request.getSession();
	        Integer userId = (Integer) session.getAttribute("userId");

	        if (null == userId) {
	            response.sendRedirect(request.getContextPath() + "/login.jsp");
	            return;
	        }

	        StaffService service = new StaffService(getServletContext());
	        String name = request.getParameter("name");
	        String dob = request.getParameter("dob");
	        String email = request.getParameter("email");
	        String address = request.getParameter("address");
	        String description = request.getParameter("description");

	        try {
	            service.updateStaffProfile(userId, name, dob, email, address, description);
	            session.setAttribute("success", "Profile updated successfully.");
	            response.sendRedirect(request.getContextPath() + "/staff/StaffProfileServlet");
	        } catch (SQLException e) {
	            e.printStackTrace();
	            request.setAttribute("error", "Error updating profile: " + e.getMessage());
	            request.getRequestDispatcher("/staff/staff_profile.jsp").forward(request, response);
	        }
	}

}
