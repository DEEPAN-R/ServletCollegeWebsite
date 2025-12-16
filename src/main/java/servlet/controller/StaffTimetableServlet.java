package servlet.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.*;
import java.util.*;
import servlet.service.StaffService;
import java.util.*;
/**
 * Servlet implementation class StaffTimetableServlet
 */
@WebServlet("/staff/StaffTimetableServlet")
public class StaffTimetableServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StaffTimetableServlet() {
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

	        List<Map<String, String>> timetableList = service.getStaffTimetable();

	        if (timetableList.isEmpty()) {
	            request.setAttribute("error", "No timetable data found.");
	        } else {
	            request.setAttribute("timetableList", timetableList);
	        }

	        RequestDispatcher rd = request.getRequestDispatcher("/staff/staff_timetable.jsp");
	        rd.forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
