<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%
    response.setHeader("Cache-Control","no-cache, no-store, must-revalidate");
    response.setHeader("Pragma","no-cache");
    response.setDateHeader("Expires", 0);
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login - College Website</title>
    
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    
    <style>
        :root {
            --theme-color: #007bff;
            --form-gradient-start: #6a11cb;
            --form-gradient-end: #2575fc;
        }

        body {
            background: #f0f2f5;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }

        .site-header {
            background-color: var(--theme-color);
            color: #fff;
            text-align: center;
            padding: 20px 0;
            font-size: 2rem;
            font-weight: bold;
            box-shadow: 0 4px 6px rgba(0,0,0,0.1);
        }

        .login-container {
            padding: 30px;
            border-radius: 12px;
            background: linear-gradient(to right, var(--form-gradient-start), var(--form-gradient-end));
            box-shadow: 0 8px 20px rgba(0,0,0,0.2);
            color: #fff;
            margin-top: 40px;
        }

        .login-container label {
            font-weight: 500;
        }

        .login-container input.form-control {
            border-radius: 6px;
        }

        .login-container input[type="submit"] {
            background-color: #fff;
            color: var(--form-gradient-end);
            font-weight: bold;
            border: none;
            border-radius: 6px;
            transition: 0.3s;
        }
        .login-container input[type="submit"]:hover {
            background-color: #e0e0e0;
            transform: scale(1.02);
            cursor: pointer;
        }

        .error-box {
            background-color: rgba(255, 0, 0, 0.15);
            color: #c00;
            border-left: 4px solid #c00;
            padding: 10px;
            margin-bottom: 12px;
            border-radius: 6px;
        }

        .field-error {
            font-size: 0.85em;
            background-color: rgba(255, 255, 255, 0.2);
            padding: 3px 6px;
            border-radius: 4px;
            display: inline-block;
            margin-top: 4px;
        }

        .logout-message {
            background-color: rgba(0,255,0,0.15);
            color: green;
            border-left: 4px solid green;
            padding: 10px;
            margin-bottom: 12px;
            border-radius: 6px;
        }
    </style>
</head>
<body>

    <div class="site-header">
        College Website
    </div>

    <div class="container">
        <div class="row justify-content-center align-items-center">
            <div class="col-12 col-md-8 col-lg-6">
            
                <c:if test="${not empty requestScope.error}">
                    <div class="error-box mt-3">${requestScope.error}</div>
                    <c:remove var="error"/>
                    
                </c:if>

                <c:if test="${not empty param.logoutMsg}">
                    <div class="logout-message">${param.logoutMsg}</div>
                </c:if>
                <div class="login-container">

                    <h3 class="text-center mb-4">Login</h3>

                    <form action="${pageContext.request.contextPath}/login" method="post">
                        
                        <div class="mb-3 col-10 ps-5">
                            <label for="username" class="form-label">Username:</label>
                            <input id="username" type="text" name="username" class="form-control " placeholder="Enter username or email" required />
                            <c:if test="${not empty requestScope.usernameError}">
                                <div class="field-error mt-2">${requestScope.usernameError}</div>
                            	<c:remove var="usernameError"/>
                            </c:if>
                        </div>

                        <div class="mb-3 col-10 ps-5">
                            <label for="password" class="form-label">Password:</label>
                            <input id="password" type="password" name="password" class="form-control" placeholder="Enter password" required />
                            <c:if test="${not empty requestScope.passwordError}">
                                <div class="field-error mt-2">${requestScope.passwordError}</div>
                                <c:remove var="passwordError"/>
                            </c:if>
                        </div>

                        <div class="flex-row d-flex justify-content-end mt-4 me-5">
                            <input type="submit" value="Login" class="btn btn-light">
                        </div>

                    </form>
                </div>
            </div>
        </div>
    </div>

   
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>