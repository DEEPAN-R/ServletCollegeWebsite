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
    <title>Admin Timetable</title>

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

        td input[type="text"] {
            width: 90px;
            text-align: center;
            border: 1px solid #ced4da;
            border-radius: 6px;
            padding: 4px;
        }

        .btn {
            border-radius: 8px;
            transition: 0.3s;
        }

        .btn:focus {
            box-shadow: none;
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
        <h2 class="text-center mb-4 mt-4 text-danger">Admin Timetable</h2>

        <c:if test="${not empty successTimetable}">
            <div class="container text-center mb-4 mt-3 col-5">
                <div class="alert alert-success alert-dismissible d-flex align-items-center fade show" role="alert">
                    <i class="bi bi-check-circle-fill me-2" style="font-size:1.5rem;"></i>
                    <div>${successTimetable}</div>
                    <button type="button" class="btn-close ms-auto" data-bs-dismiss="alert" aria-label="Close"></button>
                </div>
                <c:remove var="successTimetable" scope="session"/>
            </div>
        </c:if>

        <c:if test="${not empty requestScope.error}">
            <div class="general-error">${requestScope.error}</div>
        </c:if>

        <div class="table-container">
            <form id="adminTimetableSection" action="${pageContext.request.contextPath}/admin/AdminUpdateTimetableServlet" method="post">
                <div class="d-flex justify-content-between align-items-center mb-3">
                    <span class="table-title">Weekly Timetable</span>
                    <div>
                        <button type="button" id="edit-btn" class="btn btn-primary btn-sm" data-bs-toggle="modal" data-bs-target="#editConfirmModal">
                            <i class="bi bi-pencil-square"></i> Edit
                        </button>
                        
                    </div>
                </div>

                <div class="table-responsive">
                    <table class="table table-bordered align-middle">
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
                                    <td>${row.day_name}</td>
                                    <td><input class="editable form-control form-control-sm mx-auto" type="text" name="${row.day_name}_period1" value="${row.period1}" data-original="${row.period1}" readonly></td>
                                    <td><input class="editable form-control form-control-sm mx-auto" type="text" name="${row.day_name}_period2" value="${row.period2}" data-original="${row.period2}" readonly></td>
                                    <td><input class="editable form-control form-control-sm mx-auto" type="text" name="${row.day_name}_period3" value="${row.period3}" data-original="${row.period3}" readonly></td>
                                    <td><input class="editable form-control form-control-sm mx-auto" type="text" name="${row.day_name}_period4" value="${row.period4}" data-original="${row.period4}" readonly></td>
                                    <td><input class="editable form-control form-control-sm mx-auto" type="text" name="${row.day_name}_period5" value="${row.period5}" data-original="${row.period5}" readonly></td>
                                    <td><input class="editable form-control form-control-sm mx-auto" type="text" name="${row.day_name}_period6" value="${row.period6}" data-original="${row.period6}" readonly></td>
                                    <td><input class="editable form-control form-control-sm mx-auto" type="text" name="${row.day_name}_period7" value="${row.period7}" data-original="${row.period7}" readonly></td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
                <div class="d-flex justify-content-end gap-3">
	            	<button type="button" class="btn btn-secondary btn-sm cancel-btn" style="display:none;" data-bs-toggle="modal" data-bs-target="#cancelConfirmModal">
	                    <i class="bi bi-x-circle"></i> Cancel
	                </button>
	                <button type="submit" class="btn btn-success btn-sm save-btn" style="display:none;">
	                    <i class="bi bi-check-circle"></i> Save
	                </button>
	            </div>
            </form>
        </div>

        <div class="text-center">
            <a href="${pageContext.request.contextPath}/admin/admin_home.jsp" class="back-link m-4">← Back to Home</a>
        </div>
    </div>


    <div class="modal fade" id="editConfirmModal" tabindex="-1" aria-labelledby="editConfirmModalLabel" aria-hidden="true">
        <div class="modal-dialog modal-dialog-centered">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title">Confirm Edit</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">Are you sure you want to edit the timetable?</div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">No</button>
                    <button type="button" class="btn btn-primary" onclick="enableEdit('adminTimetableSection')">Yes</button>
                </div>
            </div>
        </div>
    </div>

 
    <div class="modal fade" id="cancelConfirmModal" tabindex="-1" aria-labelledby="cancelConfirmModalLabel" aria-hidden="true">
        <div class="modal-dialog modal-dialog-centered">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title">Confirm Cancel</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">Are you sure you want to discard your changes?</div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">No</button>
                    <button type="button" class="btn btn-danger" onclick="cancelEdit('adminTimetableSection')">Yes</button>
                </div>
            </div>
        </div>
    </div>
</body>
</html>