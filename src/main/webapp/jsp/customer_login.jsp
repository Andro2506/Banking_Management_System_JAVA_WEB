<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<div class="container py-5" style="max-width:520px">
    <h2 class="mb-4">Customer NetBanking Login</h2>
    <p class="text-muted small">Module 5 - US002. Validates Username + Password
        against the customer table via <code>CustomerLoginServlet</code>.</p>
    <form method="post" action="${ctx}/customerLogin">
        <div class="mb-3">
            <label class="form-label">Username</label>
            <input name="username" class="form-control" required>
        </div>
        <div class="mb-3">
            <label class="form-label">Password</label>
            <input type="password" name="password" class="form-control" required>
        </div>
        <button class="btn btn-primary w-100" type="submit">Login</button>
        <p class="mt-3 text-muted small text-center">
            Demo: <code>rahulv</code> / <code>pass</code>
        </p>
    </form>
</div>
<%@ include file="footer.jsp" %>
