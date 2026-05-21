<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<div class="container py-4">
    <h2>Search / View Transactions</h2>
    <c:if test="${not empty success}"><div class="alert alert-success">${success}</div></c:if>
    <c:if test="${not empty error}"><div class="alert alert-danger">${error}</div></c:if>

    <form method="get" action="${ctx}/transaction" class="row g-2 mb-3">
        <input type="hidden" name="action" value="search">
        <div class="col-md-4"><input name="ssn"  class="form-control" placeholder="Customer SSN ID"></div>
        <div class="col-md-4"><input name="acc"  class="form-control" placeholder="Account Number"></div>
        <div class="col-md-2"><button class="btn btn-primary w-100" type="submit">Search</button></div>
        <div class="col-md-2"><a class="btn btn-outline-secondary w-100" href="${ctx}/transaction?action=list">Show All</a></div>
    </form>

    <c:if test="${not empty customer}">
        <div class="card mb-3"><div class="card-body">
            <h5>${customer.fullName} (SSN ${customer.customerSsnId})</h5>
            <div class="row small">
                <div class="col-md-3"><strong>Account #:</strong> ${customer.accountNumber}</div>
                <div class="col-md-3"><strong>IFSC:</strong> ${customer.ifscCode}</div>
                <div class="col-md-3"><strong>Aadhar:</strong> ${customer.aadharNumber}</div>
                <div class="col-md-3"><strong>PAN:</strong> ${customer.panNumber}</div>
                <div class="col-md-3"><strong>DOB:</strong> ${customer.dateOfBirth}</div>
                <div class="col-md-3"><strong>Phone:</strong> ${customer.contactNumber}</div>
                <div class="col-md-3"><strong>Email:</strong> ${customer.email}</div>
                <div class="col-md-3"><strong>Marital:</strong> ${customer.maritalStatus}</div>
                <div class="col-md-3"><strong>Occupation:</strong> ${customer.occupation}</div>
                <div class="col-md-3"><strong>Employer:</strong> ${customer.employerName}</div>
                <div class="col-md-6"><strong>Employer Addr:</strong> ${customer.employerAddress}</div>
                <div class="col-md-3"><strong>Address:</strong> ${customer.address}</div>
                <div class="col-md-3"><strong>Balance:</strong> &#8377; <fmt:formatNumber value="${customer.accountBalance}" type="number" minFractionDigits="2"/></div>
            </div>
        </div></div>
    </c:if>

    <table class="table table-striped table-sm">
        <thead class="table-dark"><tr>
            <th>Tx#</th><th>Date</th><th>SSN</th><th>Customer</th><th>Account</th>
            <th>Mode</th><th class="text-end">Amount</th><th>Type</th><th class="text-end">Balance</th>
        </tr></thead>
        <tbody>
        <c:forEach var="t" items="${transactions}">
            <tr>
                <td>${t.transactionId}</td>
                <td>${t.date}</td>
                <td>${t.customerSsnId}</td>
                <td>${t.customerName}</td>
                <td>${t.accountNumber}</td>
                <td>${t.modeOfTransaction}</td>
                <td class="text-end">&#8377; <fmt:formatNumber value="${t.amountOfTransaction}" type="number" minFractionDigits="2"/></td>
                <td>
                    <span class="badge ${t.creditDebit eq 'Credit' ? 'bg-success' : 'bg-danger'}">${t.creditDebit}</span>
                </td>
                <td class="text-end">&#8377; <fmt:formatNumber value="${t.accountBalance}" type="number" minFractionDigits="2"/></td>
            </tr>
        </c:forEach>
        <c:if test="${empty transactions}">
            <tr><td colspan="9" class="text-center text-muted">No transactions found.</td></tr>
        </c:if>
        </tbody>
    </table>
</div>
<%@ include file="footer.jsp" %>
