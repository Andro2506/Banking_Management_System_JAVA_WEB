<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<div class="container py-4" style="max-width:720px">
    <h2>Balance Inquiry (Module 7 - US005)</h2>

    <form method="post" action="${ctx}/balanceInquiry" class="row g-3 mb-3">
        <div class="col-md-8"><input name="acc" class="form-control" placeholder="Account Number" required></div>
        <div class="col-md-4"><button class="btn btn-primary w-100" type="submit">Check Balance</button></div>
    </form>

    <c:if test="${not empty error}"><div class="alert alert-danger">${error}</div></c:if>

    <c:if test="${not empty customer}">
        <div class="card border-success">
            <div class="card-body">
                <h4 class="card-title text-success">Account Balance</h4>
                <div class="row small">
                    <div class="col-md-6"><strong>Customer ID:</strong> ${customer.customerSsnId}</div>
                    <div class="col-md-6"><strong>Name:</strong> ${customer.fullName}</div>
                    <div class="col-md-6"><strong>Account #:</strong> ${customer.accountNumber}</div>
                    <div class="col-md-6"><strong>Type:</strong> ${customer.accountType}</div>
                    <div class="col-md-6"><strong>Email:</strong> ${customer.email}</div>
                    <div class="col-md-6"><strong>Phone:</strong> ${customer.contactNumber}</div>
                </div>
                <h2 class="mt-3 mb-0">Balance: &#8377; <fmt:formatNumber value="${customer.accountBalance}" type="number" minFractionDigits="2"/></h2>
            </div>
        </div>
    </c:if>
</div>
<%@ include file="footer.jsp" %>
