<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<div class="container py-4">
    <h2>Issue New Loan</h2>
    <form method="post" action="${ctx}/loan" class="row g-3">
        <input type="hidden" name="action" value="add">
        <div class="col-md-4"><label class="form-label">Customer SSN ID *</label>
            <input name="customerSsnId" class="form-control" maxlength="7" required></div>
        <div class="col-md-4"><label class="form-label">Loan Amount *</label>
            <input type="number" step="0.01" name="loanAmount" class="form-control" required></div>
        <div class="col-md-4"><label class="form-label">Duration (months) *</label>
            <input type="number" name="lengthOfLoanDuration" class="form-control" required></div>
        <div class="col-md-4"><label class="form-label">Loan Type</label>
            <select name="loanType" class="form-select">
                <option>Home</option><option>Auto</option><option>Personal</option><option>Education</option>
            </select></div>
        <div class="col-12">
            <button class="btn btn-primary" type="submit">Issue Loan</button>
            <a class="btn btn-secondary" href="${ctx}/loan?action=list">Cancel</a>
        </div>
    </form>
</div>
<%@ include file="footer.jsp" %>
