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
import servlet.service.AdminService;
/**
 * Servlet implementation class AdminDeleteStudentServlet
 */
@WebServlet("/admin/AdminDeleteStudentServlet")
public class AdminDeleteStudentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AdminDeleteStudentServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		 HttpSession session = request.getSession();
	        int rollNo = Integer.parseInt(request.getParameter("roll_no"));

	        AdminService adminService = new AdminService(getServletContext());
	        boolean deleted = adminService.deleteStudent(rollNo);

	        if (deleted) {
	            session.setAttribute("successDelete", "Student Deleted Successfully");
	        } else {
	            session.setAttribute("error", "Failed to delete student");
	        }

	        response.sendRedirect(request.getContextPath() + "/admin/AdminStudentDetailsServlet");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
