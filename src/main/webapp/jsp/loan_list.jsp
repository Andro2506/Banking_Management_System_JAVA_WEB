<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<div class="container py-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h2>Loans</h2>
        <a class="btn btn-primary" href="${ctx}/loan?action=addForm">+ New Loan</a>
    </div>
    <c:if test="${not empty success}"><div class="alert alert-success">${success}</div></c:if>
    <c:if test="${not empty error}"><div class="alert alert-danger">${error}</div></c:if>
    <table class="table table-striped">
        <thead class="table-dark"><tr>
            <th>Loan ID</th><th>Customer SSN</th><th class="text-end">Amount</th>
            <th>Duration (months)</th><th>Type</th><th>Actions</th>
        </tr></thead>
        <tbody>
        <c:forEach var="l" items="${loans}">
            <tr>
                <td>${l.loanId}</td>
                <td>${l.customerSsnId}</td>
                <td class="text-end">&#8377; <fmt:formatNumber value="${l.loanAmount}" type="number" minFractionDigits="2"/></td>
                <td>${l.lengthOfLoanDuration}</td>
                <td>${l.loanType}</td>
                <td>
                    <a class="btn btn-sm btn-outline-primary" href="${ctx}/loan?action=editForm&id=${l.loanId}">Edit</a>
                    <a class="btn btn-sm btn-outline-danger"  href="${ctx}/loan?action=deleteForm&id=${l.loanId}">Delete</a>
                </td>
            </tr>
        </c:forEach>
        <c:if test="${empty loans}">
            <tr><td colspan="6" class="text-center text-muted">No loans yet.</td></tr>
        </c:if>
        </tbody>
    </table>
</div>
<%@ include file="footer.jsp" %>
