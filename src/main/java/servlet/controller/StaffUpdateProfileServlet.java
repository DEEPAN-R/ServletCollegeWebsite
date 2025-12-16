package servlet.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.*;
import servlet.service.StaffService;
import java.util.*;
/**
 * Servlet implementation class StaffUpdateProfileServlet
 */
@WebServlet("/staff/StaffUpdateProfileServlet")
public class StaffUpdateProfileServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StaffUpdateProfileServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.sendRedirect(request.getContextPath() + "/staff/staff_student_details.jsp");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		 StaffService service = new StaffService(getServletContext());

	        try {
	            int rollNo = Integer.parseInt(request.getParameter("roll_no"));
	            String name = request.getParameter("name");
	            String description = request.getParameter("description");

	            service.updateStudentProfile(rollNo, name, description);
	            response.sendRedirect(request.getContextPath() + "/staff/StaffViewStudentProfileServlet?roll_no=" + rollNo);
	        } catch (SQLException e) {
	            e.printStackTrace();
	            int rollNo = Integer.parseInt(request.getParameter("roll_no"));
	            response.sendRedirect(request.getContextPath() + "/staff/StaffViewStudentProfileServlet?roll_no=" + rollNo + "&error=Database+Error");
	        }
	}

}
