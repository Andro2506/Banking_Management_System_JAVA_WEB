<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<%@ include file="header.jsp" %>
<div class="container py-5 text-center">
    <h1 class="display-1 text-danger mb-3">500</h1>
    <h3 class="mb-3">Something went wrong</h3>
    <p class="text-muted">An unexpected server-side error occurred while processing your request.</p>
    <% if (exception != null) { %>
        <details class="text-start mx-auto" style="max-width:780px">
            <summary class="text-muted">Technical details</summary>
            <pre class="bg-light p-3 mt-2"><%= exception.getClass().getName() %>: <%= exception.getMessage() %></pre>
        </details>
    <% } %>
    <a href="${ctx}/jsp/home.jsp" class="btn btn-primary mt-3">Go to Home</a>
</div>
<%@ include file="footer.jsp" %>
