<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%
    Integer role = (Integer) session.getAttribute("role");
    if (role == null || role != 1) { 
        response.sendRedirect("../login.jsp");
        return;
    }
%>
<html>
<head>
    <title>Add New User</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">

    <style>
        :root {
            --theme-color: #007bff;
        }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: #f8f9fa;
        }

        h2 {
            text-align: center;
            margin-bottom: 30px;
            color: #fff;
            font-weight: 700;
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
            max-width: 600px;
            margin: 50px auto;
        }

        .glass-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 12px 40px rgba(0, 0, 0, 0.3);
        }

        .glass-card label {
            font-weight: 500;
            display: block;
            margin-bottom: 6px;
        }

        .glass-card input,
        .glass-card select,
        .glass-card textarea {
            width: 100%;
            padding: 10px 12px;
            margin-bottom: 20px;
            border-radius: 8px;
            border: none;
            background: rgba(255, 255, 255, 0.2);
            color: #fff;
            resize: none;
        }
		.glass-card select{
			color: #000000 !important;
		}
        .glass-card input::placeholder,
        .glass-card textarea::placeholder {
            color: rgba(255, 255, 255, 0.7);
        }

        .glass-card input:focus,
        .glass-card select:focus,
        .glass-card textarea:focus {
            outline: none;
            box-shadow: 0 0 5px rgba(106,17,203,0.6);
            background: rgba(255, 255, 255, 0.25);
        }

        .btn {
            padding: 10px 18px;
            border-radius: 6px;
            border: none;
            cursor: pointer;
            font-weight: 500;
            transition: 0.3s;
            
        }

        .save-btn {
            background: #6a11cb !important;
            color: #fff !important;
        }

        .save-btn:hover {
            background: #fff !important;
            color: #6a11cb !important;
        }

        .msg, .error {
            text-align: center;
            font-weight: 600;
            margin-bottom: 15px;
            padding: 10px;
            border-radius: 8px;
        }

        .msg {
            background-color: rgba(0, 128, 0, 0.1);
            color: green;
            border-left: 4px solid green;
        }

        .error {
            background-color: rgba(255, 0, 0, 0.15);
            color: #fff !important;
            border-left: 4px solid #c00;
        }
		.general-error{
			text-align: center;
            font-weight: 600;
            margin-bottom: 10px;
            padding: 10px;
            border-radius: 8px;
			background-color: rgba(255, 0, 0, 0.15);
            color: #c00;
            border-left: 4px solid #c00;
		}
        .back-link {
            display: inline-block;
            margin-top: 10px;
            padding: 10px 18px;
            border-radius: 8px;
            background: rgba(255, 255, 255, 0.8);
            color: var(--theme-color);
            text-decoration: none;
            font-weight: 500;
            transition: 0.3s;
        }

        .back-link:hover {
            background: rgba(255, 255, 255, 1);
            transform: scale(1.05);
        }
    </style>
    <script src="../common/js/editableFields.js"></script>
</head>
<body>
    <jsp:include page="/common/header.jsp"/>

    <div class="container">
        <div class="row justify-content-center">
            <div class="col-12 col-sm-10 col-md-8 col-lg-6">
				<h2 class="text-center mb-4 mt-4 text-danger">Add New User</h2>

                <c:if test="${not empty successMsg}">
                    <div class="container text-center mb-4 mt-3 col-10">
                        <div class="alert alert-success alert-dismissible d-flex align-items-center fade show" role="alert">
                            <i class="bi bi-check-circle-fill me-2" style="font-size:1.5rem;"></i>
                            <div>${successMsg}</div>
                            <button type="button" class="btn-close ms-auto" data-bs-dismiss="alert" aria-label="Close"></button>
                        </div>
                        <c:remove var="successMsg" scope="session"/>
                    </div>
                </c:if>

                <c:if test="${not empty requestScope.error}">
                    <div class="general-error">${requestScope.error}</div>
                </c:if>
                <div class="glass-card">

                    <form action="${pageContext.request.contextPath}/admin/AdminSaveUserServlet" method="post">
                        <label>Username:</label>
                        <input type="text" name="username" value="${requestScope.usernameValue}" placeholder="Enter username" required>
                        <c:if test="${not empty requestScope.usernameError}">
                            <div class="error">${requestScope.usernameError}</div>
                        </c:if>

                        <label>Password:</label>
                        <input type="password" name="password" placeholder="Enter password" required>
                        <c:if test="${not empty requestScope.passwordError}">
                            <div class="error">${requestScope.passwordError}</div>
                        </c:if>

                        <label>Role:</label>
                        <select name="role" required>
                            <option value="">-- Select Role --</option>
                            <option value="1" ${requestScope.roleValue == 1 ? 'selected' : ''}>Admin</option>
                            <option value="2" ${requestScope.roleValue == 2 ? 'selected' : ''}>Staff</option>
                            <option value="3" ${requestScope.roleValue == 3 ? 'selected' : ''}>Student</option>
                        </select>

                        <label>Name:</label>
                        <input type="text" name="name" value="${requestScope.nameValue}" placeholder="Enter full name" required>

                        <label>Date of Birth:</label>
                        <input type="date" name="dob" value="${requestScope.dobValue}" required>

                        <label>Email:</label>
                        <input type="email" name="email" value="${requestScope.emailValue}" placeholder="Enter email" required>
                        <c:if test="${not empty requestScope.emailError}">
                            <div class="error">${requestScope.emailError}</div>
                        </c:if>

                        <label>Address:</label>
                        <textarea name="address" rows="3" placeholder="Enter address">${requestScope.addressValue}</textarea>

                        <label>Description:</label>
                        <textarea name="description" rows="2" placeholder="Description">${requestScope.descriptionValue}</textarea>
						<div class="col-12 d-flex justify-content-center align-items-center">
                        	<button type="submit" class="btn save-btn">Save User</button>
                        </div>
                    </form>

                    <div class="text-center mt-3">
                        <a href="${pageContext.request.contextPath}/admin/admin_home.jsp" class="back-link">← Back to Home</a>
                    </div>
                </div>

            </div>
        </div>
    </div>
</body>
</html>