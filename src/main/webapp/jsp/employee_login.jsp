<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<div class="container py-5" style="max-width:520px">
    <h2 class="mb-4">Employee Login</h2>
    <c:if test="${not empty param.msg && param.msg eq 'session-expired'}">
        <div class="alert alert-warning">Your session has expired. Please log in again.</div>
    </c:if>
    <c:if test="${not empty param.msg && param.msg eq 'logged-out'}">
        <div class="alert alert-info">You have been logged out.</div>
    </c:if>
    <c:if test="${not empty error}">
        <div class="alert alert-danger">${error}</div>
    </c:if>
    <form method="post" action="${ctx}/empLogin">
        <div class="mb-3">
            <label class="form-label">Employee ID</label>
            <input name="employeeId" class="form-control" maxlength="10" required>
        </div>
        <div class="mb-3">
            <label class="form-label">Password</label>
            <input type="password" name="password" class="form-control" maxlength="30" required>
        </div>
        <button class="btn btn-primary w-100" type="submit">Login</button>
        <p class="mt-3 text-center">
            New here? <a href="${ctx}/empRegister">Register</a>
        </p>
        <p class="text-center text-muted small">
            Demo credentials: try <code>1000001</code> / <code>pass123</code>
        </p>
    </form>
</div>
<%@ include file="footer.jsp" %>
