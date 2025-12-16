<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isErrorPage="true"%>
     <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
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
    <title>Access Denied (403)</title>

    
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f8d7da;
            color: #721c24;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
        }
        .container {
            text-align: center;
            background-color: #f5c6cb;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 4px 6px rgba(0,0,0,0.1);
            max-width: 600px;
            width: 90%;
        }
        .container img {
            width: 100%;
            max-width: 250px;
            margin-bottom: 20px;
            border-radius: 8px;
        }
        .btn {
            display: inline-block;
            margin: 8px;
            padding: 10px 20px;
            background-color: #721c24;
            color: white;
            text-decoration: none;
            border-radius: 5px;
            cursor: pointer;
        }
        .btn:hover {
            background-color: #501217;
        }
        @media (max-width: 576px) {
            .container {
                padding: 20px;
            }
            h1 {
                font-size: 1.8rem;
            }
            p {
                font-size: 1rem;
            }
        }
    </style>

    <script>
        function goBack() {
            window.history.back();
        }
    </script>
</head>

<body>
    <div class="container">
       
        <img src="${pageContext.request.contextPath}/common/images/Acess_denied.png" alt="Access Denied" class="img-fluid mx-auto d-block">

        <h1>Access Denied</h1>
        <p>You do not have permission to view this page.</p>
        <a href="<%= request.getContextPath() %>/login.jsp" class="btn">Go to Login</a>
        <a href="<%= redirectUrl %>" class="btn">Go Back to Home</a>
    </div>

    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>