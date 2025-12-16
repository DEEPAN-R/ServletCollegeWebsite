<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%
response.setHeader("Cache-Control","no-cache, no-store, must-revalidate"); 
response.setHeader("Pragma","no-cache"); 
response.setDateHeader("Expires", 0); 
%>
<%
    Integer role = (Integer) session.getAttribute("role");
    if (role == null || role != 1) { 
        response.sendRedirect("../login.jsp");
        return;
    }
%>
<html>
<head>
    <title>Admin Home</title>
    <style>
        :root {
            --theme-color: #007bff;
        }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: #f8f9fa;
        }

        .glass-card {
            background: linear-gradient(135deg, #6a11cb, #2575fc);
            border-radius: 15px;
            padding: 30px 20px;
            box-shadow: 0 8px 32px rgba(0, 0, 0, 0.2);
            backdrop-filter: blur(10px);
            -webkit-backdrop-filter: blur(10px);
            border: 1px solid rgba(255, 255, 255, 0.2);
            color: #fff;
            transition: transform 0.3s, box-shadow 0.3s;
            text-align: center;
            margin-top: 45px;
        }

        .glass-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 12px 40px rgba(0, 0, 0, 0.3);
        }

        .card-title {
            font-size: 1.5rem;
            font-weight: bold;
            margin-bottom: 20px;
        }

        .card-link {
            display: inline-block;
            padding: 10px 20px;
            border-radius: 8px;
            text-decoration: none;
            color: var(--theme-color);
            font-weight: 500;
            background: rgba(255, 255, 255, 0.8);
            transition: 0.3s;
            margin-top: 18px;
        }

        .card-link:hover {
            background: rgba(255, 255, 255, 1);
            transform: scale(1.05);
        }

        

        .general-error {
            background-color: rgba(255, 0, 0, 0.15);
            color: #c00;
            border-left: 4px solid #c00;
            padding: 10px;
            margin-bottom: 20px;
            border-radius: 6px;
            text-align: center;
        }
    </style>
    <script src="../common/js/editableFields.js"></script>
</head>
<body>
    <jsp:include page="/common/header.jsp"/>

    <c:if test="${not empty sessionScope.successLogin}">
        <div class="container text-center mb-3 mt-3 col-4">
            <div class="alert alert-success alert-dismissible d-flex align-items-center fade show" role="alert">
                <i class="bi bi-check-circle-fill me-2" style="font-size:1.5rem;"></i>
                <div>${sessionScope.successLogin}</div>
                <button type="button" class="btn-close ms-auto" data-bs-dismiss="alert" aria-label="Close"></button>
            </div>
            <c:remove var="successLogin" scope="session"/>
        </div>
    </c:if>

    <div class="container">
        <div class="row justify-content-center g-4">

            <div class="col-12 col-md-6">
                <div class="glass-card">
                    <div class="card-title">Student Details</div>
                    <a href="${pageContext.request.contextPath}/admin/AdminStudentDetailsServlet" class="card-link">View Details</a>
                </div>
            </div>

            <div class="col-12 col-md-6">
                <div class="glass-card">
                    <div class="card-title">Timetable</div>
                    <a href="${pageContext.request.contextPath}/admin/AdminTimetableServlet" class="card-link">View Timetable</a>
                </div>
            </div>

            <div class="col-12 col-md-6">
                <div class="glass-card">
                    <div class="card-title">Attendance</div>
                    <a href="${pageContext.request.contextPath}/admin/AdminAttendanceServlet" class="card-link">Manage Attendance</a>
                </div>
            </div>

            <div class="col-12 col-md-6">
                <div class="glass-card">
                    <div class="card-title">Add User</div>
                    <a href="${pageContext.request.contextPath}/admin/AdminAddUserServlet" class="card-link">Add New User</a>
                </div>
            </div>

            <div class="col-12 col-md-6 mb-4">
                <div class="glass-card">
                    <div class="card-title">Topper Details</div>
                    <a href="${pageContext.request.contextPath}/admin/AdminTopperServlet" class="card-link">View Topper</a>
                </div>
            </div>

        </div>
    </div>
</body>
</html>