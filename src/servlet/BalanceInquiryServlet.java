package servlet;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.CustomerDAO;
import model.Customer;

/**
 * Module 7 - US005 Balance Inquiry.
 *
 * <p>Accepts an account number and renders the resolved customer's balance
 * (along with full identifying details) via {@code balance_inquiry.jsp}.</p>
 */
public class BalanceInquiryServlet extends HttpServlet {

    private final CustomerDAO dao = new CustomerDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String acc = req.getParameter("acc");
        if (acc != null && !acc.isEmpty()) lookup(acc, req);
        forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        lookup(req.getParameter("acc"), req);
        forward(req, resp);
    }

    private void lookup(String acc, HttpServletRequest req) {
        if (acc == null || acc.trim().isEmpty()) {
            req.setAttribute("error", "Account Number is required");
            return;
        }
        try {
            Customer c = dao.findByAccountNumber(acc);
            if (c == null) req.setAttribute("error", "Account does not exist: " + acc);
            else           req.setAttribute("customer", c);
        } catch (SQLException ex) {
            req.setAttribute("error", "Database error: " + ex.getMessage());
        }
    }

    private void forward(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/jsp/balance_inquiry.jsp").forward(req, resp);
    }
}
