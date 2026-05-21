package servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.CustomerDAO;
import model.Customer;

/**
 * Module 6 - Customer Registration MVC.
 *
 * <p>Simplified Account-Details CRUD (Account Number, AccountHolderName,
 * Gender, DOB, State/City, AccountType, Balance) - reuses the customer
 * table but only exposes the requirement's fields.</p>
 *
 * <p>Routes: {@code list} (default), {@code addForm}, {@code add},
 * {@code editForm}, {@code edit}, {@code delete}.</p>
 *
 * Session-managed: relies on the SessionFilter mapped to /customerMvc.
 */
public class CustomerMvcServlet extends HttpServlet {

    private final CustomerDAO dao = new CustomerDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException { route(req, resp); }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException { route(req, resp); }

    private void route(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // Session check - SessionFilter already covers this, but keep an
        // explicit guard for safety.
        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("employee") == null) {
            resp.sendRedirect(req.getContextPath() + "/jsp/employee_login.jsp?msg=session-expired");
            return;
        }

        String action = req.getParameter("action");
        if (action == null) action = "list";
        try {
            switch (action) {
                case "addForm":  forward(req, resp, "/jsp/customer_mvc_form.jsp"); break;
                case "add":      add(req, resp); break;
                case "editForm": editForm(req, resp); break;
                case "edit":     edit(req, resp); break;
                case "delete":   delete(req, resp); break;
                default:         list(req, resp);
            }
        } catch (SQLException ex) {
            req.setAttribute("error", "Database error: " + ex.getMessage());
            forward(req, resp, "/jsp/customer_mvc_list.jsp");
        }
    }

    private void list(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException, SQLException {
        List<Customer> all = dao.findAll();
        req.setAttribute("customers", all);
        forward(req, resp, "/jsp/customer_mvc_list.jsp");
    }

    private void add(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException, SQLException {
        Customer c = new Customer();
        c.setCustomerSsnId(req.getParameter("accountNumber")); // Acc# acts as PK here
        c.setAccountNumber(req.getParameter("accountNumber"));
        String[] nm = splitName(req.getParameter("accountHolderName"));
        c.setFirstName(nm[0]);
        c.setLastName(nm[1]);
        c.setGender(req.getParameter("gender"));
        c.setDateOfBirth(req.getParameter("dateOfBirth"));
        // Reuse 'address' for State/City to avoid bloating the schema.
        c.setAddress(req.getParameter("city") + ", " + req.getParameter("state"));
        c.setAccountType(req.getParameter("accountType"));
        c.setAccountBalance(parseDouble(req.getParameter("balance")));
        try {
            dao.insert(c);
            req.setAttribute("success", "Account created successfully");
        } catch (SQLException ex) {
            req.setAttribute("error", "Could not save: " + ex.getMessage());
            req.setAttribute("customer", c);
            forward(req, resp, "/jsp/customer_mvc_form.jsp");
            return;
        }
        list(req, resp);
    }

    private void editForm(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException, SQLException {
        String acc = req.getParameter("acc");
        Customer c = dao.findByAccountNumber(acc);
        if (c == null) {
            req.setAttribute("error", "Account " + acc + " not found");
            list(req, resp);
            return;
        }
        req.setAttribute("customer", c);
        forward(req, resp, "/jsp/customer_mvc_form.jsp");
    }

    private void edit(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException, SQLException {
        // Edit just the mutable fields - state/city/email/phone.
        String ssn = req.getParameter("customerSsnId");
        String city = req.getParameter("city");
        String state = req.getParameter("state");
        String email = req.getParameter("email");
        String phone = req.getParameter("contactNumber");
        boolean ok = dao.updateContact(ssn,
                (city == null ? "" : city) + ", " + (state == null ? "" : state),
                phone == null ? "" : phone,
                email == null ? "" : email);
        if (ok) req.setAttribute("success", "Account updated successfully");
        else    req.setAttribute("error",   "Could not update account " + ssn);
        list(req, resp);
    }

    private void delete(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException, SQLException {
        String acc = req.getParameter("acc");
        Customer c = dao.findByAccountNumber(acc);
        if (c == null) {
            req.setAttribute("error", "Account " + acc + " not found");
        } else {
            boolean ok = dao.delete(c.getCustomerSsnId());
            if (ok) req.setAttribute("success", "Account deleted");
            else    req.setAttribute("error",   "Could not delete account " + acc);
        }
        list(req, resp);
    }

    private void forward(HttpServletRequest req, HttpServletResponse resp, String path)
            throws ServletException, IOException {
        req.getRequestDispatcher(path).forward(req, resp);
    }

    private static String[] splitName(String fullName) {
        if (fullName == null) return new String[]{"", ""};
        String[] parts = fullName.trim().split("\\s+", 2);
        return new String[]{parts[0], parts.length > 1 ? parts[1] : ""};
    }

    private static double parseDouble(String s) {
        if (s == null || s.trim().isEmpty()) return 0.0;
        try { return Double.parseDouble(s); } catch (NumberFormatException ex) { return 0.0; }
    }
}
