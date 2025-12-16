package servlet.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.*;
import java.util.*;
import servlet.service.AdminService;
/**
 * Servlet implementation class AdminStudentProfileServlet
 */
@WebServlet("/admin/AdminStudentProfileServlet")
public class AdminStudentProfileServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AdminStudentProfileServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		 int rollNo = Integer.parseInt(request.getParameter("roll_no"));
	        AdminService adminService = new AdminService(getServletContext());

	        try {
	            Map<String, Object> student = adminService.getStudentProfile(rollNo);
	            for (Map.Entry<String, Object> entry : student.entrySet()) {
	                request.setAttribute(entry.getKey(), entry.getValue());
	            }
	            request.getRequestDispatcher("/admin/admin_view_student_profile.jsp").forward(request, response);
	        } catch (SQLException e) {
	            e.printStackTrace();
	            request.setAttribute("error", "Database error: " + e.getMessage());
	            request.getRequestDispatcher("/admin/admin_view_student_profile.jsp").forward(request, response);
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
