<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<div class="container py-4">
    <h2>Banking Logic - Collections (Module 7)</h2>
    <p class="text-muted small">In-memory <code>LinkedHashMap</code> registry. Demonstrates
        US001 (collection CRUD), US002 (exception handling: invalid input,
        insufficient funds, missing account), US003 (BankAccount/Savings/Checking
        hierarchy via the <code>BankAccount.of(...)</code> factory).</p>

    <c:if test="${not empty success}"><div class="alert alert-success">${success}</div></c:if>
    <c:if test="${not empty error}"><div class="alert alert-danger">${error}</div></c:if>

    <p><strong>Total customers in registry:</strong> ${totalCount}</p>

    <ul class="nav nav-tabs" id="ops" role="tablist">
        <li class="nav-item"><button class="nav-link active" data-bs-toggle="tab" data-bs-target="#tabAdd" type="button">Add</button></li>
        <li class="nav-item"><button class="nav-link" data-bs-toggle="tab" data-bs-target="#tabRemove" type="button">Remove</button></li>
        <li class="nav-item"><button class="nav-link" data-bs-toggle="tab" data-bs-target="#tabLookup" type="button">Lookup</button></li>
        <li class="nav-item"><button class="nav-link" data-bs-toggle="tab" data-bs-target="#tabOp" type="button">Deposit / Withdraw</button></li>
    </ul>
    <div class="tab-content border border-top-0 p-3 mb-4">

        <div class="tab-pane fade show active" id="tabAdd">
            <form method="post" action="${ctx}/collections" class="row g-3">
                <input type="hidden" name="action" value="add">
                <div class="col-md-3"><input name="ssn" maxlength="7" pattern="\d{7}" class="form-control" placeholder="SSN (7-digit)" required></div>
                <div class="col-md-3"><input name="name" maxlength="50" class="form-control" placeholder="Customer Name" required></div>
                <div class="col-md-3"><input name="email" type="email" class="form-control" placeholder="Email"></div>
                <div class="col-md-3"><input name="address" maxlength="100" class="form-control" placeholder="Address"></div>
                <div class="col-md-3"><input name="contactNumber" maxlength="10" pattern="\d{10}" class="form-control" placeholder="Contact (10 digits)"></div>
                <div class="col-md-3"><input name="aadharNumber" maxlength="12" pattern="\d{12}" class="form-control" placeholder="Aadhar (12 digits)"></div>
                <div class="col-md-3"><input name="panNumber" maxlength="10" class="form-control" placeholder="PAN"></div>
                <div class="col-md-3"><input name="accountNumber" maxlength="20" class="form-control" placeholder="Account #" required></div>
                <div class="col-md-3"><select name="accountType" class="form-select"><option>Savings</option><option>Current</option><option>Salary</option><option>Joint</option></select></div>
                <div class="col-md-3"><input name="initialDeposit" type="number" step="0.01" class="form-control" placeholder="Initial Deposit" required></div>
                <div class="col-12"><button class="btn btn-primary" type="submit">Add to Registry</button></div>
            </form>
        </div>

        <div class="tab-pane fade" id="tabRemove">
            <form method="post" action="${ctx}/collections" class="row g-3">
                <input type="hidden" name="action" value="remove">
                <div class="col-md-4"><input name="accountNumber" class="form-control" placeholder="Account #" required></div>
                <div class="col-md-2"><button class="btn btn-danger" type="submit">Remove</button></div>
            </form>
        </div>

        <div class="tab-pane fade" id="tabLookup">
            <form method="post" action="${ctx}/collections" class="row g-3">
                <input type="hidden" name="action" value="lookup">
                <div class="col-md-4"><input name="accountNumber" class="form-control" placeholder="Account #" required></div>
                <div class="col-md-2"><button class="btn btn-primary" type="submit">Lookup</button></div>
            </form>
            <c:if test="${not empty found}">
                <div class="alert alert-info mt-3">
                    <strong>${found.fullName}</strong> (${found.accountNumber}) -
                    ${found.accountType}, balance &#8377; <fmt:formatNumber value="${found.accountBalance}" type="number" minFractionDigits="2"/>
                </div>
            </c:if>
        </div>

        <div class="tab-pane fade" id="tabOp">
            <form method="post" action="${ctx}/collections" class="row g-3">
                <div class="col-md-3"><input name="accountNumber" class="form-control" placeholder="Account #" required></div>
                <div class="col-md-3"><input name="amount" type="number" step="0.01" class="form-control" placeholder="Amount" required></div>
                <div class="col-md-3"><select name="action" class="form-select"><option value="deposit">Deposit</option><option value="withdraw">Withdraw</option></select></div>
                <div class="col-md-3"><button class="btn btn-primary" type="submit">Submit</button></div>
            </form>
        </div>
    </div>

    <h4>Registry</h4>
    <table class="table table-sm table-striped">
        <thead><tr><th>SSN</th><th>Name</th><th>Account #</th><th>Type</th>
            <th class="text-end">Balance</th><th>Email</th><th>Phone</th></tr></thead>
        <tbody>
        <c:forEach var="c" items="${customers}">
            <tr>
                <td>${c.customerSsnId}</td><td>${c.fullName}</td>
                <td>${c.accountNumber}</td><td>${c.accountType}</td>
                <td class="text-end">&#8377; <fmt:formatNumber value="${c.accountBalance}" type="number" minFractionDigits="2"/></td>
                <td>${c.email}</td><td>${c.contactNumber}</td>
            </tr>
        </c:forEach>
        <c:if test="${empty customers}">
            <tr><td colspan="7" class="text-center text-muted">Registry is empty.</td></tr>
        </c:if>
        </tbody>
    </table>
</div>
<%@ include file="footer.jsp" %>
