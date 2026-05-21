package servlet;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.EmployeeDAO;
import model.Employee;

/** Module 1 - US001 Employee Registration. */
public class EmployeeRegisterServlet extends HttpServlet {

    private final EmployeeDAO dao = new EmployeeDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/jsp/employee_register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String first   = req.getParameter("firstName");
        String last    = req.getParameter("lastName");
        String email   = req.getParameter("email");
        String contact = req.getParameter("contactNumber");
        String desg    = req.getParameter("designation");
        String salary  = req.getParameter("salary");
        String pwd     = req.getParameter("password");
        String confirm = req.getParameter("confirmPassword");

        if (pwd == null || !pwd.equals(confirm)) {
            req.setAttribute("error", "Password and Confirm Password do not match.");
            req.getRequestDispatcher("/jsp/employee_register.jsp").forward(req, resp);
            return;
        }

        try {
            Employee e = new Employee();
            e.setFirstName(first);
            e.setLastName(last);
            e.setEmail(email);
            e.setContactNumber(contact);
            e.setDesignation(desg);
            e.setSalary(salary == null || salary.isEmpty() ? 0.0 : Double.parseDouble(salary));
            e.setPassword(pwd);
            e.setConfirmPassword(confirm);

            int id = dao.register(e);
            req.setAttribute("employee", e);
            req.setAttribute("employeeId", id);
            req.getRequestDispatcher("/jsp/employee_register_success.jsp").forward(req, resp);
        } catch (SQLException | NumberFormatException ex) {
            req.setAttribute("error", "Registration failed: " + ex.getMessage());
            req.getRequestDispatcher("/jsp/employee_register.jsp").forward(req, resp);
        }
    }
}
