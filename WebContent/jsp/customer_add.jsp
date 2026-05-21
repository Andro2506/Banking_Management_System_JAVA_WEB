<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<div class="container py-4">
    <h2>Add New Customer</h2>
    <c:if test="${not empty error}"><div class="alert alert-danger">${error}</div></c:if>
    <form method="post" action="${ctx}/customer" class="row g-3">
        <input type="hidden" name="action" value="add">

        <div class="col-md-4"><label class="form-label">Customer SSN ID *</label>
            <input name="customerSsnId" maxlength="7" pattern="\d{7}" class="form-control" required></div>
        <div class="col-md-4"><label class="form-label">Customer Name *</label>
            <input name="customerName" class="form-control" maxlength="100" required></div>
        <div class="col-md-4"><label class="form-label">Account Number *</label>
            <input name="accountNumber" class="form-control" maxlength="20" required></div>

        <div class="col-md-4"><label class="form-label">IFSC Code</label>
            <input name="ifscCode" class="form-control"></div>
        <div class="col-md-4"><label class="form-label">Account Balance</label>
            <input type="number" step="0.01" name="accountBalance" class="form-control"></div>
        <div class="col-md-4"><label class="form-label">Account Type</label>
            <select name="accountType" class="form-select"><option>Savings</option><option>Current</option><option>Salary</option><option>Joint</option></select></div>

        <div class="col-md-4"><label class="form-label">Aadhar Card No</label>
            <input name="aadharNumber" class="form-control" maxlength="12" pattern="\d{12}"></div>
        <div class="col-md-4"><label class="form-label">PAN Card No</label>
            <input name="panNumber" class="form-control" maxlength="10"></div>
        <div class="col-md-4"><label class="form-label">Date of Birth</label>
            <input type="date" name="dateOfBirth" class="form-control"></div>

        <div class="col-md-4"><label class="form-label">Gender</label>
            <select name="gender" class="form-select"><option value="M">Male</option><option value="F">Female</option></select></div>
        <div class="col-md-4"><label class="form-label">Marital Status</label>
            <select name="maritalStatus" class="form-select"><option>Single</option><option>Married</option></select></div>
        <div class="col-md-4"><label class="form-label">Email</label>
            <input type="email" name="email" class="form-control"></div>

        <div class="col-md-8"><label class="form-label">Address</label>
            <input name="address" class="form-control" maxlength="100"></div>
        <div class="col-md-4"><label class="form-label">Contact Number</label>
            <input name="contactNumber" class="form-control" maxlength="10" pattern="\d{10}"></div>

        <div class="col-md-4"><label class="form-label">Occupation</label>
            <input name="occupation" class="form-control"></div>
        <div class="col-md-4"><label class="form-label">Employer Name</label>
            <input name="employerName" class="form-control"></div>
        <div class="col-md-4"><label class="form-label">Employer Address</label>
            <input name="employerAddress" class="form-control"></div>

        <div class="col-md-6"><label class="form-label">NetBanking Username</label>
            <input name="username" class="form-control"></div>
        <div class="col-md-6"><label class="form-label">NetBanking Password</label>
            <input type="password" name="password" class="form-control"></div>

        <div class="col-12">
            <button class="btn btn-primary" type="submit">Save Customer</button>
            <a class="btn btn-secondary" href="${ctx}/customer?action=list">Cancel</a>
        </div>
    </form>
</div>
<%@ include file="footer.jsp" %>
