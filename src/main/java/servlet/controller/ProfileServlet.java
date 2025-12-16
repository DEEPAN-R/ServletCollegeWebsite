package servlet.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * Servlet implementation class ProfileServlet
 */
@WebServlet("/ProfileServlet")
public class ProfileServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ProfileServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("role") == null) {
            
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        Integer role = (Integer) session.getAttribute("role");

        switch (role) {
            case 1: // Admin
                response.sendRedirect(request.getContextPath() + "/admin/AdminProfileServlet");
                break;
            case 2: // Staff
                response.sendRedirect(request.getContextPath() + "/staff/StaffProfileServlet");
                break;
            case 3: // Student
                response.sendRedirect(request.getContextPath() + "/student/StudentProfileServlet");
                break;
            default:
                
                session.invalidate();
                response.sendRedirect(request.getContextPath() + "/login.jsp");
                break;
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
