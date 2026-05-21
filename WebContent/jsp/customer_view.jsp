<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<div class="container py-4">
    <h2>Customer Details</h2>
    <c:choose>
        <c:when test="${empty customer}">
            <div class="alert alert-warning">Customer not found.</div>
        </c:when>
        <c:otherwise>
            <table class="table table-bordered w-auto">
                <tr><th>Customer SSN</th><td>${customer.customerSsnId}</td></tr>
                <tr><th>Name</th><td>${customer.fullName}</td></tr>
                <tr><th>Email</th><td>${customer.email}</td></tr>
                <tr><th>Date of Birth</th><td>${customer.dateOfBirth}</td></tr>
                <tr><th>Address</th><td>${customer.address}</td></tr>
                <tr><th>Contact</th><td>${customer.contactNumber}</td></tr>
                <tr><th>Aadhar</th><td>${customer.aadharNumber}</td></tr>
                <tr><th>PAN</th><td>${customer.panNumber}</td></tr>
                <tr><th>Account #</th><td>${customer.accountNumber}</td></tr>
                <tr><th>Type</th><td>${customer.accountType}</td></tr>
                <tr><th>IFSC</th><td>${customer.ifscCode}</td></tr>
                <tr><th>Balance</th><td>&#8377; <fmt:formatNumber value="${customer.accountBalance}" type="number" minFractionDigits="2"/></td></tr>
                <tr><th>Gender</th><td>${customer.gender}</td></tr>
                <tr><th>Marital Status</th><td>${customer.maritalStatus}</td></tr>
                <tr><th>Occupation</th><td>${customer.occupation}</td></tr>
                <tr><th>Employer</th><td>${customer.employerName} - ${customer.employerAddress}</td></tr>
            </table>
        </c:otherwise>
    </c:choose>
    <a class="btn btn-secondary" href="${ctx}/customer?action=list">Back</a>
</div>
<%@ include file="footer.jsp" %>
