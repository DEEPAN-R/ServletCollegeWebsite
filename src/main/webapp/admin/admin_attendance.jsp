<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%
    Integer role = (Integer) session.getAttribute("role");
    if (role == null || role != 1) { 
        response.sendRedirect("../login.jsp");
        return;
    }
%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Admin Attendance</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">

    <style>
        body {
            background: #f8f9fa;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }

        .table-container {
            background: #fff;
            padding: 25px;
            border-radius: 12px;
            box-shadow: 0 8px 25px rgba(0,0,0,0.5);
            margin-top: 30px;
        }

        .table-title {
            font-weight: 600;
            color: #0d6efd;
            font-size: 1.2rem;
            margin-bottom: 15px;
        }

        table {
            text-align: center;
            vertical-align: middle;
        }

        thead th {
            background-color: #6a11cb !important;
            color: #fff !important;
        }

        .general-error {
            background-color: rgba(255,0,0,0.1);
            color: #b30000;
            border-left: 4px solid #b30000;
            padding: 10px;
            border-radius: 6px;
            text-align: center;
            margin-bottom: 15px;
        }

        .back-link {
            display: inline-block;
            margin-top: 25px;
            padding: 10px 18px;
            border-radius: 8px;
            background: #6a11cb;
            color: #fff;
            text-decoration: none;
            font-weight: 500;
            transition: 0.3s;
        }

        .back-link:hover {
            background: #e6e6e6;
            color: var(--theme-color);
        }
    </style>
    <script src="../common/js/editableFields.js"></script>
</head>
<body>
    <jsp:include page="/common/header.jsp"/>

    <div class="container">
        <h2 class="text-center mb-4 mt-4 text-danger">Student Attendance</h2>
      
        <c:if test="${not empty requestScope.error}">
            <div class="general-error">${requestScope.error}</div>
        </c:if>
        

        <div class="table-container">
	        <div class="text-center mb-3">
	            <span class="table-title">Attendance for ${todayDate} (${monthName}, ${year})</span>
	        </div>
            <div class="table-responsive">
                <table class="table table-bordered align-middle">
                    <thead>
                        <tr>
                            <th>Roll No</th>
                            <th>Name</th>
                            <th>P1</th>
                            <th>P2</th>
                            <th>P3</th>
                            <th>P4</th>
                            <th>P5</th>
                            <th>P6</th>
                            <th>P7</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:choose>
                            <c:when test="${not empty requestScope.attendanceList}">
                                <c:forEach var="s" items="${requestScope.attendanceList}">
                                     <tr>
								        <td>${s['roll_no']}</td>
								        <td>${s['name']}</td>
								        <td>${s['firstPeriod']}</td>
								        <td>${s['secondPeriod']}</td>
								        <td>${s['thirdPeriod']}</td>
								        <td>${s['fourthPeriod']}</td>
								        <td>${s['fifthPeriod']}</td>
								        <td>${s['sixthPeriod']}</td>
								        <td>${s['seventhPeriod']}</td>
								    </tr>
                                </c:forEach>
                            </c:when>
                            <c:otherwise>
                                <tr>
                                    <td colspan="9" class="text-center text-muted">No attendance available for today.</td>
                                </tr>
                            </c:otherwise>
                        </c:choose>
                    </tbody>
                </table>
            </div>
        </div>

        <div class="text-center">
            <a href="${pageContext.request.contextPath}/admin/admin_home.jsp" class="back-link m-4">← Back to Home</a>
        </div>
    </div>
</body>
</html>