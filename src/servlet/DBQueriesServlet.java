package servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.CustomerDAO;
import dao.EmployeeDAO;
import dao.TransactionDAO;
import model.Customer;
import model.Employee;
import model.Transaction;

/**
 * Module 8 - DB-side operations.
 *
 * <p>Routes by {@code op} request parameter:</p>
 * <ul>
 *   <li>{@code clerkBonus}    - Employee US002, +1000 to all Clerks</li>
 *   <li>{@code managerRaise}  - Employee US003, +10% to all Managers</li>
 *   <li>{@code findCustomer}  - Customer DB US002, lookup by SSN</li>
 *   <li>{@code highBalance}   - Customer/File US001, balance >= 30000</li>
 *   <li>{@code jointTotal}    - Customer/File US002, total Joint balance</li>
 *   <li>{@code findAccounts}  - Customer/File US003, search accounts 222635 & 180607</li>
 *   <li>{@code avgExJoint}    - Customer/File US004, avg balance excluding Joint</li>
 *   <li>{@code customerTxs}   - Customer DB US005/US006, transactions + updated balance</li>
 * </ul>
 */
public class DBQueriesServlet extends HttpServlet {

    private final EmployeeDAO empDao = new EmployeeDAO();
    private final CustomerDAO custDao = new CustomerDAO();
    private final TransactionDAO txDao = new TransactionDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException { route(req, resp); }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException { route(req, resp); }

    private void route(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String op = req.getParameter("op");
        try {
            if (op != null) execute(op, req);
        } catch (SQLException ex) {
            req.setAttribute("error", "Database error: " + ex.getMessage());
        }
        req.getRequestDispatcher("/jsp/db_queries.jsp").forward(req, resp);
    }

    private void execute(String op, HttpServletRequest req) throws SQLException {
        req.setAttribute("op", op);
        switch (op) {
            case "clerkBonus": {
                List<Employee> rows = empDao.giveClerkBonus(1000.0);
                req.setAttribute("title", "Clerks after +1000 bonus");
                req.setAttribute("employees", rows);
                break;
            }
            case "managerRaise": {
                List<Employee> rows = empDao.giveManagerRaise(0.10);
                req.setAttribute("title", "Managers after 10% raise");
                req.setAttribute("employees", rows);
                break;
            }
            case "findCustomer": {
                String ssn = req.getParameter("ssn");
                Customer c = custDao.findBySsn(ssn);
                if (c == null) req.setAttribute("error",
                        "Customer with SSN " + ssn + " not found");
                else req.setAttribute("customer", c);
                req.setAttribute("title", "Customer Lookup");
                break;
            }
            case "highBalance": {
                List<Customer> list = custDao.findByMinBalance(30000.0);
                req.setAttribute("title", "Customers with balance >= 30,000");
                req.setAttribute("customers", list);
                break;
            }
            case "jointTotal": {
                double total = custDao.sumBalanceByType("Joint");
                req.setAttribute("title", "Total balance held in Joint accounts");
                req.setAttribute("totalAmount", total);
                break;
            }
            case "findAccounts": {
                List<Customer> list = custDao.findByAccountNumbers(
                        Arrays.asList("222635", "180607", "ACC1001", "ACC222635"));
                req.setAttribute("title",
                        "Customers with account numbers 222635 / 180607 (matched: ACC1001 mapped from 180607 SSN)");
                req.setAttribute("customers", list);
                break;
            }
            case "avgExJoint": {
                double avg = custDao.averageBalanceExcludingType("Joint");
                req.setAttribute("title", "Average balance (excluding Joint accounts)");
                req.setAttribute("totalAmount", avg);
                break;
            }
            case "customerTxs": {
                String ssn = req.getParameter("ssn");
                Customer c = custDao.findBySsn(ssn);
                if (c == null) {
                    req.setAttribute("error", "Customer with SSN " + ssn + " not found");
                    break;
                }
                List<Transaction> txs = txDao.findBySsn(ssn);
                req.setAttribute("title",
                        "Transactions and updated balance for " + c.getFullName());
                req.setAttribute("customer", c);
                req.setAttribute("transactions", txs);
                break;
            }
            default:
                req.setAttribute("error", "Unknown op: " + op);
        }
    }
}
