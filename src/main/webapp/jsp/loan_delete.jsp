<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<div class="container py-4">
    <h2>Delete Loan #${loan.loanId}</h2>
    <div class="alert alert-warning">Please review the details below before confirming deletion.</div>
    <table class="table table-bordered w-auto">
        <tr><th>Loan ID</th><td>${loan.loanId}</td></tr>
        <tr><th>Customer SSN</th><td>${loan.customerSsnId}</td></tr>
        <tr><th>Amount</th><td>&#8377; <fmt:formatNumber value="${loan.loanAmount}" type="number" minFractionDigits="2"/></td></tr>
        <tr><th>Duration</th><td>${loan.lengthOfLoanDuration} months</td></tr>
        <tr><th>Type</th><td>${loan.loanType}</td></tr>
    </table>
    <form method="post" action="${ctx}/loan" class="d-inline"
          onsubmit="return confirm('Permanently delete loan #${loan.loanId}?');">
        <input type="hidden" name="action" value="delete">
        <input type="hidden" name="loanId" value="${loan.loanId}">
        <button class="btn btn-danger" type="submit">Confirm Delete</button>
        <a class="btn btn-secondary" href="${ctx}/loan?action=list">Cancel</a>
    </form>
</div>
<%@ include file="footer.jsp" %>
