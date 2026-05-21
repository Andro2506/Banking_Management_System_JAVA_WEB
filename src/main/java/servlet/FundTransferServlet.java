package servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.CustomerDAO;
import model.BankAccount;
import model.Customer;
import util.DBUtil;

/**
 * Module 7 - US004 Fund transfer.
 *
 * <p>Source / destination account numbers + amount. Verifies sufficient funds,
 * uses a single SQL transaction for the two balance updates so partial state
 * is impossible.</p>
 */
public class FundTransferServlet extends HttpServlet {

    private final CustomerDAO dao = new CustomerDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String src = req.getParameter("sourceAccount");
        String dst = req.getParameter("destinationAccount");
        double amt;
        try { amt = Double.parseDouble(req.getParameter("amount")); }
        catch (NumberFormatException ex) {
            req.setAttribute("error", "Amount must be numeric");
            forward(req, resp);
            return;
        }

        try {
            Customer source = dao.findByAccountNumber(src);
            Customer target = dao.findByAccountNumber(dst);
            if (source == null) { req.setAttribute("error", "Source account " + src + " does not exist"); forward(req, resp); return; }
            if (target == null) { req.setAttribute("error", "Destination account " + dst + " does not exist"); forward(req, resp); return; }
            if (src.equals(dst)) { req.setAttribute("error", "Source and destination accounts must differ"); forward(req, resp); return; }

            BankAccount srcAcc = BankAccount.of(source.getAccountType(), source.getAccountNumber(),
                    source.getFullName(), source.getAccountBalance());
            BankAccount dstAcc = BankAccount.of(target.getAccountType(), target.getAccountNumber(),
                    target.getFullName(), target.getAccountBalance());
            try {
                srcAcc.withdraw(amt);
                dstAcc.deposit(amt);
            } catch (BankAccount.InsufficientFundsException ex) {
                req.setAttribute("error", ex.getMessage());
                forward(req, resp);
                return;
            }

            // Persist both balance updates atomically
            try (Connection c = DBUtil.getConnection()) {
                c.setAutoCommit(false);
                try (PreparedStatement ps = c.prepareStatement(
                        "UPDATE customer SET account_balance=? WHERE account_number=?")) {
                    ps.setDouble(1, srcAcc.balanceInquiry());
                    ps.setString(2, source.getAccountNumber());
                    ps.executeUpdate();
                    ps.setDouble(1, dstAcc.balanceInquiry());
                    ps.setString(2, target.getAccountNumber());
                    ps.executeUpdate();
                    c.commit();
                } catch (SQLException ex) {
                    c.rollback();
                    throw ex;
                }
            }
            req.setAttribute("success",
                    "Transferred " + amt + " from " + src + " to " + dst +
                    ". Source balance: " + srcAcc.balanceInquiry() +
                    ", destination balance: " + dstAcc.balanceInquiry() + ".");
        } catch (SQLException ex) {
            req.setAttribute("error", "Database error: " + ex.getMessage());
        }
        forward(req, resp);
    }

    private void forward(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/jsp/fund_transfer.jsp").forward(req, resp);
    }
}
