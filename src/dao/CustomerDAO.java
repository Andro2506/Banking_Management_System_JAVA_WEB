package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Customer;
import util.DBUtil;

public class CustomerDAO {

    private static final String INSERT_SQL =
            "INSERT INTO customer(customer_ssn_id,first_name,last_name,email,date_of_birth," +
                    "address,contact_number,aadhar_number,pan_number,account_number," +
                    "account_type,account_balance,ifsc_code,gender,marital_status,occupation," +
                    "employer_name,employer_address,username,password) " +
                    "VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

    public void insert(Customer c) throws SQLException {
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT_SQL)) {
            int i = 1;
            ps.setString(i++, c.getCustomerSsnId());
            ps.setString(i++, c.getFirstName());
            ps.setString(i++, c.getLastName());
            ps.setString(i++, c.getEmail());
            ps.setString(i++, c.getDateOfBirth());
            ps.setString(i++, c.getAddress());
            ps.setString(i++, c.getContactNumber());
            ps.setString(i++, c.getAadharNumber());
            ps.setString(i++, c.getPanNumber());
            ps.setString(i++, c.getAccountNumber());
            ps.setString(i++, c.getAccountType());
            ps.setDouble(i++, c.getAccountBalance());
            ps.setString(i++, c.getIfscCode());
            ps.setString(i++, c.getGender());
            ps.setString(i++, c.getMaritalStatus());
            ps.setString(i++, c.getOccupation());
            ps.setString(i++, c.getEmployerName());
            ps.setString(i++, c.getEmployerAddress());
            ps.setString(i++, c.getUsername());
            ps.setString(i,   c.getPassword());
            ps.executeUpdate();
        }
    }

    /** US004 - update only address / phone / email. SSN cannot change. */
    public boolean updateContact(String ssn, String address, String phone, String email)
            throws SQLException {
        String sql = "UPDATE customer SET address=?, contact_number=?, email=? WHERE customer_ssn_id=?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, address);
            ps.setString(2, phone);
            ps.setString(3, email);
            ps.setString(4, ssn);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateBalance(String ssn, double newBalance) throws SQLException {
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "UPDATE customer SET account_balance=? WHERE customer_ssn_id=?")) {
            ps.setDouble(1, newBalance);
            ps.setString(2, ssn);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(String ssn) throws SQLException {
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "DELETE FROM customer WHERE customer_ssn_id=?")) {
            ps.setString(1, ssn);
            return ps.executeUpdate() > 0;
        }
    }

    public Customer findBySsn(String ssn) throws SQLException {
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "SELECT * FROM customer WHERE customer_ssn_id=?")) {
            ps.setString(1, ssn);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        }
        return null;
    }

    public Customer findByAccountNumber(String acc) throws SQLException {
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "SELECT * FROM customer WHERE account_number=?")) {
            ps.setString(1, acc);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        }
        return null;
    }

    public Customer login(String username, String password) throws SQLException {
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "SELECT * FROM customer WHERE username=? AND password=?")) {
            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        }
        return null;
    }

    public List<Customer> findAll() throws SQLException {
        List<Customer> out = new ArrayList<>();
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "SELECT * FROM customer ORDER BY customer_ssn_id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) out.add(map(rs));
        }
        return out;
    }

    public List<Customer> findByMinBalance(double minBal) throws SQLException {
        List<Customer> out = new ArrayList<>();
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "SELECT * FROM customer WHERE account_balance>=? ORDER BY account_balance DESC")) {
            ps.setDouble(1, minBal);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) out.add(map(rs));
            }
        }
        return out;
    }

    public List<Customer> findByAccountType(String type) throws SQLException {
        List<Customer> out = new ArrayList<>();
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "SELECT * FROM customer WHERE LOWER(account_type)=LOWER(?)")) {
            ps.setString(1, type);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) out.add(map(rs));
            }
        }
        return out;
    }

    public List<Customer> findByAccountNumbers(List<String> accs) throws SQLException {
        List<Customer> out = new ArrayList<>();
        if (accs == null || accs.isEmpty()) return out;
        StringBuilder sb = new StringBuilder(
                "SELECT * FROM customer WHERE account_number IN (");
        for (int i = 0; i < accs.size(); i++) sb.append(i == 0 ? "?" : ",?");
        sb.append(")");
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sb.toString())) {
            for (int i = 0; i < accs.size(); i++) ps.setString(i + 1, accs.get(i));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) out.add(map(rs));
            }
        }
        return out;
    }

    public double averageBalanceExcludingType(String excludeType) throws SQLException {
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "SELECT AVG(account_balance) FROM customer WHERE LOWER(account_type)<>LOWER(?)")) {
            ps.setString(1, excludeType);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getDouble(1);
            }
        }
        return 0.0;
    }

    public double sumBalanceByType(String type) throws SQLException {
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "SELECT COALESCE(SUM(account_balance),0) FROM customer " +
                     "WHERE LOWER(account_type)=LOWER(?)")) {
            ps.setString(1, type);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getDouble(1);
            }
        }
        return 0.0;
    }

    private Customer map(ResultSet rs) throws SQLException {
        Customer c = new Customer();
        c.setCustomerSsnId(rs.getString("customer_ssn_id"));
        c.setFirstName(rs.getString("first_name"));
        c.setLastName(rs.getString("last_name"));
        c.setEmail(rs.getString("email"));
        c.setDateOfBirth(rs.getString("date_of_birth"));
        c.setAddress(rs.getString("address"));
        c.setContactNumber(rs.getString("contact_number"));
        c.setAadharNumber(rs.getString("aadhar_number"));
        c.setPanNumber(rs.getString("pan_number"));
        c.setAccountNumber(rs.getString("account_number"));
        c.setAccountType(rs.getString("account_type"));
        c.setAccountBalance(rs.getDouble("account_balance"));
        c.setIfscCode(rs.getString("ifsc_code"));
        c.setGender(rs.getString("gender"));
        c.setMaritalStatus(rs.getString("marital_status"));
        c.setOccupation(rs.getString("occupation"));
        c.setEmployerName(rs.getString("employer_name"));
        c.setEmployerAddress(rs.getString("employer_address"));
        c.setUsername(rs.getString("username"));
        c.setPassword(rs.getString("password"));
        return c;
    }
}
