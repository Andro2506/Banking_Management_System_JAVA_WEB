package servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.LoanDAO;
import model.Loan;

/** Module 4 - Loan management (view-before-update / view-before-delete). */
public class LoanServlet extends HttpServlet {

    private final LoanDAO dao = new LoanDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException { route(req, resp); }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException { route(req, resp); }

    private void route(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";
        try {
            switch (action) {
                case "addForm":    forward(req, resp, "/jsp/loan_form.jsp"); break;
                case "add":        add(req, resp); break;
                case "list":       list(req, resp); break;
                case "editForm":   editForm(req, resp); break;
                case "edit":       edit(req, resp); break;
                case "deleteForm": deleteForm(req, resp); break;
                case "delete":     delete(req, resp); break;
                default:           list(req, resp);
            }
        } catch (SQLException ex) {
            req.setAttribute("error", "Database error: " + ex.getMessage());
            forward(req, resp, "/jsp/loan_list.jsp");
        }
    }

    private void list(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException, SQLException {
        List<Loan> loans = dao.findAll();
        req.setAttribute("loans", loans);
        forward(req, resp, "/jsp/loan_list.jsp");
    }

    private void add(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException, SQLException {
        Loan l = new Loan();
        l.setCustomerSsnId(req.getParameter("customerSsnId"));
        l.setLoanAmount(parseDouble(req.getParameter("loanAmount")));
        l.setLengthOfLoanDuration(parseInt(req.getParameter("lengthOfLoanDuration")));
        l.setLoanType(req.getParameter("loanType"));
        int id = dao.insert(l);
        req.setAttribute("success", "Loan #" + id + " issued successfully");
        list(req, resp);
    }

    private void editForm(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException, SQLException {
        int id = parseInt(req.getParameter("id"));
        Loan l = dao.findById(id);
        if (l == null) {
            req.setAttribute("error", "Loan #" + id + " not found");
            list(req, resp);
            return;
        }
        req.setAttribute("loan", l);
        forward(req, resp, "/jsp/loan_edit.jsp");
    }

    private void edit(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException, SQLException {
        Loan l = new Loan();
        l.setLoanId(parseInt(req.getParameter("loanId")));
        l.setLoanAmount(parseDouble(req.getParameter("loanAmount")));
        l.setLengthOfLoanDuration(parseInt(req.getParameter("lengthOfLoanDuration")));
        l.setLoanType(req.getParameter("loanType"));
        boolean ok = dao.update(l);
        if (ok) req.setAttribute("success", "Loan #" + l.getLoanId() + " updated successfully");
        else    req.setAttribute("error",   "Loan #" + l.getLoanId() + " could not be updated");
        list(req, resp);
    }

    private void deleteForm(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException, SQLException {
        int id = parseInt(req.getParameter("id"));
        Loan l = dao.findById(id);
        if (l == null) {
            req.setAttribute("error", "Loan #" + id + " not found");
            list(req, resp);
            return;
        }
        req.setAttribute("loan", l);
        forward(req, resp, "/jsp/loan_delete.jsp");
    }

    private void delete(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException, SQLException {
        int id = parseInt(req.getParameter("loanId"));
        boolean ok = dao.delete(id);
        if (ok) req.setAttribute("success", "Loan #" + id + " deleted");
        else    req.setAttribute("error",   "Loan #" + id + " could not be deleted");
        list(req, resp);
    }

    private void forward(HttpServletRequest req, HttpServletResponse resp, String path)
            throws ServletException, IOException {
        req.getRequestDispatcher(path).forward(req, resp);
    }

    private static int parseInt(String s) {
        if (s == null || s.trim().isEmpty()) return 0;
        try { return Integer.parseInt(s); } catch (NumberFormatException ex) { return 0; }
    }

    private static double parseDouble(String s) {
        if (s == null || s.trim().isEmpty()) return 0.0;
        try { return Double.parseDouble(s); } catch (NumberFormatException ex) { return 0.0; }
    }
}
