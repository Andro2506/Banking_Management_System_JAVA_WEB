<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<div class="container py-4">
    <h2>Employee Registration</h2>
    <c:if test="${not empty error}">
        <div class="alert alert-danger">${error}</div>
    </c:if>
    <form method="post" action="${ctx}/empRegister" class="row g-3">
        <div class="col-md-6">
            <label class="form-label">First Name</label>
            <input name="firstName" class="form-control" maxlength="50" required>
        </div>
        <div class="col-md-6">
            <label class="form-label">Last Name</label>
            <input name="lastName" class="form-control" maxlength="50" required>
        </div>
        <div class="col-md-6">
            <label class="form-label">Email</label>
            <input type="email" name="email" class="form-control" required>
        </div>
        <div class="col-md-6">
            <label class="form-label">Contact Number</label>
            <input name="contactNumber" class="form-control" maxlength="10" pattern="\d{10}" required>
        </div>
        <div class="col-md-6">
            <label class="form-label">Designation</label>
            <select name="designation" class="form-select" required>
                <option value="">-- Select --</option>
                <option>Clerk</option>
                <option>Manager</option>
                <option>Accountant</option>
            </select>
        </div>
        <div class="col-md-6">
            <label class="form-label">Salary</label>
            <input type="number" step="0.01" name="salary" class="form-control" required>
        </div>
        <div class="col-md-6">
            <label class="form-label">Password</label>
            <input type="password" name="password" class="form-control" maxlength="30" required>
        </div>
        <div class="col-md-6">
            <label class="form-label">Confirm Password</label>
            <input type="password" name="confirmPassword" class="form-control" maxlength="30" required>
        </div>
        <div class="col-12">
            <button type="submit" class="btn btn-primary">Register</button>
            <a href="${ctx}/jsp/employee_login.jsp" class="btn btn-link">Already registered? Login</a>
        </div>
    </form>
</div>
<%@ include file="footer.jsp" %>
