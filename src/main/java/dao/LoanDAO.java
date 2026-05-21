package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import model.Loan;
import util.DBUtil;

public class LoanDAO {

    public int insert(Loan l) throws SQLException {
        String sql = "INSERT INTO loan(customer_ssn_id,loan_amount,length_of_loan_duration,loan_type) " +
                "VALUES(?,?,?,?)";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, l.getCustomerSsnId());
            ps.setDouble(2, l.getLoanAmount());
            ps.setInt(3, l.getLengthOfLoanDuration());
            ps.setString(4, l.getLoanType());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    int id = keys.getInt(1);
                    l.setLoanId(id);
                    return id;
                }
            }
        }
        return -1;
    }

    /** Update loan_amount, duration, and loan_type. SSN and ID never change. */
    public boolean update(Loan l) throws SQLException {
        String sql = "UPDATE loan SET loan_amount=?, length_of_loan_duration=?, loan_type=? " +
                "WHERE loan_id=?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setDouble(1, l.getLoanAmount());
            ps.setInt(2, l.getLengthOfLoanDuration());
            ps.setString(3, l.getLoanType());
            ps.setInt(4, l.getLoanId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int loanId) throws SQLException {
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM loan WHERE loan_id=?")) {
            ps.setInt(1, loanId);
            return ps.executeUpdate() > 0;
        }
    }

    public Loan findById(int loanId) throws SQLException {
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM loan WHERE loan_id=?")) {
            ps.setInt(1, loanId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        }
        return null;
    }

    public List<Loan> findAll() throws SQLException {
        List<Loan> out = new ArrayList<>();
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM loan ORDER BY loan_id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) out.add(map(rs));
        }
        return out;
    }

    public List<Loan> findBySsn(String ssn) throws SQLException {
        List<Loan> out = new ArrayList<>();
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "SELECT * FROM loan WHERE customer_ssn_id=? ORDER BY loan_id")) {
            ps.setString(1, ssn);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) out.add(map(rs));
            }
        }
        return out;
    }

    private Loan map(ResultSet rs) throws SQLException {
        Loan l = new Loan();
        l.setLoanId(rs.getInt("loan_id"));
        l.setCustomerSsnId(rs.getString("customer_ssn_id"));
        l.setLoanAmount(rs.getDouble("loan_amount"));
        l.setLengthOfLoanDuration(rs.getInt("length_of_loan_duration"));
        l.setLoanType(rs.getString("loan_type"));
        return l;
    }
}
