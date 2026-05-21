package servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Module 5 - US001 NetBanking login (Servlet).
 * Validates the entered password against a hard-coded constant.
 */
public class NetBankingLoginServlet extends HttpServlet {

    /** Hard-coded NetBanking master password (per US001). */
    private static final String NETBANKING_PASSWORD = "netbank@123";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/jsp/netbanking_login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String pwd = req.getParameter("password");
        boolean ok = NETBANKING_PASSWORD.equals(pwd);

        resp.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = resp.getWriter()) {
            out.println("<!doctype html><html><head>");
            out.println("<title>NetBanking Login</title>");
            out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");
            out.println("</head><body><div class='container py-5' style='max-width:520px'>");
            out.println("<h2 class='mb-4'>NetBanking Login (Servlet)</h2>");
            if (ok) {
                out.println("<div class='alert alert-success'><h3 class='text-success mb-0'>Login Successful</h3></div>");
            } else {
                out.println("<div class='alert alert-danger'><h3 class='text-danger mb-0'>Login Unsuccessful</h3></div>");
            }
            out.println("<a href='" + req.getContextPath() + "/jsp/netbanking_login.jsp' class='btn btn-secondary'>Try Again</a>");
            out.println("<a href='" + req.getContextPath() + "/jsp/home.jsp' class='btn btn-link'>Back</a>");
            out.println("</div></body></html>");
        }
    }
}
