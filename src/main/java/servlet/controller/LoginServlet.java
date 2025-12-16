package servlet.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final int COOKIE_MAX_AGE = 60*60*24;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }

        request.getRequestDispatcher("login.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String userName = request.getParameter("username");
        String password = request.getParameter("password");

        /***if(username == null || password == null || username.isEmpty() || password.isEmpty()){
            request.setAttribute("error", "Please enter both username and password.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }***/

        Connection con = (Connection) getServletContext().getAttribute("DBConnection");

        try {
            String sql = "SELECT user_id,username, password, role_id FROM users WHERE (username=? OR email=?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, userName);
            pst.setString(2, userName);
            ResultSet rs = pst.executeQuery();

            if(rs.next()){
                String dbPassword = rs.getString("password");
                int role = rs.getInt("role_id");
                int userId = rs.getInt("user_id");
                String username = rs.getString("username");

                if(dbPassword.equals(password)){
                    HttpSession session = request.getSession();
                    session.setAttribute("username", username);
                    session.setAttribute("role", role);
                    session.setAttribute("userId", userId);

                    Cookie userCookie = new Cookie("username", username);
                    userCookie.setMaxAge(COOKIE_MAX_AGE);
                    userCookie.setPath(request.getContextPath());
                    response.addCookie(userCookie);
                    
                    String redirectURL = null;
                    if(role == 3){
                        redirectURL = response.encodeRedirectURL("student/student_home.jsp");
                    } else if(role == 2){
                        redirectURL = response.encodeRedirectURL("staff/staff_home.jsp");
                    } else if(role == 1){
                        redirectURL = response.encodeRedirectURL("admin/admin_home.jsp");
                    }
                    session.setAttribute("successLogin", "LoggedIn Successfully");
                    response.sendRedirect(redirectURL);

                } else {
                    request.setAttribute("error", "Invalid Username or Password.");
                    request.getRequestDispatcher("login.jsp").forward(request, response);
                }
            } else {
                request.setAttribute("error", "Invalid Username or Password.");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            }

            rs.close();
            pst.close();

        } catch(Exception e){
            e.printStackTrace();
            request.setAttribute("error", "Database error: "+e.getMessage());
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
	}

}
