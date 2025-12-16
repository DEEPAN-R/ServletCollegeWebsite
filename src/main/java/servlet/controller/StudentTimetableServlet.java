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
import java.sql.*;
import java.util.*;
import servlet.service.StudentService;
/**
 * Servlet implementation class StudentTimetableServlet
 */
@WebServlet("/student/StudentTimetableServlet")
public class StudentTimetableServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StudentTimetableServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		 ServletContext context = getServletContext();

	        StudentService service = new StudentService(context);

	        List<Map<String, String>> timetableList = service.getStudentTimetable();

	        if (timetableList.isEmpty()) {
	            request.setAttribute("error", "No timetable data available.");
	        } else {
	            request.setAttribute("timetableList", timetableList);
	        }

	        request.getRequestDispatcher("/student/student_timetable.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
