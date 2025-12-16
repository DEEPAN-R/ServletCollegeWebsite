package servlet.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.*;
import java.util.regex.Pattern;
import java.util.*;
import servlet.service.AdminService;
/**
 * Servlet implementation class AdminSaveUserServlet
 */
@WebServlet("/admin/AdminSaveUserServlet")
public class AdminSaveUserServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final Pattern USERNAME_PATTERN = Pattern.compile("^[A-Za-z][A-Za-z0-9]*$");
    private static final Pattern PASSWORD_PATTERN = Pattern.compile("^(?=.*[A-Z])(?=.*[@#$%^&+=!]).{6,}$");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^(?![0-9]+@)[A-Za-z0-9%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AdminSaveUserServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.sendRedirect("admin/admin_add_user.jsp");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		Connection con = (Connection) getServletContext().getAttribute("DBConnection");
        HttpSession session = request.getSession();

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        int roleId = Integer.parseInt(request.getParameter("role")); 
        String name = request.getParameter("name");
        String dob = request.getParameter("dob");
        String email = request.getParameter("email");
        String address = request.getParameter("address");
        String description = request.getParameter("description");

        boolean hasError = false;

     // Validate username
     if (username == null || !USERNAME_PATTERN.matcher(username).matches()) {
         request.setAttribute("usernameError", "Username must start with a letter and contain only letters and numbers.");
         hasError = true;
     }

     // Validate password
     if (password == null || !PASSWORD_PATTERN.matcher(password).matches()) {
         request.setAttribute("passwordError", "Password must be at least six chars, include one uppercase and one special char.");
         hasError = true;
     }

    
     if (email == null || !email.endsWith("@gmail.com")) {
         request.setAttribute("emailError", "Email must end with @gmail.com.");
         hasError = true;
     }else if(email == null || !EMAIL_PATTERN.matcher(email).matches()) {
    	 request.setAttribute("emailError", "Email must start with letters");
         hasError = true;
     }

     if (hasError) {
         retainFormValues(request, username, name, dob, email, address, description, roleId);

         if (request.getAttribute("usernameError") != null) {
        	 request.setAttribute("usernameValue", "");
         }
         if (request.getAttribute("passwordError") != null) {
        	 request.setAttribute("passwordValue", ""); 
         }
         if (request.getAttribute("emailError") != null) {
        	 request.setAttribute("emailValue", "");
         }

         request.getRequestDispatcher("/admin/admin_add_user.jsp").forward(request, response);
         return;
     }

     AdminService adminService = new AdminService(getServletContext());
     try {
         boolean added = adminService.addUser(username, password, roleId, name, dob, email, address, description);
         if (added) {
             session.setAttribute("successMsg", "User added successfully!");
             response.sendRedirect(request.getContextPath() + "/admin/admin_add_user.jsp");
         } else {
             request.setAttribute("error", "Username or email already exists!");
             retainFormValues(request, username, name, dob, email, address, description, roleId);
             if (request.getAttribute("usernameError") != null) {
            	 request.setAttribute("usernameValue", "");
             }
    
             if (request.getAttribute("emailError") != null) {
            	 request.setAttribute("emailValue", "");
             }
             request.getRequestDispatcher("/admin/admin_add_user.jsp").forward(request, response);
         }
     } catch (Exception e) {
         e.printStackTrace();
         request.setAttribute("error", "Database error: " + e.getMessage());
         retainFormValues(request, username, name, dob, email, address, description, roleId);
         request.getRequestDispatcher("/admin/admin_add_user.jsp").forward(request, response);
     }
	}
	private void retainFormValues(HttpServletRequest request, String username, String name, String dob,
            String email, String address, String description, int roleId) {
		request.setAttribute("usernameValue", username);
		request.setAttribute("nameValue", name);
		request.setAttribute("dobValue", dob);
		request.setAttribute("emailValue", email);
		request.setAttribute("addressValue", address);
		request.setAttribute("descriptionValue", description);
		request.setAttribute("roleValue", roleId);
	}

}
