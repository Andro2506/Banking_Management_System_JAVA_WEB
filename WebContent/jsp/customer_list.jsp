<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<div class="container py-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h2>Customers</h2>
        <a class="btn btn-primary" href="${ctx}/customer?action=addForm">+ Add Customer</a>
    </div>
    <c:set var="flashSuccess" value="${sessionScope.flash_success}"/>
    <c:set var="flashError"   value="${sessionScope.flash_error}"/>
    <c:if test="${not empty flashSuccess}">
        <c:remove var="flash_success" scope="session"/>
        <div class="alert alert-success alert-dismissible fade show" role="alert">
            ${flashSuccess}
            <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
        </div>
        <script>window.addEventListener('DOMContentLoaded', function () { alert('${flashSuccess}'); });</script>
    </c:if>
    <c:if test="${not empty flashError}">
        <c:remove var="flash_error" scope="session"/>
        <div class="alert alert-danger alert-dismissible fade show" role="alert">
            ${flashError}
            <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
        </div>
    </c:if>
    <c:if test="${not empty success}">
        <div class="alert alert-success">${success}</div>
        <script>window.addEventListener('DOMContentLoaded', function () { alert('${success}'); });</script>
    </c:if>
    <c:if test="${not empty error}"><div class="alert alert-danger">${error}</div></c:if>

    <table class="table table-striped table-hover align-middle">
        <thead class="table-dark"><tr>
            <th>SSN</th><th>Name</th><th>Account #</th><th>Type</th>
            <th class="text-end">Balance</th><th>Phone</th><th>Email</th><th>Actions</th>
        </tr></thead>
        <tbody>
        <c:forEach var="c" items="${customers}">
            <tr>
                <td>${c.customerSsnId}</td>
                <td>${c.fullName}</td>
                <td>${c.accountNumber}</td>
                <td>${c.accountType}</td>
                <td class="text-end">&#8377; <fmt:formatNumber value="${c.accountBalance}" type="number" minFractionDigits="2"/></td>
                <td>${c.contactNumber}</td>
                <td>${c.email}</td>
                <td>
                    <a class="btn btn-sm btn-outline-primary"
                       href="${ctx}/customer?action=editForm&ssn=${c.customerSsnId}">Edit</a>
                    <a class="btn btn-sm btn-outline-danger"
                       href="${ctx}/customer?action=deleteForm&ssn=${c.customerSsnId}">Delete</a>
                </td>
            </tr>
        </c:forEach>
        <c:if test="${empty customers}">
            <tr><td colspan="8" class="text-center text-muted">No customers yet.</td></tr>
        </c:if>
        </tbody>
    </table>
</div>
<%@ include file="footer.jsp" %>
