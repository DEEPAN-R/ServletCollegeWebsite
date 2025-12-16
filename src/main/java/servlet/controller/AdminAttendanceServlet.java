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
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.*;
import servlet.service.AdminService;
/**
 * Servlet implementation class AdminAttendanceServlet
 */
@WebServlet("/admin/AdminAttendanceServlet")
public class AdminAttendanceServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AdminAttendanceServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		AdminService adminService = new AdminService(getServletContext());
        List<Map<String, String>> attendanceList = adminService.getTodayAttendance();

        LocalDate today = LocalDate.now();
        request.setAttribute("attendanceList", attendanceList);
        request.setAttribute("todayDate", today);
        request.setAttribute("monthName", today.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH));
        request.setAttribute("year", today.getYear());

        request.getRequestDispatcher("/admin/admin_attendance.jsp").forward(request, response);
        
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
