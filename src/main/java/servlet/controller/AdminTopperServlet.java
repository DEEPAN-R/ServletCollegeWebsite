package servlet.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.*;
import java.util.*;
import java.util.*;
import servlet.service.AdminService;
/**
 * Servlet implementation class AdminTopperServlet
 */
@WebServlet("/admin/AdminTopperServlet")
public class AdminTopperServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AdminTopperServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		 AdminService adminService = new AdminService(getServletContext());
	        HttpSession session = request.getSession();
	        try {
	            List<Map<String, Object>> topStudents = adminService.getTopStudents();
	            List<Map<String, Object>> subjectToppers = adminService.getSubjectToppers();

	            session.setAttribute("topStudents", topStudents);
	            session.setAttribute("subjectToppers", subjectToppers);
	            response.sendRedirect(request.getContextPath() + "/admin/admin_topper_details.jsp");

	        } catch (SQLException e) {
	            e.printStackTrace();
	            request.setAttribute("error", "Error fetching topper details: " + e.getMessage());
	            request.getRequestDispatcher("/admin/admin_topper_details.jsp").forward(request, response);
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
