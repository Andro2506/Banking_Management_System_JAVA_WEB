package util;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Redirects to the login page when no employee is bound to the session.
 * Mapped via web.xml to all post-login resources.
 */
public class SessionFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) { }

    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest hreq = (HttpServletRequest) req;
        HttpServletResponse hres = (HttpServletResponse) resp;
        HttpSession session = hreq.getSession(false);
        boolean loggedIn = session != null && session.getAttribute("employee") != null;
        if (loggedIn) {
            chain.doFilter(req, resp);
        } else {
            hres.sendRedirect(hreq.getContextPath() + "/jsp/employee_login.jsp?msg=session-expired");
        }
    }

    @Override
    public void destroy() { }
}
