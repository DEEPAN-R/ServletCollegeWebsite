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
import java.util.*;
import servlet.service.StudentService;

/**
 * Servlet implementation class StudentProfileServlet
 */
@WebServlet("/student/StudentProfileServlet")
public class StudentProfileServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StudentProfileServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 HttpSession session = request.getSession();
	        Integer userId = (Integer) session.getAttribute("userId");

	        if (null == userId) {
	            response.sendRedirect(request.getContextPath() + "/login.jsp");
	            return;
	        }

	        ServletContext context = getServletContext();

	        StudentService service = new StudentService(context);

	        Map<String, Object> profileData = service.getStudentProfile(userId);

	        if (profileData.isEmpty()) {
	            request.setAttribute("error", "Profile not found.");
	        } else {
	            
	            for (Map.Entry<String, Object> entry : profileData.entrySet()) {
	                request.setAttribute(entry.getKey(), entry.getValue());
	            }
	        }

	        
	        request.getRequestDispatcher("/student/student_profile.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
