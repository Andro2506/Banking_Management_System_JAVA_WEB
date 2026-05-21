package servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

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
        Customer c = new Customer();
        c.setCustomerSsnId(req.getParameter("customerSsnId"));
        String[] nameParts = split(req.getParameter("customerName"));
        c.setFirstName(nameParts[0]);
        c.setLastName(nameParts[1]);
        c.setEmail(req.getParameter("email"));
        c.setDateOfBirth(req.getParameter("dateOfBirth"));
        c.setAddress(req.getParameter("address"));
        c.setContactNumber(req.getParameter("contactNumber"));
        c.setAadharNumber(req.getParameter("aadharNumber"));
        c.setPanNumber(req.getParameter("panNumber"));
        c.setAccountNumber(req.getParameter("accountNumber"));
        c.setAccountType(req.getParameter("accountType"));
        c.setAccountBalance(parseDouble(req.getParameter("accountBalance")));
        c.setIfscCode(req.getParameter("ifscCode"));
        c.setGender(req.getParameter("gender"));
        c.setMaritalStatus(req.getParameter("maritalStatus"));
        c.setOccupation(req.getParameter("occupation"));
        c.setEmployerName(req.getParameter("employerName"));
        c.setEmployerAddress(req.getParameter("employerAddress"));
        c.setUsername(req.getParameter("username"));
        c.setPassword(req.getParameter("password"));

        try {
            dao.insert(c);
            req.setAttribute("success", "Customer Registration Successful");
        } catch (SQLException ex) {
            req.setAttribute("error", "Could not save customer: " + ex.getMessage());
            req.setAttribute("customer", c);
            forward(req, resp, "/jsp/customer_add.jsp");
            return;
        }
        listCustomers(req, resp);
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
        String ssn      = req.getParameter("customerSsnId");
        String address  = req.getParameter("address");
        String phone    = req.getParameter("contactNumber");
        String email    = req.getParameter("email");
        boolean ok = dao.updateContact(ssn, address, phone, email);
        if (ok) req.setAttribute("success", "Customer details updated successfully");
        else    req.setAttribute("error",   "Could not update customer with SSN " + ssn);
        listCustomers(req, resp);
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
        String ssn = req.getParameter("customerSsnId");
        boolean ok = dao.delete(ssn);
        if (ok) req.setAttribute("success", "Customer deleted successfully");
        else    req.setAttribute("error",   "Could not delete customer with SSN " + ssn);
        listCustomers(req, resp);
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
}
