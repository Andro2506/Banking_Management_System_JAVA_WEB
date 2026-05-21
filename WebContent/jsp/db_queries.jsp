<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<div class="container py-4">
    <h2>DB Queries (Module 8)</h2>
    <p class="text-muted small">Each button runs the corresponding requirement
        (PL/SQL-style updates and reads) directly against the SQLite DB.</p>

    <div class="row g-2 mb-3">
        <div class="col-md-3"><a class="btn btn-outline-primary w-100"
            href="${ctx}/dbQueries?op=clerkBonus">+1000 to all Clerks (US002)</a></div>
        <div class="col-md-3"><a class="btn btn-outline-primary w-100"
            href="${ctx}/dbQueries?op=managerRaise">+10% to all Managers (US003)</a></div>
        <div class="col-md-3"><a class="btn btn-outline-primary w-100"
            href="${ctx}/dbQueries?op=highBalance">Balance &ge; 30,000 (US001 file)</a></div>
        <div class="col-md-3"><a class="btn btn-outline-primary w-100"
            href="${ctx}/dbQueries?op=jointTotal">Total Joint balance (US002 file)</a></div>
        <div class="col-md-3"><a class="btn btn-outline-primary w-100"
            href="${ctx}/dbQueries?op=findAccounts">Find accounts 222635 &amp; 180607 (US003 file)</a></div>
        <div class="col-md-3"><a class="btn btn-outline-primary w-100"
            href="${ctx}/dbQueries?op=avgExJoint">Avg balance ex-Joint (US004 file)</a></div>
    </div>

    <div class="row g-2 mb-4">
        <form class="col-md-6 row g-2" method="get" action="${ctx}/dbQueries">
            <input type="hidden" name="op" value="findCustomer">
            <div class="col-7"><input class="form-control" name="ssn" placeholder="Customer SSN ID (e.g. 180607)"></div>
            <div class="col-5"><button class="btn btn-primary w-100">Search Customer (US002)</button></div>
        </form>
        <form class="col-md-6 row g-2" method="get" action="${ctx}/dbQueries">
            <input type="hidden" name="op" value="customerTxs">
            <div class="col-7"><input class="form-control" name="ssn" placeholder="Customer SSN ID for tx history"></div>
            <div class="col-5"><button class="btn btn-primary w-100">Show Transactions + Updated Balance (US005/US006)</button></div>
        </form>
    </div>

    <c:if test="${not empty error}"><div class="alert alert-danger">${error}</div></c:if>

    <c:if test="${not empty title}">
        <h4>${title}</h4>
    </c:if>

    <%-- Single customer detail --%>
    <c:if test="${not empty customer && empty transactions}">
        <table class="table w-auto table-bordered">
            <tr><th>SSN</th><td>${customer.customerSsnId}</td></tr>
            <tr><th>Name (first + last)</th><td>${customer.fullName}</td></tr>
            <tr><th>Email</th><td>${customer.email}</td></tr>
            <tr><th>Phone</th><td>${customer.contactNumber}</td></tr>
            <tr><th>Address</th><td>${customer.address}</td></tr>
            <tr><th>Account #</th><td>${customer.accountNumber}</td></tr>
            <tr><th>IFSC</th><td>${customer.ifscCode}</td></tr>
            <tr><th>Aadhar</th><td>${customer.aadharNumber}</td></tr>
            <tr><th>PAN</th><td>${customer.panNumber}</td></tr>
            <tr><th>DOB</th><td>${customer.dateOfBirth}</td></tr>
            <tr><th>Balance</th><td>&#8377; <fmt:formatNumber value="${customer.accountBalance}" type="number" minFractionDigits="2"/></td></tr>
        </table>
    </c:if>

    <%-- Customer + their transactions (US005 / US006) --%>
    <c:if test="${not empty customer && not empty transactions}">
        <div class="alert alert-info">
            <strong>${customer.fullName}</strong>
            (SSN ${customer.customerSsnId}) -
            <strong>Updated Balance:</strong>
            &#8377; <fmt:formatNumber value="${customer.accountBalance}" type="number" minFractionDigits="2"/>
            <br>
            Email: ${customer.email}
        </div>
        <table class="table table-sm table-striped">
            <thead><tr><th>Tx#</th><th>Date</th><th>Mode</th>
                <th class="text-end">Amount</th><th>Type</th>
                <th class="text-end">Balance after</th></tr></thead>
            <tbody>
            <c:forEach var="t" items="${transactions}">
                <tr>
                    <td>${t.transactionId}</td><td>${t.date}</td>
                    <td>${t.modeOfTransaction}</td>
                    <td class="text-end">&#8377; <fmt:formatNumber value="${t.amountOfTransaction}" type="number" minFractionDigits="2"/></td>
                    <td><span class="badge ${t.creditDebit eq 'Credit' ? 'bg-success' : 'bg-danger'}">${t.creditDebit}</span></td>
                    <td class="text-end">&#8377; <fmt:formatNumber value="${t.accountBalance}" type="number" minFractionDigits="2"/></td>
                </tr>
            </c:forEach>
            <c:if test="${empty transactions}">
                <tr><td colspan="6" class="text-center text-muted">No transactions for this customer.</td></tr>
            </c:if>
            </tbody>
        </table>
    </c:if>

    <%-- Aggregate amount (Joint total / avg ex-Joint) --%>
    <c:if test="${not empty totalAmount}">
        <div class="alert alert-info">
            <h3 class="mb-0">&#8377; <fmt:formatNumber value="${totalAmount}" type="number" minFractionDigits="2"/></h3>
        </div>
    </c:if>

    <%-- Employee result table --%>
    <c:if test="${not empty employees}">
        <table class="table table-striped">
            <thead class="table-dark"><tr>
                <th>Employee ID</th><th>Name</th><th>Designation</th>
                <th class="text-end">New Salary</th>
            </tr></thead>
            <tbody>
            <c:forEach var="e" items="${employees}">
                <tr>
                    <td>${e.employeeId}</td><td>${e.fullName}</td>
                    <td>${e.designation}</td>
                    <td class="text-end">&#8377; <fmt:formatNumber value="${e.salary}" type="number" minFractionDigits="2"/></td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </c:if>

    <%-- Customer result table --%>
    <c:if test="${not empty customers && empty transactions}">
        <table class="table table-striped">
            <thead class="table-dark"><tr>
                <th>SSN</th><th>Name</th><th>Account Type</th>
                <th class="text-end">Balance</th><th>Account #</th>
            </tr></thead>
            <tbody>
            <c:forEach var="c" items="${customers}">
                <tr>
                    <td>${c.customerSsnId}</td><td>${c.fullName}</td>
                    <td>${c.accountType}</td>
                    <td class="text-end">&#8377; <fmt:formatNumber value="${c.accountBalance}" type="number" minFractionDigits="2"/></td>
                    <td>${c.accountNumber}</td>
                </tr>
            </c:forEach>
            <c:if test="${empty customers}">
                <tr><td colspan="5" class="text-center text-muted">No matching customers.</td></tr>
            </c:if>
            </tbody>
        </table>
    </c:if>
</div>
<%@ include file="footer.jsp" %>
