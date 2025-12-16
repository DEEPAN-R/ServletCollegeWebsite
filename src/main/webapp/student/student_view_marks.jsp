<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%
	Integer role = (Integer) session.getAttribute("role");
	if (role == null || role != 3) {
	    response.sendRedirect("../login.jsp");
	    return;
	}
%>

<html>
<head>
    <title>Marks</title>
    <style>
        :root {
            --theme-color: #007bff;
        }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            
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

       
        .table-wrapper {
            
            margin: 30px;
            border-radius: 10px;
            overflow: hidden;
            box-shadow: 0 8px 20px rgba(0,0,0,0.2);
            background-color: #fff;
        }

    
        .marks-table thead th {
            background-color: #6a11cb;;
            color: #fff;
            text-align: center;
            font-weight: 600;
        }

        .marks-table tbody td {
            text-align: center;
            padding: 12px;
            color: #333;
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

    </style>
</head>
<body>
    <jsp:include page="/common/header.jsp"/>

    <h2 class="mt-5">Marks Details</h2>

    <c:if test="${not empty requestScope.error}">
        <div class="general-error">${requestScope.error}</div>
    </c:if>

    <div class="table-wrapper table-responsive mt-5">
        <table class="table marks-table table-bordered mb-0">
            <thead>
                <tr>
                    <th>Roll No</th>
                    <th>Name</th>
                    <th>Subject 1</th>
                    <th>Subject 2</th>
                    <th>Subject 3</th>
                    <th>Subject 4</th>
                    <th>Total</th>
                </tr>
            </thead>
            <tbody>
                <tr>
                    <td>${roll_no}</td>
                    <td>${name}</td>
                    <td>${subject1}</td>
                    <td>${subject2}</td>
                    <td>${subject3}</td>
                    <td>${subject4}</td>
                    <td>${total}</td>
                </tr>
            </tbody>
        </table>
    </div>

    <div class="text-center">
        <a href="${pageContext.request.contextPath}/student/student_home.jsp" class="back-link mb-5">← Back</a>
    </div>
</body>
</html>