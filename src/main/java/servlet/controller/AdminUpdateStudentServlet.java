package servlet.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.*;
import java.sql.Date;
import java.util.*;
import servlet.service.AdminService;
/**
 * Servlet implementation class AdminUpdateStudentServlet
 */
@WebServlet("/admin/AdminUpdateStudentServlet")
public class AdminUpdateStudentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AdminUpdateStudentServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.sendRedirect(request.getContextPath() +"/admin/admin_student_details.jsp");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		  int rollNo = Integer.parseInt(request.getParameter("roll_no"));
	        String name = request.getParameter("name");
	        Date dob = Date.valueOf(request.getParameter("dob"));
	        String email = request.getParameter("email");
	        String address = request.getParameter("address");
	        String description = request.getParameter("description");

	        if (email == null || !email.endsWith("@gmail.com")) {
	            request.setAttribute("emailError", "Email must end with @gmail.com.");
	            request.getRequestDispatcher("/admin/admin_view_student_profile.jsp").forward(request, response);
	            return;
	        }

	        AdminService adminService = new AdminService(getServletContext());
	        try {
	            adminService.updateStudent(rollNo, name, dob, email, address, description);
	            response.sendRedirect(request.getContextPath() + "/admin/AdminStudentProfileServlet?roll_no=" + rollNo);
	        } catch (SQLException e) {
	            e.printStackTrace();
	            request.setAttribute("error", "Database error: " + e.getMessage());
	            request.getRequestDispatcher("/admin/admin_view_student_profile.jsp?roll_no=" + rollNo).forward(request, response);
	        }
	}

}
