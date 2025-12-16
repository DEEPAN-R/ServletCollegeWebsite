package servlet.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.regex.Pattern;

public class AuthFilter implements Filter {
	 private static final Pattern USERNAME_PATTERN = Pattern.compile("^[A-Za-z][A-Za-z0-9]*$");
	 private static final Pattern EMAIL_PATTERN = Pattern.compile("^(?![0-9]+@)[A-Za-z0-9%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

    	 HttpServletRequest req = (HttpServletRequest) request;
         HttpServletResponse res = (HttpServletResponse) response;
         HttpSession session = req.getSession(false);

         String uri = req.getRequestURI();
         String method = req.getMethod();

         boolean isLoginPage = uri.endsWith("login.jsp") || uri.endsWith("/login");
         
         if (uri.endsWith(".js") || uri.endsWith(".css")) {
             String referer = req.getHeader("Referer");

             if (referer == null || !referer.contains(req.getServerName())) {
                 if (session == null || session.getAttribute("username") == null) {
                     
                     res.sendRedirect(req.getContextPath() + "/login.jsp");
                     return;
                 } else {
                     
                     Integer role = (Integer) session.getAttribute("role");
                     if (role != null || session != null) {
                         if (role == 1) {
                             res.sendRedirect(req.getContextPath() + "/admin/admin_home.jsp");
                         } else if (role == 2) {
                             res.sendRedirect(req.getContextPath() + "/staff/staff_home.jsp");
                         } else if (role == 3) {
                             res.sendRedirect(req.getContextPath() + "/student/student_home.jsp");
                         } else {
                             res.sendRedirect(req.getContextPath() + "/login.jsp");
                         }
                     } else {
                         res.sendRedirect(req.getContextPath() + "/login.jsp");
                     }
                     return;
                 }
             }
         }
         
         if(isLoginPage && session != null) {
        	 session.invalidate();
        	 session = null;
         }

         if ("POST".equalsIgnoreCase(method) && uri.endsWith("/login")) {
             String username = request.getParameter("username");
             String password = request.getParameter("password");

             if (username == null || username.trim().isEmpty()) {
                 request.setAttribute("usernameError", "Please enter username.");
                
                 RequestDispatcher rd = request.getRequestDispatcher("/login.jsp");
                 rd.forward(request, response);
                 return;
             }
             
             if(null != username) {
            	 if (!USERNAME_PATTERN.matcher(username).matches() && !EMAIL_PATTERN.matcher(username).matches()) {
                     request.setAttribute("usernameError", "Invalid Username or Email.");
                     request.setAttribute("usernameValue", username);
                     RequestDispatcher rd = request.getRequestDispatcher("/login.jsp");
                     rd.forward(request, response);
                     return;
            	 }
            	 
             }
             

             if (password == null || password.trim().isEmpty()) {
                 request.setAttribute("passwordError", "Please enter password.");
                
                 RequestDispatcher rd = request.getRequestDispatcher("/login.jsp");
                 rd.forward(request, response);
                 return;
             }

             
         }

         boolean loggedIn = (session != null && session.getAttribute("username") != null);

         if (!loggedIn && !isLoginPage) {
        	 if(session != null) {
            	 session.invalidate();	
             }
             res.sendRedirect(req.getContextPath() + "/login.jsp");
             
             return;
         }

         if (loggedIn) {
             Integer role = (Integer) session.getAttribute("role");

             if (uri.contains("/admin/") && (role == null || role != 1 )) {
            	 ((HttpServletResponse) response).sendError(403);
                 return;
             } else if (uri.contains("/staff/") && (role == null || role != 2 )) {
            	 ((HttpServletResponse) response).sendError(403);
                 return;
             } else if (uri.contains("/student/") && (role == null || role != 3 )) {
            	 ((HttpServletResponse) response).sendError(403);
                 return;
             }
         }
         
         res.setHeader("Cache-Control","no-cache, no-store, must-revalidate");
         res.setHeader("Pragma","no-cache");
         res.setDateHeader("Expires", 0);
         
         chain.doFilter(request, response);
    }
}