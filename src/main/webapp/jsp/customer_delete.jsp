<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<div class="container py-4">
    <h2>Delete Customer</h2>
    <div class="alert alert-warning">Please review the details below before confirming deletion.</div>

    <table class="table table-bordered w-auto">
        <tr><th>SSN</th><td>${customer.customerSsnId}</td></tr>
        <tr><th>Name</th><td>${customer.fullName}</td></tr>
        <tr><th>Account #</th><td>${customer.accountNumber}</td></tr>
        <tr><th>Type</th><td>${customer.accountType}</td></tr>
        <tr><th>Balance</th><td>&#8377; <fmt:formatNumber value="${customer.accountBalance}" type="number" minFractionDigits="2"/></td></tr>
        <tr><th>Email</th><td>${customer.email}</td></tr>
        <tr><th>Contact</th><td>${customer.contactNumber}</td></tr>
        <tr><th>Address</th><td>${customer.address}</td></tr>
    </table>

    <form method="post" action="${ctx}/customer" class="d-inline"
          onsubmit="return confirm('Permanently delete customer ${customer.customerSsnId}?');">
        <input type="hidden" name="action" value="delete">
        <input type="hidden" name="customerSsnId" value="${customer.customerSsnId}">
        <button class="btn btn-danger" type="submit">Confirm Delete</button>
        <a class="btn btn-secondary" href="${ctx}/customer?action=list">Cancel</a>
    </form>
</div>
<%@ include file="footer.jsp" %>
