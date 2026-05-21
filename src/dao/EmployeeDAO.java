package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import model.Employee;
import util.DBUtil;

public class EmployeeDAO {

    /** @return generated 7-digit employee_id */
    public int register(Employee e) throws SQLException {
        String sql = "INSERT INTO employee(first_name,last_name,email,contact_number," +
                "designation,salary,password,confirm_password) VALUES(?,?,?,?,?,?,?,?)";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, e.getFirstName());
            ps.setString(2, e.getLastName());
            ps.setString(3, e.getEmail());
            ps.setString(4, e.getContactNumber());
            ps.setString(5, e.getDesignation());
            ps.setDouble(6, e.getSalary());
            ps.setString(7, e.getPassword());
            ps.setString(8, e.getConfirmPassword());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    int id = keys.getInt(1);
                    e.setEmployeeId(id);
                    return id;
                }
            }
        }
        return -1;
    }

    public Employee login(int employeeId, String password) throws SQLException {
        String sql = "SELECT * FROM employee WHERE employee_id=? AND password=?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, employeeId);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        }
        return null;
    }

    public Employee findById(int id) throws SQLException {
        String sql = "SELECT * FROM employee WHERE employee_id=?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        }
        return null;
    }

    public List<Employee> findAll() throws SQLException {
        List<Employee> out = new ArrayList<>();
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM employee ORDER BY employee_id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) out.add(map(rs));
        }
        return out;
    }

    /** Module 8 - US002: bonus 1000 to every Clerk. */
    public List<Employee> giveClerkBonus(double bonus) throws SQLException {
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "UPDATE employee SET salary = salary + ? WHERE designation='Clerk'")) {
            ps.setDouble(1, bonus);
            ps.executeUpdate();
        }
        return findByDesignation("Clerk");
    }

    /** Module 8 - US003: 10% raise for every Manager. */
    public List<Employee> giveManagerRaise(double pctFraction) throws SQLException {
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "UPDATE employee SET salary = salary * (1 + ?) WHERE designation='Manager'")) {
            ps.setDouble(1, pctFraction);
            ps.executeUpdate();
        }
        return findByDesignation("Manager");
    }

    public List<Employee> findByDesignation(String designation) throws SQLException {
        List<Employee> out = new ArrayList<>();
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "SELECT * FROM employee WHERE designation=? ORDER BY employee_id")) {
            ps.setString(1, designation);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) out.add(map(rs));
            }
        }
        return out;
    }

    private Employee map(ResultSet rs) throws SQLException {
        Employee e = new Employee();
        e.setEmployeeId(rs.getInt("employee_id"));
        e.setFirstName(rs.getString("first_name"));
        e.setLastName(rs.getString("last_name"));
        e.setEmail(rs.getString("email"));
        e.setContactNumber(rs.getString("contact_number"));
        e.setDesignation(rs.getString("designation"));
        e.setSalary(rs.getDouble("salary"));
        e.setPassword(rs.getString("password"));
        return e;
    }
}
