<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<c:choose>
    <c:when test="${not empty sessionScope.employee}">
        <c:redirect url="/jsp/home.jsp"/>
    </c:when>
    <c:otherwise>
        <c:redirect url="/jsp/employee_login.jsp"/>
    </c:otherwise>
</c:choose>
