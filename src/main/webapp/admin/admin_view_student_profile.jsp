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
<html>
<head>
    <title>Admin - View Student Profile</title>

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

        .glass-card input:read-only,
        .glass-card textarea:read-only {
            background: rgba(255, 255, 255, 0.1);
            color: #eee;
        }

        .btn {
            padding: 8px 18px;
            margin: 5px;
            border-radius: 6px;
            border: none;
            cursor: pointer;
            font-weight: 500;
            transition: 0.3s;
        }

        .edit-btn { background: #6a11cb !important; color: #fff !important; }
        .edit-btn:hover { background: #fff !important; color: #6a11cb !important; }

        .save-btn { background: var(--theme-color) !important; color: #fff !important; }
        .save-btn:hover { background: #fff !important; color: var(--theme-color) !important; }

        .cancel-btn { background: #FF0000 !important; color: #fff !important; }
        .cancel-btn:hover { background: #fff !important; color: #FF0000 !important; }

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

    <div class="container">
        <div class="row justify-content-center">
            <div class="col-12 col-md-8 col-lg-6">

                <h2 class="text-center mb-4 mt-4 text-danger">Student Profile</h2>

                <c:if test="${not empty success}">
                    <div class="container text-center mb-4 mt-3 col-10">
                        <div class="alert alert-success alert-dismissible d-flex align-items-center fade show" role="alert">
                            <i class="bi bi-check-circle-fill me-2" style="font-size:1.5rem;"></i>
                            <div>${success}</div>
                            <button type="button" class="btn-close ms-auto" data-bs-dismiss="alert" aria-label="Close"></button>
                        </div>
                        <c:remove var="success" scope="session"/>
                    </div>
                </c:if>

                <c:if test="${not empty error}">
                    <div class="general-error">${error}</div>
                    <c:remove var="error" scope="session"/>
                </c:if>

                <div class="glass-card">
                    <form id="adminViewStudentProfileSection" action="${pageContext.request.contextPath}/admin/AdminUpdateStudentServlet" method="post">
                        <input type="hidden" name="roll_no" value="${roll_no}">

                        <label>Roll No:</label>
                        <input type="text" value="${roll_no}" readonly>

                        <label>Name:</label>
                        <input class="editable" type="text" name="name" value="${name}" data-original="${name}" readonly required>

                        <label>Email:</label>
                        <input class="editable" type="email" name="email" value="${email}" data-original="${email}" readonly required>

                        <label>Date of Birth:</label>
                        <input class="editable" type="date" name="dob" value="${dob}" data-original="${dob}" readonly required>

                        <label>Address:</label>
                        <input class="editable" type="text" name="address" value="${address}" data-original="${address}" readonly>

                        <label>Description:</label>
                        <textarea class="editable" name="description" rows="4" data-original="${description}" readonly>${description}</textarea>

                        <button type="button" id="edit-btn" class="btn edit-btn" data-bs-toggle="modal" data-bs-target="#editConfirmModal">Edit</button>
                        <button type="submit" class="btn save-btn" style="display:none;">Save</button>
                        <button type="button" class="btn cancel-btn" style="display:none;" data-bs-toggle="modal" data-bs-target="#cancelConfirmModal">Cancel</button>

                        <div class="d-flex justify-content-end pe-3">
                            <a href="${pageContext.request.contextPath}/admin/AdminStudentDetailsServlet" class="back-link">← Back to Student List</a>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>


    <div class="modal fade" id="editConfirmModal" tabindex="-1" aria-labelledby="editConfirmModalLabel" aria-hidden="true">
      <div class="modal-dialog modal-dialog-centered">
        <div class="modal-content">
          <div class="modal-header">
            <h5 class="modal-title" id="editConfirmModalLabel">Confirm Edit</h5>
            <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
          </div>
          <div class="modal-body">
            Are you sure you want to enable editing for this student’s profile?
          </div>
          <div class="modal-footer">
            <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">No</button>
            <button type="button" class="btn btn-primary" onclick="enableProfileEdit('adminViewStudentProfileSection')">Yes</button>
          </div>
        </div>
      </div>
    </div>

    
    <div class="modal fade" id="cancelConfirmModal" tabindex="-1" aria-labelledby="cancelConfirmModalLabel" aria-hidden="true">
      <div class="modal-dialog modal-dialog-centered">
        <div class="modal-content">
          <div class="modal-header">
            <h5 class="modal-title" id="cancelConfirmModalLabel">Confirm Cancel</h5>
            <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
          </div>
          <div class="modal-body">
            Are you sure you want to discard your changes?
          </div>
          <div class="modal-footer">
            <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">No</button>
            <button type="button" class="btn btn-danger" onclick="cancelProfileEdit('adminViewStudentProfileSection')">Yes</button>
          </div>
        </div>
      </div>
    </div>

</body>
</html>