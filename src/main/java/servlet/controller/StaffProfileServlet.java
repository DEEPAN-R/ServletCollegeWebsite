package servlet.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.*;
import servlet.service.StaffService;
import java.util.*;
/**
 * Servlet implementation class StaffProfileServlet
 */
@WebServlet("/staff/StaffProfileServlet")
public class StaffProfileServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public StaffProfileServlet() {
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
	        StaffService service = new StaffService(context);
	        Map<String, Object> profile = service.getStaffProfile(userId);

	        if (profile.isEmpty()) {
	            request.setAttribute("error", "Profile not found.");
	        } else {
	            for (Map.Entry<String, Object> entry : profile.entrySet()) {
	                request.setAttribute(entry.getKey(), entry.getValue());
	            }
	        }

	        request.getRequestDispatcher("/staff/staff_profile.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
