<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<%
    Integer role = (Integer) session.getAttribute("role");
    if (role == null || role != 2) {
        response.sendRedirect("../login.jsp");
        return;
    }
%>
<html>
<head>
    <title>Student Details and Marks</title>
    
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

        td input[type="number"] {
            width: 70px;
            text-align: center;
            border: 1px solid #ced4da;
            border-radius: 6px;
            padding: 4px;
        }

        .btn-icon {
            border: none;
            background: transparent;
            cursor: pointer;
            font-size: 1.3rem;
            margin: 0 3px;
        }

        .btn-icon.edit {
            color: #0d6efd;
        }

        .btn-icon.save {
            color: #198754;
        }

        .btn-icon.cancel {
            color: #dc3545;
        }

        .btn-icon.profile {
            color: #6c757d;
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
    <script src="../common/js/editableFields.js"></script>
</head>

<body>
    <jsp:include page="/common/header.jsp"/>

    <div class="container">
        <h2 class="mt-4">Student Details & Marks</h2>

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
                    <c:forEach var="s" items="${studentLists}">
                        <form action="${pageContext.request.contextPath}/staff/StaffUpdateMarksServlet" method="post">
                            <tr id="studentRow_${s.rollNo}">
                                <td>${s.rollNo}</td>
                                <td>${s.name}</td>
                                <input type="hidden" name="roll_no" value="${s.rollNo}">
                                <td><input class="editable form-control form-control-sm mx-auto" type="number" name="subject1" value="${s.subject1}" data-original="${s.subject1}" readonly></td>
                                <td><input class="editable form-control form-control-sm mx-auto" type="number" name="subject2" value="${s.subject2}" data-original="${s.subject2}" readonly></td>
                                <td><input class="editable form-control form-control-sm mx-auto" type="number" name="subject3" value="${s.subject3}" data-original="${s.subject3}" readonly></td>
                                <td><input class="editable form-control form-control-sm mx-auto" type="number" name="subject4" value="${s.subject4}" data-original="${s.subject4}" readonly></td>
                                <td>${s.total}</td>
                                <td>
                                    <button type="button" class="btn-icon edit-btn edit" onclick="enableRowEdit('studentRow_${s.rollNo}')">
                                        <i class="bi bi-pencil-square"></i>
                                    </button>
                                    <button type="submit" class="btn-icon save-btn save" style="display:none;">
                                        <i class="bi bi-check-circle-fill"></i>
                                    </button>
                                    <button type="button" class="btn-icon cancel-btn cancel" style="display:none;" onclick="cancelRowEdit('studentRow_${s.rollNo}')">
                                        <i class="bi bi-x-circle-fill"></i>
                                    </button>
                                    <a href="${pageContext.request.contextPath}/staff/StaffViewStudentProfileServlet?roll_no=${s.rollNo}" class="btn-icon profile">
                                        <i class="bi bi-person-circle"></i>
                                    </a>
                                </td>
                            </tr>
                        </form>
                    </c:forEach>
                </tbody>
            </table>
        </div>

        <div class="text-center m-4">
            <a href="${pageContext.request.contextPath}/staff/staff_home.jsp" class="back-link">← Back to Home</a>
        </div>
    </div>

    
</body>
</html>