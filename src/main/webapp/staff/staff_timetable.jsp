<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%
    Integer role = (Integer) session.getAttribute("role");
    if (role == null || role != 2) {
        response.sendRedirect("../login.jsp");
        return;
    }
%>
<html>
<head>
    <title>Staff Timetable</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        :root {
            --theme-color: #007bff;
        }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: #f8f9fa;
            color: #333;
        }

        h2 {
            text-align: center;
            margin-bottom: 30px;
            font-weight: 700;
            color: #fff;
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

        .timetable-table thead th {
            background-color: #6a11cb;
            color: #fff;
            text-align: center;
            font-weight: 600;
        }

        .timetable-table tbody td {
            background-color: #fff;
            color: #333;
            text-align: center;
            vertical-align: middle;
            padding: 10px;
        }

        .back-link {
            display: inline-block;
            margin-top: 20px;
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

        .table-wrapper {
            margin: 30px;
            border-radius: 10px;
            overflow: hidden;
            box-shadow: 0 8px 20px rgba(0,0,0,0.2);
            background: #fff;
            padding: 20px;
        }
    </style>
</head>
<body>
    <jsp:include page="/common/header.jsp"/>

    <h2 class="mt-3">Staff Timetable</h2>

    <c:if test="${not empty requestScope.error}">
        <div class="general-error">${requestScope.error}</div>
    </c:if>

    <div class="table-wrapper table-responsive">
        <table class="table table-bordered timetable-table mb-0">
            <thead>
                <tr>
                    <th>Day</th>
                    <th>Period 1</th>
                    <th>Period 2</th>
                    <th>Period 3</th>
                    <th>Period 4</th>
                    <th>Period 5</th>
                    <th>Period 6</th>
                    <th>Period 7</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="row" items="${timetableList}">
                    <tr>
                        <td><b>${row.day_name}</b></td>
                        <td>${row.period1}</td>
                        <td>${row.period2}</td>
                        <td>${row.period3}</td>
                        <td>${row.period4}</td>
                        <td>${row.period5}</td>
                        <td>${row.period6}</td>
                        <td>${row.period7}</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>

    <div class="text-center">
        <a href="${pageContext.request.contextPath}/staff/staff_home.jsp" class="back-link mb-4">← Back to Home</a>
    </div>
</body>
</html>