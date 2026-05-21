<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<div class="container py-4">
    <h2>Add Transaction</h2>
    <p class="text-muted small">Transaction ID is auto-generated. Customer details and balance
        are loaded from the customer record.</p>

    <c:if test="${not empty error}"><div class="alert alert-danger">${error}</div></c:if>
    <c:if test="${not empty success}">
        <div class="alert alert-success">${success}</div>
        <script>window.addEventListener('DOMContentLoaded', function () { alert('${success}'); });</script>
    </c:if>

    <form method="post" action="${ctx}/transaction" class="row g-3">
        <input type="hidden" name="action" value="add">
        <div class="col-md-4"><label class="form-label">Customer SSN ID *</label>
            <input name="customerSsnId" class="form-control" maxlength="7" required></div>
        <div class="col-md-4"><label class="form-label">Date</label>
            <input type="date" name="date" class="form-control"></div>
        <div class="col-md-4"><label class="form-label">Mode of Transaction</label>
            <select name="modeOfTransaction" class="form-select">
                <option>Cash</option><option>Online</option><option>Cheque</option>
                <option>NEFT</option><option>RTGS</option><option>UPI</option>
            </select></div>
        <div class="col-md-4"><label class="form-label">Amount *</label>
            <input type="number" step="0.01" name="amountOfTransaction" class="form-control" required></div>
        <div class="col-md-4"><label class="form-label">Credit / Debit *</label>
            <select name="creditDebit" class="form-select" required>
                <option>Credit</option><option>Debit</option>
            </select></div>
        <div class="col-12">
            <button class="btn btn-primary" type="submit">Submit</button>
            <a class="btn btn-secondary" href="${ctx}/transaction?action=search">Search Transactions</a>
        </div>
    </form>
</div>
<%@ include file="footer.jsp" %>
