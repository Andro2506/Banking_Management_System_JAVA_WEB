<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<div class="container py-4">
    <c:if test="${param.login eq 'success'}">
        <div class="alert alert-success" id="loginAlert">
            <strong>Login Successful</strong> - welcome, ${employee.fullName}!
        </div>
        <script>
            // FR: popup acknowledgement on successful login
            window.addEventListener('DOMContentLoaded', function () { alert('Login Successful'); });
        </script>
    </c:if>

    <h2 class="mb-3">Bank Operations Dashboard</h2>
    <p class="text-muted">Logged in as <strong>${employee.fullName}</strong>
        (<code>${employee.employeeId}</code> - ${employee.designation})</p>

    <div class="row g-3">
        <div class="col-md-4"><div class="card shadow-sm h-100"><div class="card-body">
            <h5>Customer Management</h5>
            <p class="text-muted small">Add, edit, view, delete customers.</p>
            <a class="btn btn-outline-primary btn-sm" href="${ctx}/customer?action=list">Customer List</a>
            <a class="btn btn-primary btn-sm" href="${ctx}/customer?action=addForm">Add Customer</a>
        </div></div></div>

        <div class="col-md-4"><div class="card shadow-sm h-100"><div class="card-body">
            <h5>Transactions</h5>
            <p class="text-muted small">Record credit/debit transactions, search history.</p>
            <a class="btn btn-outline-primary btn-sm" href="${ctx}/transaction?action=addForm">New Transaction</a>
            <a class="btn btn-primary btn-sm" href="${ctx}/transaction?action=search">Search</a>
        </div></div></div>

        <div class="col-md-4"><div class="card shadow-sm h-100"><div class="card-body">
            <h5>Loan Management</h5>
            <p class="text-muted small">Issue, update, delete loans.</p>
            <a class="btn btn-outline-primary btn-sm" href="${ctx}/loan?action=list">Loan List</a>
            <a class="btn btn-primary btn-sm" href="${ctx}/loan?action=addForm">New Loan</a>
        </div></div></div>

        <div class="col-md-4"><div class="card shadow-sm h-100"><div class="card-body">
            <h5>NetBanking (Customer)</h5>
            <p class="text-muted small">Customer-facing login + balance.</p>
            <a class="btn btn-outline-primary btn-sm" href="${ctx}/jsp/netbanking_login.jsp">Servlet Login</a>
            <a class="btn btn-outline-primary btn-sm" href="${ctx}/jsp/netbanking_login_jsp.jsp">JSP Login</a>
            <a class="btn btn-primary btn-sm" href="${ctx}/jsp/customer_login.jsp">Customer Login</a>
        </div></div></div>

        <div class="col-md-4"><div class="card shadow-sm h-100"><div class="card-body">
            <h5>Account-Details MVC</h5>
            <p class="text-muted small">CRUD for simplified account model (US004/US005).</p>
            <a class="btn btn-primary btn-sm" href="${ctx}/customerMvc?action=list">Open</a>
        </div></div></div>

        <div class="col-md-4"><div class="card shadow-sm h-100"><div class="card-body">
            <h5>Banking Logic (Module 7)</h5>
            <p class="text-muted small">Collections, fund-transfer, balance enquiry.</p>
            <a class="btn btn-outline-primary btn-sm" href="${ctx}/collections">Collections</a>
            <a class="btn btn-outline-primary btn-sm" href="${ctx}/fundTransfer">Transfer</a>
            <a class="btn btn-outline-primary btn-sm" href="${ctx}/balanceInquiry">Balance</a>
        </div></div></div>

        <div class="col-md-4"><div class="card shadow-sm h-100"><div class="card-body">
            <h5>DB Queries (Module 8)</h5>
            <p class="text-muted small">Salary updates, balance filters, aggregates.</p>
            <a class="btn btn-primary btn-sm" href="${ctx}/dbQueries">Run Queries</a>
        </div></div></div>
    </div>
</div>
<%@ include file="footer.jsp" %>
