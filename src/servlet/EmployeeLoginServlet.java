package servlet;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.EmployeeDAO;
import model.Employee;

/** Module 1 - US002 Employee Login. */
public class EmployeeLoginServlet extends HttpServlet {

    private final EmployeeDAO dao = new EmployeeDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/jsp/employee_login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String idStr = req.getParameter("employeeId");
        String pwd   = req.getParameter("password");
        try {
            int id = Integer.parseInt(idStr);
            Employee e = dao.login(id, pwd);
            if (e == null) {
                req.setAttribute("error", "Invalid Employee ID or Password.");
                req.getRequestDispatcher("/jsp/employee_login.jsp").forward(req, resp);
                return;
            }
            HttpSession session = req.getSession(true);
            session.setAttribute("employee", e);
            // FR US002: success popup, then home
            resp.sendRedirect(req.getContextPath() + "/jsp/home.jsp?login=success");
        } catch (NumberFormatException nfe) {
            req.setAttribute("error", "Employee ID must be numeric.");
            req.getRequestDispatcher("/jsp/employee_login.jsp").forward(req, resp);
        } catch (SQLException ex) {
            req.setAttribute("error", "Login failed: " + ex.getMessage());
            req.getRequestDispatcher("/jsp/employee_login.jsp").forward(req, resp);
        }
    }
}
