<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%
    Integer role = (Integer) session.getAttribute("role");
    if (role == null || role != 1) { 
        response.sendRedirect("../login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Topper Details</title>
    <style>
        :root {
            --theme-color: #007bff;
        }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #f8f9fa;
        }

        h2 {
            text-align: center;
            margin-bottom: 30px;
           
            font-weight: 700;
            color: #6a11cb !important;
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

        .table-wrapper {
            margin: 30px;
          
            border-radius: 10px;
            overflow: hidden;
            box-shadow: 0 8px 20px rgba(0,0,0,0.2);
            background-color: #fff;
        }

        table {
            
            border-collapse: collapse;
        }

        th, td {
            padding: 12px;
            text-align: center;
            border: 1px solid #ddd;
        }

        thead th {
            background-color: #6a11cb !important;
            color: #fff !important;
            font-weight: 600;
            
        }

        td {
            color: #333;
        }

        .no-data {
            text-align: center;
            font-weight: bold;
            padding: 15px;
            color: red;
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

        @media (max-width: 768px) {
            .table-wrapper {
                margin: 20px 15px;
            }

            th, td {
                padding: 8px;
            }
        }
    </style>
</head>
<body>
    <jsp:include page="/common/header.jsp"/>

    <h2 class="mt-4">Topper Details</h2>

    <c:if test="${not empty requestScope.error}">
        <div class="general-error">${requestScope.error}</div>
    </c:if>

    
    <div class="table-wrapper table-responsive">
        <h4 class="text-center mt-3 mb-3">Topper List</h4>
        <c:choose>
            <c:when test="${not empty sessionScope.topStudents}">
                <table class="table mb-0 table-bordered">
                    <thead class="text-center">
                        <tr>
                            <th>Topper Name</th>
                            <th>Total Mark</th>
                            <th>Rank</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="student" items="${sessionScope.topStudents}">
                            <tr>
                                <td>${student.name}</td>
                                <td>${student.total}</td>
                                <td>${student.rank}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:when>
            <c:otherwise>
                <div class="no-data">No toppers available</div>
            </c:otherwise>
        </c:choose>
    </div>

    <!-- Subject Wise Topper List -->
    <div class="table-wrapper table-responsive">
        <h4 class="text-center mt-3 mb-3">Subject Wise Topper List</h4>
        <c:choose>
            <c:when test="${not empty sessionScope.subjectToppers}">
                <table class="table mb-0 table-bordered">
                    <thead class="text-center">
                        <tr>
                            <th>Subject Name</th>
                            <th>Topper Name</th>
                            <th>Total Mark</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="subject" items="${sessionScope.subjectToppers}">
                            <tr>
                                <td>${subject.subject}</td>
                                <td>${subject.name}</td>
                                <td>${subject.marks}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:when>
            <c:otherwise>
                <div class="no-data">No subject toppers available</div>
            </c:otherwise>
        </c:choose>
    </div>

    <div class="text-center mb-3">
        <a href="${pageContext.request.contextPath}/admin/admin_home.jsp" class="back-link">← Back to Home</a>
    </div>
</body>
</html>