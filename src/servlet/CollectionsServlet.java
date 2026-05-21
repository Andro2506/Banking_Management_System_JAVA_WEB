package servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.BankAccount;
import model.Customer;

/**
 * Module 7 - US001 (collection-backed customer registry) + US002 (exception
 * handling) + US003 (account hierarchy) + US005 (balance inquiry) demo.
 *
 * <p>The collection lives in the {@link ServletContext} so it survives across
 * requests but is not persisted to the database.</p>
 */
public class CollectionsServlet extends HttpServlet {

    private static final String CTX_KEY = "memCustomers";

    @SuppressWarnings("unchecked")
    private Map<String, Customer> registry(ServletContext ctx) {
        Map<String, Customer> reg = (Map<String, Customer>) ctx.getAttribute(CTX_KEY);
        if (reg == null) {
            reg = new LinkedHashMap<>();
            ctx.setAttribute(CTX_KEY, reg);
        }
        return reg;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException { route(req, resp); }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException { route(req, resp); }

    private void route(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Map<String, Customer> reg = registry(getServletContext());
        String action = req.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "add":      addCustomer(req, reg); break;
                case "remove":   removeCustomer(req, reg); break;
                case "lookup":   lookupCustomer(req, reg); break;
                case "deposit":
                case "withdraw":
                    accountOp(req, reg, action);
                    break;
                default:         /* list */
            }
        } catch (Exception ex) {
            req.setAttribute("error", ex.getMessage());
        }

        // expose data for the JSP
        req.setAttribute("customers", new ArrayList<>(reg.values()));
        req.setAttribute("totalCount", reg.size());
        req.getRequestDispatcher("/jsp/collections_demo.jsp").forward(req, resp);
    }

    private void addCustomer(HttpServletRequest req, Map<String, Customer> reg) {
        String acc = req.getParameter("accountNumber");
        if (acc == null || acc.trim().isEmpty())
            throw new IllegalArgumentException("Account Number is required");
        if (reg.containsKey(acc))
            throw new IllegalArgumentException("Account " + acc + " already exists");

        Customer c = new Customer();
        c.setCustomerSsnId(req.getParameter("ssn"));
        String[] nm = (req.getParameter("name") == null ? "" : req.getParameter("name")).trim().split("\\s+", 2);
        c.setFirstName(nm[0]);
        c.setLastName(nm.length > 1 ? nm[1] : "");
        c.setEmail(req.getParameter("email"));
        c.setAddress(req.getParameter("address"));
        c.setContactNumber(req.getParameter("contactNumber"));
        c.setAadharNumber(req.getParameter("aadharNumber"));
        c.setPanNumber(req.getParameter("panNumber"));
        c.setAccountNumber(acc);
        c.setAccountType(req.getParameter("accountType"));
        try {
            c.setAccountBalance(Double.parseDouble(req.getParameter("initialDeposit")));
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Initial deposit must be numeric");
        }
        reg.put(acc, c);
        req.setAttribute("success", "Customer added to in-memory registry");
    }

    private void removeCustomer(HttpServletRequest req, Map<String, Customer> reg) {
        String acc = req.getParameter("accountNumber");
        Customer removed = reg.remove(acc);
        if (removed == null) throw new IllegalArgumentException("Account does not exist");
        req.setAttribute("success", "Removed account " + acc);
    }

    private void lookupCustomer(HttpServletRequest req, Map<String, Customer> reg) {
        String acc = req.getParameter("accountNumber");
        Customer c = reg.get(acc);
        if (c == null) throw new IllegalArgumentException("Account does not exist");
        req.setAttribute("found", c);
    }

    /** Wraps the registry entry in a {@link BankAccount} subtype to demo the hierarchy. */
    private void accountOp(HttpServletRequest req, Map<String, Customer> reg, String op)
            throws BankAccount.InsufficientFundsException {
        String acc = req.getParameter("accountNumber");
        Customer c = reg.get(acc);
        if (c == null) throw new IllegalArgumentException("Account does not exist");
        double amt;
        try { amt = Double.parseDouble(req.getParameter("amount")); }
        catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Amount must be numeric");
        }

        BankAccount ba = BankAccount.of(c.getAccountType(), c.getAccountNumber(),
                c.getFullName(), c.getAccountBalance());
        if ("deposit".equals(op)) ba.deposit(amt);
        else                       ba.withdraw(amt);
        c.setAccountBalance(ba.balanceInquiry());
        req.setAttribute("success",
                op.substring(0, 1).toUpperCase() + op.substring(1) + " successful. New balance: " + ba.balanceInquiry());
    }
}
