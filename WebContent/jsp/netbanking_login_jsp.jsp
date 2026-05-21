<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%--
  Module 5 - US003 NetBanking Login (JSP).
  Same behaviour as the servlet version (US001) but implemented in pure JSP.
--%>
<%
    final String NETBANKING_PASSWORD = "netbank@123";
    String result = null;
    if ("POST".equalsIgnoreCase(request.getMethod())) {
        String pwd = request.getParameter("password");
        result = NETBANKING_PASSWORD.equals(pwd) ? "success" : "fail";
    }
%>
<%@ include file="header.jsp" %>
<div class="container py-5" style="max-width:520px">
    <h2 class="mb-4">NetBanking Login (JSP)</h2>
    <p class="text-muted small">Module 5 - US003. Pure JSP scriptlet validation
        against a hard-coded password constant.</p>

    <% if ("success".equals(result)) { %>
        <div class="alert alert-success"><h3 class="text-success mb-0">Login Successful</h3></div>
    <% } else if ("fail".equals(result)) { %>
        <div class="alert alert-danger"><h3 class="text-danger mb-0">Login Unsuccessful</h3></div>
    <% } %>

    <form method="post">
        <div class="mb-3">
            <label class="form-label">Password</label>
            <input type="password" name="password" class="form-control" required>
        </div>
        <button class="btn btn-primary w-100" type="submit">Login</button>
        <p class="mt-3 text-muted small text-center">
            Demo password: <code>netbank@123</code>
        </p>
    </form>
</div>
<%@ include file="footer.jsp" %>
