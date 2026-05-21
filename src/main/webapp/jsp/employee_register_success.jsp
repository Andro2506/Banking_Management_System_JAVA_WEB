<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<div class="container py-4">
    <div class="alert alert-success">
        <h3 class="text-success mb-3">Employee Registration Successful</h3>
        <p><strong>Employee ID:</strong> ${employeeId}</p>
        <p><strong>Employee Name:</strong> ${employee.fullName}</p>
        <p><strong>Email:</strong> ${employee.email}</p>
        <p>Save your Employee ID securely - you will need it to log in.</p>
        <a href="${ctx}/jsp/employee_login.jsp" class="btn btn-primary">Proceed to Login</a>
    </div>
</div>
<%@ include file="footer.jsp" %>
