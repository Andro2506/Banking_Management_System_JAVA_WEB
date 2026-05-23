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
 * Module 2 - Customer CRUD.
 * <p>Routes by {@code action} request parameter:
 * {@code add}, {@code list}, {@code editForm}, {@code edit},
 * {@code deleteForm}, {@code delete}, {@code view}.</p>
 */
public class CustomerServlet extends HttpServlet {

    private final CustomerDAO dao = new CustomerDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        route(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        route(req, resp);
    }

    private void route(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";
        try {
            switch (action) {
                case "addForm":    forward(req, resp, "/jsp/customer_add.jsp"); break;
                case "add":        addCustomer(req, resp); break;
                case "list":       listCustomers(req, resp); break;
                case "view":       viewCustomer(req, resp); break;
                case "editForm":   editForm(req, resp); break;
                case "edit":       editCustomer(req, resp); break;
                case "deleteForm": deleteForm(req, resp); break;
                case "delete":     deleteCustomer(req, resp); break;
                default:           listCustomers(req, resp);
            }
        } catch (SQLException ex) {
            req.setAttribute("error", "Database error: " + ex.getMessage());
            forward(req, resp, "/jsp/customer_list.jsp");
        }
    }

    private void addCustomer(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException, SQLException {
        // Bind form fields (always trim to defeat copy-paste leading/trailing whitespace)
        Customer c = new Customer();
        c.setCustomerSsnId(trim(req.getParameter("customerSsnId")));
        String[] nameParts = split(req.getParameter("customerName"));
        c.setFirstName(nameParts[0]);
        c.setLastName(nameParts[1]);
        c.setEmail(trim(req.getParameter("email")));
        c.setDateOfBirth(trim(req.getParameter("dateOfBirth")));
        c.setAddress(trim(req.getParameter("address")));
        c.setContactNumber(trim(req.getParameter("contactNumber")));
        c.setAadharNumber(trim(req.getParameter("aadharNumber")));
        c.setPanNumber(trim(req.getParameter("panNumber")));
        c.setAccountNumber(trim(req.getParameter("accountNumber")));
        c.setAccountType(trim(req.getParameter("accountType")));
        c.setAccountBalance(parseDouble(req.getParameter("accountBalance")));
        c.setIfscCode(trim(req.getParameter("ifscCode")));
        c.setGender(trim(req.getParameter("gender")));
        c.setMaritalStatus(trim(req.getParameter("maritalStatus")));
        c.setOccupation(trim(req.getParameter("occupation")));
        c.setEmployerName(trim(req.getParameter("employerName")));
        c.setEmployerAddress(trim(req.getParameter("employerAddress")));
        c.setUsername(trim(req.getParameter("username")));
        c.setPassword(trim(req.getParameter("password")));

        // 1. Server-side validation - the three fields the form marks as required.
        if (isBlank(c.getCustomerSsnId())
                || isBlank(c.getFirstName())
                || isBlank(c.getAccountNumber())) {
            renderAddFormWithError(req, resp, c,
                    "Customer SSN ID, Name and Account Number are required.");
            return;
        }

        // 2. Friendly duplicate-SSN check (PK violation manifests as a generic
        //    SQLException; we reword it before the DB even has to complain).
        if (dao.findBySsn(c.getCustomerSsnId()) != null) {
            renderAddFormWithError(req, resp, c,
                    "A customer with SSN " + c.getCustomerSsnId()
                            + " already exists. Please use a different SSN.");
            return;
        }
        if (!isBlank(c.getAccountNumber())
                && dao.findByAccountNumber(c.getAccountNumber()) != null) {
            renderAddFormWithError(req, resp, c,
                    "Account number " + c.getAccountNumber()
                            + " is already in use. Please pick a different one.");
            return;
        }

        // 3. Insert. Catch Exception (not just SQLException) so an unexpected
        //    failure surfaces as a visible message instead of the 500 page.
        try {
            dao.insert(c);
        } catch (Exception ex) {
            ex.printStackTrace();   // helpful in catalina.out / Eclipse console
            renderAddFormWithError(req, resp, c,
                    "Could not save customer: " + ex.getMessage());
            return;
        }

        // 4. POST-Redirect-GET: stash the success message in the session so the
        //    target page can show it, then redirect to the list page. Refreshing
        //    the list will not re-submit the form.
        flash(req, "success", "Customer Registration Successful (SSN "
                + c.getCustomerSsnId() + ")");
        resp.sendRedirect(req.getContextPath() + "/customer?action=list");
    }

    /** Re-renders the add form with the user's input preserved and an error banner. */
    private void renderAddFormWithError(HttpServletRequest req, HttpServletResponse resp,
                                        Customer c, String errorMessage)
            throws ServletException, IOException {
        req.setAttribute("error", errorMessage);
        req.setAttribute("customer", c);
        forward(req, resp, "/jsp/customer_add.jsp");
    }

    private void listCustomers(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException, SQLException {
        List<Customer> customers = dao.findAll();
        req.setAttribute("customers", customers);
        forward(req, resp, "/jsp/customer_list.jsp");
    }

    private void viewCustomer(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException, SQLException {
        String ssn = req.getParameter("ssn");
        Customer c = dao.findBySsn(ssn);
        req.setAttribute("customer", c);
        forward(req, resp, "/jsp/customer_view.jsp");
    }

    private void editForm(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException, SQLException {
        String ssn = req.getParameter("ssn");
        Customer c = dao.findBySsn(ssn);
        if (c == null) {
            req.setAttribute("error", "Customer with SSN " + ssn + " not found.");
            listCustomers(req, resp);
            return;
        }
        req.setAttribute("customer", c);
        forward(req, resp, "/jsp/customer_edit.jsp");
    }

    private void editCustomer(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException, SQLException {
        String ssn      = trim(req.getParameter("customerSsnId"));
        String address  = trim(req.getParameter("address"));
        String phone    = trim(req.getParameter("contactNumber"));
        String email    = trim(req.getParameter("email"));
        boolean ok = dao.updateContact(ssn, address, phone, email);
        if (ok) flash(req, "success", "Customer " + ssn + " updated successfully");
        else    flash(req, "error",   "Could not update customer with SSN " + ssn);
        resp.sendRedirect(req.getContextPath() + "/customer?action=list");
    }

    private void deleteForm(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException, SQLException {
        String ssn = req.getParameter("ssn");
        Customer c = dao.findBySsn(ssn);
        if (c == null) {
            req.setAttribute("error", "Customer with SSN " + ssn + " not found.");
            listCustomers(req, resp);
            return;
        }
        req.setAttribute("customer", c);
        forward(req, resp, "/jsp/customer_delete.jsp");
    }

    private void deleteCustomer(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException, SQLException {
        String ssn = trim(req.getParameter("customerSsnId"));
        boolean ok = dao.delete(ssn);
        if (ok) flash(req, "success", "Customer " + ssn + " deleted successfully");
        else    flash(req, "error",   "Could not delete customer with SSN " + ssn);
        resp.sendRedirect(req.getContextPath() + "/customer?action=list");
    }

    private void forward(HttpServletRequest req, HttpServletResponse resp, String path)
            throws ServletException, IOException {
        req.getRequestDispatcher(path).forward(req, resp);
    }

    private static String[] split(String fullName) {
        if (fullName == null) return new String[]{"", ""};
        String[] parts = fullName.trim().split("\\s+", 2);
        return new String[]{parts[0], parts.length > 1 ? parts[1] : ""};
    }

    private static double parseDouble(String s) {
        if (s == null || s.trim().isEmpty()) return 0.0;
        try { return Double.parseDouble(s); } catch (NumberFormatException ex) { return 0.0; }
    }

    private static String trim(String s) { return s == null ? null : s.trim(); }

    private static boolean isBlank(String s) { return s == null || s.trim().isEmpty(); }

    /** Stashes a one-shot message in the session so it survives a redirect. */
    private static void flash(HttpServletRequest req, String key, String message) {
        HttpSession s = req.getSession(true);
        s.setAttribute("flash_" + key, message);
    }
}
