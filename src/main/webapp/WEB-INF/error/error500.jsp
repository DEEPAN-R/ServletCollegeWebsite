<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isErrorPage="true"%>
     <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%
response.setHeader("Cache-Control","no-cache, no-store, must-revalidate");
response.setHeader("Pragma","no-cache");
response.setDateHeader ("Expires", 0);
%>
<%
	Integer role = (Integer) session.getAttribute("role");
	if (role == null || session == null) {
	    response.sendRedirect("/login.jsp");
	    return;
	}
	
	String redirectUrl = request.getContextPath() + "/login.jsp";

	if (role != null) {
	    switch (role) {
	        case 1:
	            redirectUrl = request.getContextPath() + "/admin/admin_home.jsp";
	            break;
	        case 2:
	            redirectUrl = request.getContextPath() + "/staff/staff_home.jsp";
	            break;
	        case 3:
	            redirectUrl = request.getContextPath() + "/student/student_home.jsp";
	            break;
	        default:
	            redirectUrl = request.getContextPath() + "/login.jsp";
	    }
	} 
	
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Server Error (500)</title>

    <!-- ✅ Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background: linear-gradient(135deg, #ff416c 0%, #ff4b2b 100%);
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            color: #fff;
            text-align: center;
            margin: 0;
        }

        .error-container {
            background: rgba(255, 255, 255, 0.12);
            backdrop-filter: blur(12px);
            border-radius: 15px;
            box-shadow: 0 8px 25px rgba(0,0,0,0.25);
            padding: 40px 30px;
            max-width: 600px;
            width: 90%;
        }

        .error-container img {
            width: 100%;
            max-width: 280px;
            margin-bottom: 20px;
            border-radius: 10px;
        }

        h1 {
            font-size: 3rem;
            font-weight: 700;
            margin-bottom: 10px;
            color: #fff;
        }

        p {
            font-size: 1.1rem;
            color: #f1f1f1;
            margin-bottom: 25px;
        }

        .error-msg {
            background-color: rgba(255, 255, 255, 0.15);
            color: #ffeaea;
            font-size: 0.9rem;
            border-radius: 8px;
            padding: 10px;
            margin-bottom: 20px;
        }

        .btn-home {
            background-color: #fff;
            color: #ff416c;
            font-weight: 600;
            padding: 10px 22px;
            border-radius: 8px;
            border: none;
            transition: 0.3s;
        }

        .btn-home:hover {
            background-color: #ffeaea;
            color: #ff4b2b;
        }

        @media (max-width: 576px) {
            h1 { font-size: 2.2rem; }
            p { font-size: 1rem; }
            .error-container { padding: 25px 15px; }
        }
    </style>
</head>

<body>
    <div class="container d-flex justify-content-center align-items-center">
        <div class="error-container">
          
            <img src="${pageContext.request.contextPath}/common/images/500_error.png" alt="500 Error" class="img-fluid mx-auto d-block">
            
            <h1>500 - Server Error</h1>
            <p>Sorry, something went wrong while processing your request.</p>

            <c:if test="${requestScope['javax.servlet.error.exception'] != null}">
                <div class="error-msg">
                    Exception: ${requestScope['javax.servlet.error.exception']}
                </div>
            </c:if>

            <a href="<%= redirectUrl %>">
                <button class="btn-home">Go Back to Home</button>
            </a>
        </div>
    </div>

   
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>