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
 * Servlet implementation class StaffViewStudentProfileServlet
 */
@WebServlet("/staff/StaffViewStudentProfileServlet")
public class StaffViewStudentProfileServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StaffViewStudentProfileServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		 StaffService service = new StaffService(getServletContext());

	        try {
	            int rollNo = Integer.parseInt(request.getParameter("roll_no"));
	            Map<String, Object> profile = service.getStudentProfileByRoll(rollNo);

	            if (profile.isEmpty()) {
	                response.sendRedirect(request.getContextPath() + "/staff/StaffStudentDetailsServlet");
	            } else {
	                for (Map.Entry<String, Object> entry : profile.entrySet()) {
	                    request.setAttribute(entry.getKey(), entry.getValue());
	                }
	                request.getRequestDispatcher("/staff/staff_view_student_profile.jsp").forward(request, response);
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	            request.setAttribute("error", "Database error: " + e.getMessage());
	            request.getRequestDispatcher("/staff/staff_view_student_profile.jsp").forward(request, response);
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
