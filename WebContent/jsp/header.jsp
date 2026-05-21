<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"   uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<c:set var="employee" value="${sessionScope.employee}"/>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>Banking Management System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="${ctx}/css/style.css" rel="stylesheet">
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-dark bg-primary mb-0">
    <div class="container-fluid">
        <a class="navbar-brand" href="${ctx}/jsp/home.jsp">
            <strong>BMS</strong> &mdash; Banking Management System
        </a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#nav">
            <span class="navbar-toggler-icon"></span>
        </button>
        <div class="collapse navbar-collapse" id="nav">
            <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                <c:if test="${not empty employee}">
                    <li class="nav-item"><a class="nav-link" href="${ctx}/jsp/home.jsp">Home</a></li>
                    <li class="nav-item"><a class="nav-link" href="${ctx}/customer?action=list">Customers</a></li>
                    <li class="nav-item"><a class="nav-link" href="${ctx}/transaction?action=search">Transactions</a></li>
                    <li class="nav-item"><a class="nav-link" href="${ctx}/loan?action=list">Loans</a></li>
                    <li class="nav-item dropdown">
                        <a class="nav-link dropdown-toggle" data-bs-toggle="dropdown">More</a>
                        <ul class="dropdown-menu">
                            <li><a class="dropdown-item" href="${ctx}/customerMvc?action=list">Account Details (MVC)</a></li>
                            <li><a class="dropdown-item" href="${ctx}/collections">Collections Demo</a></li>
                            <li><a class="dropdown-item" href="${ctx}/fundTransfer">Fund Transfer</a></li>
                            <li><a class="dropdown-item" href="${ctx}/balanceInquiry">Balance Inquiry</a></li>
                            <li><a class="dropdown-item" href="${ctx}/dbQueries">DB Queries</a></li>
                            <li><hr class="dropdown-divider"></li>
                            <li><a class="dropdown-item" href="${ctx}/jsp/netbanking_login.jsp">NetBanking Login (Servlet)</a></li>
                            <li><a class="dropdown-item" href="${ctx}/jsp/netbanking_login_jsp.jsp">NetBanking Login (JSP)</a></li>
                            <li><a class="dropdown-item" href="${ctx}/jsp/customer_login.jsp">Customer Login</a></li>
                        </ul>
                    </li>
                </c:if>
            </ul>
            <ul class="navbar-nav ms-auto">
                <c:choose>
                    <c:when test="${not empty employee}">
                        <li class="nav-item">
                            <span class="navbar-text text-white me-3">
                                ${employee.fullName} (<code class="text-white">${employee.employeeId}</code>)
                            </span>
                        </li>
                        <li class="nav-item"><a class="btn btn-light btn-sm" href="${ctx}/logout">Logout</a></li>
                    </c:when>
                    <c:otherwise>
                        <li class="nav-item"><a class="btn btn-light btn-sm me-2" href="${ctx}/empLogin">Login</a></li>
                        <li class="nav-item"><a class="btn btn-warning btn-sm" href="${ctx}/empRegister">Register</a></li>
                    </c:otherwise>
                </c:choose>
            </ul>
        </div>
    </div>
</nav>
