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
    <title>Student Profile</title>
    <style>
        :root {
            --theme-color: #007bff;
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

        
        .glass-card input {
            width: 100%;
            padding: 10px 12px;
            margin-bottom: 20px;
            border-radius: 8px;
            border: none;
            background: rgba(255, 255, 255, 0.2);
            color: #fff;
        }

        .glass-card input:read-only {
            background: rgba(255, 255, 255, 0.1);
            color: #eee;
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

    
        body {
            
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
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
</head>
<body>
    <jsp:include page="/common/header.jsp"/>

    <div class="container">
        <div class="row justify-content-center">
            <div class="col-12 col-md-8 col-lg-6">
                
                <h2 class="text-center mb-4 mt-4 text-danger">Student Profile</h2>

                
                <c:if test="${not empty requestScope.error}">
                    <div class="general-error">${requestScope.error}</div>
                </c:if>

                <div class="glass-card">

                    <form>
                        <div class="mb-3">
                            <label>Roll Number:</label>
                            <input type="text" name="roll_no" value="${roll_no}" readonly>
                        </div>

                        <div class="mb-3">
                            <label>Name:</label>
                            <input type="text" name="name" value="${name}" readonly>
                        </div>

                        <div class="mb-3">
                            <label>Date of Birth:</label>
                            <input type="date" name="dob" value="${dob}" readonly>
                        </div>

                        <div class="mb-3">
                            <label>Email:</label>
                            <input type="email" name="email" value="${email}" readonly>
                        </div>

                        <div class="mb-3">
                            <label>Address:</label>
                            <input type="text" name="address" value="${address}" readonly>
                        </div>

                        <div class="mb-3">
                            <label>Description:</label>
                            <input type="text" name="description" value="${description}" readonly>
                        </div>

                        <a href="${pageContext.request.contextPath}/student/student_home.jsp" class="back-link">← Back</a>
                    </form>

                </div>
            </div>
        </div>
    </div>
</body>
</html>