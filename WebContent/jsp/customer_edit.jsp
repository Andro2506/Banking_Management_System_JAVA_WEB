<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<div class="container py-4">
    <h2>Edit Customer</h2>
    <p class="text-muted small">Only address, phone and email are editable. Key fields are read-only.</p>
    <form method="post" action="${ctx}/customer" class="row g-3">
        <input type="hidden" name="action" value="edit">
        <input type="hidden" name="customerSsnId" value="${customer.customerSsnId}">

        <div class="col-md-4"><label class="form-label">Customer SSN</label>
            <input class="form-control" value="${customer.customerSsnId}" readonly></div>
        <div class="col-md-4"><label class="form-label">Name</label>
            <input class="form-control" value="${customer.fullName}" readonly></div>
        <div class="col-md-4"><label class="form-label">Account Number</label>
            <input class="form-control" value="${customer.accountNumber}" readonly></div>

        <div class="col-md-12"><label class="form-label">Address *</label>
            <input name="address" class="form-control" value="${customer.address}" required></div>
        <div class="col-md-6"><label class="form-label">Contact Number *</label>
            <input name="contactNumber" class="form-control" value="${customer.contactNumber}"
                   maxlength="10" pattern="\d{10}" required></div>
        <div class="col-md-6"><label class="form-label">Email *</label>
            <input type="email" name="email" class="form-control" value="${customer.email}" required></div>

        <div class="col-12">
            <button class="btn btn-primary" type="submit">Update</button>
            <a class="btn btn-secondary" href="${ctx}/customer?action=list">Cancel</a>
        </div>
    </form>
</div>
<%@ include file="footer.jsp" %>
