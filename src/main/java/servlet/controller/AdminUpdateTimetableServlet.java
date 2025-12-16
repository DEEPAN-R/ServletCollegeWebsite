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
 * Servlet implementation class AdminUpdateTimetableServlet
 */
@WebServlet("/admin/AdminUpdateTimetableServlet")
public class AdminUpdateTimetableServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AdminUpdateTimetableServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.sendRedirect(request.getContextPath() + "/admin/AdminTimetableServlet");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		HttpSession session = request.getSession();
        String[] days = {"Monday","Tuesday","Wednesday","Thursday","Friday","Saturday"};
        Map<String, Map<String, String>> timetableData = new HashMap<>();

        for (String day : days) {
            Map<String, String> periods = new HashMap<>();
            periods.put("period1", request.getParameter(day + "_period1"));
            periods.put("period2", request.getParameter(day + "_period2"));
            periods.put("period3", request.getParameter(day + "_period3"));
            periods.put("period4", request.getParameter(day + "_period4"));
            periods.put("period5", request.getParameter(day + "_period5"));
            periods.put("period6", request.getParameter(day + "_period6"));
            periods.put("period7", request.getParameter(day + "_period7"));
            timetableData.put(day, periods);
        }

        AdminService adminService = new AdminService(getServletContext());
        try {
            adminService.updateTimetable(timetableData);
            session.setAttribute("successTimetable", "Timetable updated Successfully");
            response.sendRedirect(request.getContextPath() + "/admin/AdminTimetableServlet");
        } catch (SQLException e) {
            e.printStackTrace();
            session.setAttribute("error", "Error updating timetable: " + e.getMessage());
            response.sendRedirect(request.getContextPath() + "/admin/AdminTimetableServlet");
        }
	}

}
