<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<c:set var="isEdit" value="${not empty customer && not empty customer.customerSsnId}"/>
<div class="container py-4">
    <h2>${isEdit ? 'Edit' : 'New'} Account</h2>
    <c:if test="${not empty error}"><div class="alert alert-danger">${error}</div></c:if>

    <form method="post" action="${ctx}/customerMvc" class="row g-3">
        <input type="hidden" name="action" value="${isEdit ? 'edit' : 'add'}">
        <c:if test="${isEdit}">
            <input type="hidden" name="customerSsnId" value="${customer.customerSsnId}">
        </c:if>

        <div class="col-md-4"><label class="form-label">Account Number *</label>
            <input name="accountNumber" maxlength="20" class="form-control"
                   value="${customer.accountNumber}" ${isEdit ? 'readonly' : 'required'}></div>
        <div class="col-md-4"><label class="form-label">Account Holder Name</label>
            <input name="accountHolderName" maxlength="100" class="form-control"
                   value="${customer.fullName}" ${isEdit ? 'readonly' : ''}></div>
        <div class="col-md-2"><label class="form-label">Gender</label>
            <select name="gender" class="form-select" ${isEdit ? 'disabled' : ''}>
                <option value="M" ${customer.gender eq 'M' ? 'selected' : ''}>Male</option>
                <option value="F" ${customer.gender eq 'F' ? 'selected' : ''}>Female</option>
            </select></div>
        <div class="col-md-2"><label class="form-label">DOB</label>
            <input type="date" name="dateOfBirth" class="form-control"
                   value="${customer.dateOfBirth}" ${isEdit ? 'readonly' : ''}></div>

        <div class="col-md-4"><label class="form-label">State</label>
            <input name="state" class="form-control" value=""></div>
        <div class="col-md-4"><label class="form-label">City</label>
            <input name="city" class="form-control" value=""></div>
        <div class="col-md-4"><label class="form-label">Account Type</label>
            <select name="accountType" class="form-select" ${isEdit ? 'disabled' : ''}>
                <option ${customer.accountType eq 'Current' ? 'selected' : ''}>Current</option>
                <option ${customer.accountType eq 'Savings' ? 'selected' : ''}>Savings</option>
            </select></div>

        <div class="col-md-4"><label class="form-label">Balance</label>
            <input type="number" step="0.01" name="balance" class="form-control"
                   value="${customer.accountBalance}" ${isEdit ? 'readonly' : ''}></div>

        <c:if test="${isEdit}">
            <div class="col-md-6"><label class="form-label">Email</label>
                <input type="email" name="email" class="form-control" value="${customer.email}"></div>
            <div class="col-md-6"><label class="form-label">Contact Number</label>
                <input name="contactNumber" maxlength="10" pattern="\d{10}" class="form-control"
                       value="${customer.contactNumber}"></div>
        </c:if>

        <div class="col-12">
            <button class="btn btn-primary" type="submit">${isEdit ? 'Update' : 'Save'}</button>
            <a class="btn btn-secondary" href="${ctx}/customerMvc?action=list">Cancel</a>
        </div>
    </form>
</div>
<%@ include file="footer.jsp" %>
