<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<div class="container py-4">
    <h2>Add New Customer</h2>
    <p class="text-muted small">Fields marked <span class="text-danger">*</span> are required. Hints in grey describe the expected format.</p>

    <c:if test="${not empty error}">
        <div class="alert alert-danger alert-dismissible fade show" role="alert">
            ${error}
            <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
        </div>
    </c:if>

    <form method="post" action="${ctx}/customer" class="row g-3">
        <input type="hidden" name="action" value="add">

        <div class="col-md-4"><label class="form-label">Customer SSN ID <span class="text-danger">*</span></label>
            <input name="customerSsnId" maxlength="7" pattern="\d{6,7}" class="form-control"
                   value="<c:out value='${customer.customerSsnId}'/>" required>
            <div class="form-text">6 or 7 digits, must be unique.</div>
        </div>
        <div class="col-md-4"><label class="form-label">Customer Name <span class="text-danger">*</span></label>
            <input name="customerName" class="form-control" maxlength="100"
                   value="<c:out value='${customer.fullName}'/>" required>
            <div class="form-text">Full name (first + last). Max 100 chars.</div>
        </div>
        <div class="col-md-4"><label class="form-label">Account Number <span class="text-danger">*</span></label>
            <input name="accountNumber" class="form-control" maxlength="20"
                   value="<c:out value='${customer.accountNumber}'/>" required>
            <div class="form-text">Up to 20 chars, must be unique.</div>
        </div>

        <div class="col-md-4"><label class="form-label">IFSC Code</label>
            <input name="ifscCode" class="form-control"
                   value="<c:out value='${customer.ifscCode}'/>"></div>
        <div class="col-md-4"><label class="form-label">Account Balance</label>
            <input type="number" step="0.01" name="accountBalance" class="form-control"
                   value="<c:out value='${customer.accountBalance}'/>"></div>
        <div class="col-md-4"><label class="form-label">Account Type</label>
            <select name="accountType" class="form-select">
                <c:forTokens var="t" items="Savings,Current,Salary,Joint" delims=",">
                    <option ${t eq customer.accountType ? 'selected' : ''}>${t}</option>
                </c:forTokens>
            </select></div>

        <div class="col-md-4"><label class="form-label">Aadhar Card No</label>
            <input name="aadharNumber" class="form-control" maxlength="12" pattern="\d{12}"
                   value="<c:out value='${customer.aadharNumber}'/>">
            <div class="form-text">Exactly 12 digits if entered.</div>
        </div>
        <div class="col-md-4"><label class="form-label">PAN Card No</label>
            <input name="panNumber" class="form-control" maxlength="10"
                   value="<c:out value='${customer.panNumber}'/>"></div>
        <div class="col-md-4"><label class="form-label">Date of Birth</label>
            <input type="date" name="dateOfBirth" class="form-control"
                   value="<c:out value='${customer.dateOfBirth}'/>"></div>

        <div class="col-md-4"><label class="form-label">Gender</label>
            <select name="gender" class="form-select">
                <option value="M" ${customer.gender eq 'M' ? 'selected' : ''}>Male</option>
                <option value="F" ${customer.gender eq 'F' ? 'selected' : ''}>Female</option>
            </select></div>
        <div class="col-md-4"><label class="form-label">Marital Status</label>
            <select name="maritalStatus" class="form-select">
                <c:forTokens var="t" items="Single,Married" delims=",">
                    <option ${t eq customer.maritalStatus ? 'selected' : ''}>${t}</option>
                </c:forTokens>
            </select></div>
        <div class="col-md-4"><label class="form-label">Email</label>
            <input type="email" name="email" class="form-control"
                   value="<c:out value='${customer.email}'/>"></div>

        <div class="col-md-8"><label class="form-label">Address</label>
            <input name="address" class="form-control" maxlength="100"
                   value="<c:out value='${customer.address}'/>"></div>
        <div class="col-md-4"><label class="form-label">Contact Number</label>
            <input name="contactNumber" class="form-control" maxlength="10" pattern="\d{10}"
                   value="<c:out value='${customer.contactNumber}'/>">
            <div class="form-text">Exactly 10 digits if entered.</div>
        </div>

        <div class="col-md-4"><label class="form-label">Occupation</label>
            <input name="occupation" class="form-control"
                   value="<c:out value='${customer.occupation}'/>"></div>
        <div class="col-md-4"><label class="form-label">Employer Name</label>
            <input name="employerName" class="form-control"
                   value="<c:out value='${customer.employerName}'/>"></div>
        <div class="col-md-4"><label class="form-label">Employer Address</label>
            <input name="employerAddress" class="form-control"
                   value="<c:out value='${customer.employerAddress}'/>"></div>

        <div class="col-md-6"><label class="form-label">NetBanking Username</label>
            <input name="username" class="form-control"
                   value="<c:out value='${customer.username}'/>"></div>
        <div class="col-md-6"><label class="form-label">NetBanking Password</label>
            <input type="password" name="password" class="form-control"></div>

        <div class="col-12">
            <button class="btn btn-primary" type="submit">Save Customer</button>
            <a class="btn btn-secondary" href="${ctx}/customer?action=list">Cancel</a>
        </div>
    </form>
</div>
<%@ include file="footer.jsp" %>
