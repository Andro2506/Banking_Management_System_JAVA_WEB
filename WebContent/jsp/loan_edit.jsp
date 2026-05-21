<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<div class="container py-4">
    <h2>Edit Loan #${loan.loanId}</h2>
    <p class="text-muted small">Customer SSN cannot be changed - only loan amount, duration, and type.</p>
    <form method="post" action="${ctx}/loan" class="row g-3">
        <input type="hidden" name="action" value="edit">
        <input type="hidden" name="loanId" value="${loan.loanId}">
        <div class="col-md-4"><label class="form-label">Customer SSN</label>
            <input class="form-control" value="${loan.customerSsnId}" readonly></div>
        <div class="col-md-4"><label class="form-label">Loan Amount</label>
            <input type="number" step="0.01" name="loanAmount" value="${loan.loanAmount}" class="form-control" required></div>
        <div class="col-md-4"><label class="form-label">Duration (months)</label>
            <input type="number" name="lengthOfLoanDuration" value="${loan.lengthOfLoanDuration}" class="form-control" required></div>
        <c:set var="loanTypes" value="Home,Auto,Personal,Education"/>
        <div class="col-md-4"><label class="form-label">Loan Type</label>
            <select name="loanType" class="form-select">
                <c:forTokens var="t" items="${loanTypes}" delims=",">
                    <option ${t eq loan.loanType ? 'selected' : ''}>${t}</option>
                </c:forTokens>
            </select></div>
        <div class="col-12">
            <button class="btn btn-primary" type="submit">Update</button>
            <a class="btn btn-secondary" href="${ctx}/loan?action=list">Cancel</a>
        </div>
    </form>
</div>
<%@ include file="footer.jsp" %>
