<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.jsp" %>
<div class="container py-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h2>Account Details (MVC)</h2>
        <a class="btn btn-primary" href="${ctx}/customerMvc?action=addForm">+ New Account</a>
    </div>
    <p class="text-muted small">Module 6 - US004 / US005. CRUD over the simplified
        account-details model: Account#, Holder, Gender, DOB, City/State, Type, Balance.</p>

    <c:if test="${not empty success}"><div class="alert alert-success">${success}</div></c:if>
    <c:if test="${not empty error}"><div class="alert alert-danger">${error}</div></c:if>

    <table class="table table-striped">
        <thead class="table-dark"><tr>
            <th>Account #</th><th>Holder Name</th><th>Gender</th><th>DOB</th>
            <th>Address</th><th>Type</th><th class="text-end">Balance</th><th>Actions</th>
        </tr></thead>
        <tbody>
        <c:forEach var="c" items="${customers}">
            <tr>
                <td>${c.accountNumber}</td>
                <td>${c.fullName}</td>
                <td>${c.gender}</td>
                <td>${c.dateOfBirth}</td>
                <td>${c.address}</td>
                <td>${c.accountType}</td>
                <td class="text-end">&#8377; <fmt:formatNumber value="${c.accountBalance}" type="number" minFractionDigits="2"/></td>
                <td>
                    <a class="btn btn-sm btn-outline-primary"
                       href="${ctx}/customerMvc?action=editForm&acc=${c.accountNumber}">Edit</a>
                    <a class="btn btn-sm btn-outline-danger"
                       onclick="return confirm('Delete account ${c.accountNumber}?');"
                       href="${ctx}/customerMvc?action=delete&acc=${c.accountNumber}">Delete</a>
                </td>
            </tr>
        </c:forEach>
        <c:if test="${empty customers}">
            <tr><td colspan="8" class="text-center text-muted">No accounts yet.</td></tr>
        </c:if>
        </tbody>
    </table>
</div>
<%@ include file="footer.jsp" %>
