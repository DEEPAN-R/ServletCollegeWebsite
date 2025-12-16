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
 * Servlet implementation class StaffUpdateMarksServlet
 */
@WebServlet("/staff/StaffUpdateMarksServlet")
public class StaffUpdateMarksServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StaffUpdateMarksServlet() {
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
	            int s1 = Integer.parseInt(request.getParameter("subject1"));
	            int s2 = Integer.parseInt(request.getParameter("subject2"));
	            int s3 = Integer.parseInt(request.getParameter("subject3"));
	            int s4 = Integer.parseInt(request.getParameter("subject4"));

	            service.updateStudentMarks(rollNo, s1, s2, s3, s4);
	            response.sendRedirect(request.getContextPath() + "/staff/StaffStudentDetailsServlet");
	        } catch (SQLException | NumberFormatException e) {
	            e.printStackTrace();
	            request.setAttribute("error", "Error updating marks: " + e.getMessage());
	            request.getRequestDispatcher("/staff/staff_student_details.jsp").forward(request, response);
	        }
	}

}
