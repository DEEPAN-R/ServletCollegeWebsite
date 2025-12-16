<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%
    Integer role = (Integer) session.getAttribute("role");
    if (role == null || session == null) {
        response.sendRedirect(request.getContextPath() +"/login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Header</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">


<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet">

<style>
    :root {
        --theme-color: #007bff;
    }

    .header-container {
        background-color: var(--theme-color);
        color: #fff;
        padding: 15px 20px;
    }

    .header-container a {
        
        text-decoration: none;
        margin-left: 10px;
        transition: 0.3s;
    }

    

    .profile-icon {
        background: #6a11cb;
        color: #fff;
        border-radius: 50%;
        width: 50px;
        height: 50px;
        display: inline-flex;
        align-items: center;
        justify-content: center;
        font-size: 40px;
        margin-left: 10px;
        transition: 0.3s;
    }

    .profile-icon:hover {
        background-color: #e0e0e0;
        color: #6a11cb;
        transform: scale(1.1);
    }
	.logout-icon{
		background: #fff;
        color: #FF0000;
        border-radius: 50%;
        width: 50px;
        height: 50px;
        display: inline-flex;
        align-items: center;
        justify-content: center;
        font-size: 35px;
        margin-left: 10px;
        transition: 0.3s;
	}
	.logout-icon:hover {
        background-color: #FF0000;
        color: #fff;
        transform: scale(1.1);
    }
   

</style>
</head>
<body>

<div class="header-container">
    <div class="container">
        <div class="row justify-content-end">
            
            <div class="col-auto pe-5 text-md-end mb-1 ">
                <h4>Username:<span class="ps-2">${sessionScope.username}</span></h4>
                <h4>Role:<span class="ps-2"> 
                    <c:choose>
                        <c:when test="${sessionScope.role == 1}">Admin</c:when>
                        <c:when test="${sessionScope.role == 2}">Staff</c:when>
                        <c:when test="${sessionScope.role == 3}">Student</c:when>
                    </c:choose>
                </span></h4>
            </div>

            <div class=" col-auto  ps-4 text-md-end m-1 ">
                <a href="${pageContext.request.contextPath}/ProfileServlet" class="profile-icon">
                    <i class="bi bi-person-fill"></i>
                </a>
            </div>

            <div class="col-auto  ps-2 text-md-end m-1">
                <a href="${pageContext.request.contextPath}/LogoutServlet" class="logout-icon">
                    <i class="bi bi-box-arrow-right ps-1"></i>
                </a>
            </div>

        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>