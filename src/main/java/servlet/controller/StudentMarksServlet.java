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
import java.sql.*;
import java.util.*;
import servlet.service.StudentService;
/**
 * Servlet implementation class StudentMarksServlet
 */
@WebServlet("/student/StudentMarksServlet")
public class StudentMarksServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StudentMarksServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		 HttpSession session = request.getSession();
	        Integer userId = (Integer) session.getAttribute("userId");

	        if (null == userId) {
	            response.sendRedirect(request.getContextPath() + "/login.jsp");
	            return;
	        }

	        ServletContext context = getServletContext();

	        StudentService service = new StudentService(context);

	        Map<String, Object> marksData = service.getStudentMarks(userId);

	        if (marksData.isEmpty()) {
	            request.setAttribute("error", "Marks not found for this student.");
	        } else {
	            for (Map.Entry<String, Object> entry : marksData.entrySet()) {
	                request.setAttribute(entry.getKey(), entry.getValue());
	            }

	            int subject1 = (int) marksData.getOrDefault("subject1", 0);
	            int subject2 = (int) marksData.getOrDefault("subject2", 0);
	            int subject3 = (int) marksData.getOrDefault("subject3", 0);
	            int subject4 = (int) marksData.getOrDefault("subject4", 0);
	            int total = subject1 + subject2 + subject3 + subject4;

	            request.setAttribute("total", total);
	        }

	        request.getRequestDispatcher("/student/student_view_marks.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
