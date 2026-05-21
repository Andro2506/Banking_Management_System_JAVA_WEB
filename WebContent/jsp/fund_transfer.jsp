<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<div class="container py-4" style="max-width:720px">
    <h2>Fund Transfer (Module 7 - US004)</h2>
    <p class="text-muted small">Transfers funds between two accounts atomically.
        Source must hold sufficient funds (per the account-type rules).</p>

    <c:if test="${not empty success}"><div class="alert alert-success">${success}</div></c:if>
    <c:if test="${not empty error}"><div class="alert alert-danger">${error}</div></c:if>

    <form method="post" action="${ctx}/fundTransfer" class="row g-3">
        <div class="col-md-6"><label class="form-label">Source Account *</label>
            <input name="sourceAccount" class="form-control" required></div>
        <div class="col-md-6"><label class="form-label">Destination Account *</label>
            <input name="destinationAccount" class="form-control" required></div>
        <div class="col-md-6"><label class="form-label">Amount *</label>
            <input type="number" step="0.01" name="amount" class="form-control" required></div>
        <div class="col-12">
            <button class="btn btn-primary" type="submit">Transfer</button>
            <a class="btn btn-secondary" href="${ctx}/jsp/home.jsp">Back</a>
        </div>
    </form>
</div>
<%@ include file="footer.jsp" %>
