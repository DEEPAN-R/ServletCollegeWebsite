<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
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
    <title>Admin - Student Details</title>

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
            margin-top: 20px;
        }

        h2 {
            color: #0d6efd;
            font-weight: 600;
            text-align: center;
            margin-top: 20px;
        }

        table {
            text-align: center;
        }

        thead th {
            background-color: #6a11cb !important;
            color: white !important;
            vertical-align: middle;
        }

        .btn-icon {
            border: none;
            background: transparent;
            cursor: pointer;
            font-size: 1.3rem;
            margin: 0 3px;
        }

        .btn-icon.profile {
            color: #6c757d;
        }

        .btn-icon.delete {
            color: #dc3545;
        }

        .btn-icon:hover {
            transform: scale(1.2);
        }

        .general-error {
            background-color: rgba(255, 0, 0, 0.1);
            color: #b30000;
            border-left: 4px solid #b30000;
            padding: 10px;
            border-radius: 6px;
            text-align: center;
            margin-bottom: 15px;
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

    <script>
        function confirmDelete(rollNo) {
            if (confirm("Are you sure you want to delete this student?")) {
                window.location.href = "${pageContext.request.contextPath}/admin/AdminDeleteStudentServlet?roll_no=" + rollNo;
            }
        }
    </script>
    <script src="../common/js/editableFields.js"></script>
</head>

<body>
    <jsp:include page="/common/header.jsp"/>

    <div class="container">
        <h2 class="mt-4">Student Details</h2>
        <c:if test="${not empty sessionScope.successDelete}">
	        <div class="container text-center mb-3 mt-3 col-5">
	            <div class="alert alert-success alert-dismissible d-flex align-items-center fade show" role="alert">
	                <i class="bi bi-check-circle-fill me-2" style="font-size:1.5rem;"></i>
	                <div>${sessionScope.successDelete}</div>
	                <button type="button" class="btn-close ms-auto" data-bs-dismiss="alert" aria-label="Close"></button>
	            </div>
	            <c:remove var="successDelete" scope="session"/>
	        </div>
	    </c:if>

        <c:if test="${not empty requestScope.error}">
            <div class="general-error">${requestScope.error}</div>
        </c:if>

        <div class="table-container table-responsive">
            <table class="table table-bordered align-middle">
                <thead>
                    <tr>
                        <th>Roll No</th>
                        <th>Name</th>
                        <th>Subject 1</th>
                        <th>Subject 2</th>
                        <th>Subject 3</th>
                        <th>Subject 4</th>
                        <th>Total</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="s" items="${requestScope.studentList}">
                        <tr>
                            <td>${s.roll_no}</td>
                            <td>${s.name}</td>
                            <td>${s.subject1}</td>
                            <td>${s.subject2}</td>
                            <td>${s.subject3}</td>
                            <td>${s.subject4}</td>
                            <td>${s.total}</td>
                            <td>
                                <a href="${pageContext.request.contextPath}/admin/AdminStudentProfileServlet?roll_no=${s.roll_no}" class="btn-icon profile" title="View Profile">
                                    <i class="bi bi-person-circle"></i>
                                </a>
                                <button type="button" class="btn-icon delete" title="Delete Student" onclick="confirmDelete(${s.roll_no})">
                                    <i class="bi bi-trash-fill"></i>
                                </button>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>

        <div class="text-center m-4">
            <a href="${pageContext.request.contextPath}/admin/admin_home.jsp" class="back-link">← Back to Home</a>
        </div>
    </div>
</body>
</html>