package servlet.controller;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.*;
import java.sql.Date;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.*;
import servlet.service.StaffService;
import java.util.*;
/**
 * Servlet implementation class StaffAttendanceServlet
 */
@WebServlet("/staff/StaffAttendanceServlet")
public class StaffAttendanceServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StaffAttendanceServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		 ServletContext context = getServletContext();
	        StaffService service = new StaffService(context);

	        List<Map<String, Object>> studentList = service.getTodayAttendance();
	        LocalDate today = LocalDate.now();

	        request.setAttribute("studentList", studentList);
	        request.setAttribute("today", today);
	        request.setAttribute("month", today.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH));
	        request.setAttribute("year", today.getYear());

	        request.getRequestDispatcher("/staff/staff_attendance.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
