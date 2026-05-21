package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.CustomerDAO;
import model.Customer;

/**
 * Module 5 - US002 Customer Login (Servlet).
 * Validates Username + Password against the customer table; emits a plain
 * "Login Successful" / "Login Unsuccessful" message page on submit.
 */
public class CustomerLoginServlet extends HttpServlet {

    private final CustomerDAO dao = new CustomerDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/jsp/customer_login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        boolean ok = false;
        Customer c = null;
        try {
            c  = dao.login(username, password);
            ok = c != null;
        } catch (SQLException ex) {
            // fall through with ok=false
        }

        if (ok) {
            HttpSession s = req.getSession(true);
            s.setAttribute("customer", c);
        }

        resp.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = resp.getWriter()) {
            out.println("<!doctype html><html><head>");
            out.println("<title>Customer Login</title>");
            out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>");
            out.println("</head><body><div class='container py-5' style='max-width:520px'>");
            out.println("<h2 class='mb-4'>Customer Login</h2>");
            if (ok) {
                out.println("<div class='alert alert-success'><h3 class='text-success mb-0'>Login Successful</h3></div>");
                out.println("<p>Welcome, " + escape(c.getFullName()) + " ("
                        + escape(c.getCustomerSsnId()) + ")</p>");
                out.println("<a class='btn btn-primary' href='" + req.getContextPath()
                        + "/balanceInquiry?acc=" + escape(c.getAccountNumber()) + "'>Check Balance</a>");
            } else {
                out.println("<div class='alert alert-danger'><h3 class='text-danger mb-0'>Login Unsuccessful</h3></div>");
            }
            out.println("<a class='btn btn-secondary' href='" + req.getContextPath()
                    + "/jsp/customer_login.jsp'>Try Again</a>");
            out.println("</div></body></html>");
        }
    }

    private static String escape(String s) {
        return s == null ? "" : s.replace("<", "&lt;").replace(">", "&gt;").replace("&", "&amp;");
    }
}
