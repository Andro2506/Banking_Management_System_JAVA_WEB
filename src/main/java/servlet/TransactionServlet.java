package servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.CustomerDAO;
import dao.TransactionDAO;
import model.Customer;
import model.Transaction;

/**
 * Module 3 - Transaction add + search.
 *
 * <p>Routes by {@code action}: {@code addForm} (default), {@code add},
 * {@code search}, {@code list}.</p>
 */
public class TransactionServlet extends HttpServlet {

    private final TransactionDAO txDao = new TransactionDAO();
    private final CustomerDAO    custDao = new CustomerDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException { route(req, resp); }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException { route(req, resp); }

    private void route(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "addForm";
        try {
            switch (action) {
                case "addForm": forward(req, resp, "/jsp/transaction_add.jsp"); break;
                case "add":     add(req, resp); break;
                case "list":    list(req, resp); break;
                case "search":  search(req, resp); break;
                default:        forward(req, resp, "/jsp/transaction_add.jsp");
            }
        } catch (SQLException ex) {
            req.setAttribute("error", "Database error: " + ex.getMessage());
            forward(req, resp, "/jsp/transaction_search.jsp");
        }
    }

    private void add(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException, SQLException {
        String ssn = req.getParameter("customerSsnId");
        Customer c = custDao.findBySsn(ssn);
        if (c == null) {
            req.setAttribute("error", "Account does not exist for SSN " + ssn);
            forward(req, resp, "/jsp/transaction_add.jsp");
            return;
        }

        double amount = parseDouble(req.getParameter("amountOfTransaction"));
        String creditDebit = req.getParameter("creditDebit");
        double newBalance = c.getAccountBalance();
        if ("Debit".equalsIgnoreCase(creditDebit)) {
            if (amount > c.getAccountBalance()) {
                req.setAttribute("error", "Insufficient funds. Available balance: " + c.getAccountBalance());
                forward(req, resp, "/jsp/transaction_add.jsp");
                return;
            }
            newBalance -= amount;
        } else {
            newBalance += amount;
        }

        Transaction t = new Transaction();
        t.setCustomerSsnId(ssn);
        t.setCustomerName(c.getFullName());
        t.setAccountNumber(c.getAccountNumber());
        t.setIfscCode(c.getIfscCode());
        t.setAccountBalance(newBalance);
        t.setAadharCardNo(c.getAadharNumber());
        t.setPanCardNo(c.getPanNumber());
        String date = req.getParameter("date");
        if (date == null || date.isEmpty()) date = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        t.setDate(date);
        t.setContactNumber(c.getContactNumber());
        t.setModeOfTransaction(req.getParameter("modeOfTransaction"));
        t.setAmountOfTransaction(amount);
        t.setCreditDebit(creditDebit);

        int id = txDao.insert(t);
        custDao.updateBalance(ssn, newBalance);   // post-transaction balance update (US006)

        req.setAttribute("success",
                "Transaction recorded successfully (Transaction ID " + id + "). New balance: " + newBalance);
        list(req, resp);
    }

    private void list(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException, SQLException {
        List<Transaction> txs = txDao.findAll();
        req.setAttribute("transactions", txs);
        forward(req, resp, "/jsp/transaction_search.jsp");
    }

    private void search(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException, SQLException {
        String ssn = req.getParameter("ssn");
        String acc = req.getParameter("acc");
        List<Transaction> txs;
        if (ssn != null && !ssn.isEmpty())     txs = txDao.findBySsn(ssn);
        else if (acc != null && !acc.isEmpty()) txs = txDao.findByAccountNumber(acc);
        else                                    txs = txDao.findAll();
        req.setAttribute("transactions", txs);
        // Look up the customer too so the search page can show full account profile
        if (ssn != null && !ssn.isEmpty()) req.setAttribute("customer", custDao.findBySsn(ssn));
        else if (acc != null && !acc.isEmpty()) req.setAttribute("customer", custDao.findByAccountNumber(acc));
        forward(req, resp, "/jsp/transaction_search.jsp");
    }

    private void forward(HttpServletRequest req, HttpServletResponse resp, String path)
            throws ServletException, IOException {
        req.getRequestDispatcher(path).forward(req, resp);
    }

    private static double parseDouble(String s) {
        if (s == null || s.trim().isEmpty()) return 0.0;
        try { return Double.parseDouble(s); } catch (NumberFormatException ex) { return 0.0; }
    }
}
