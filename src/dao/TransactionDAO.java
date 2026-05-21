package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import model.Transaction;
import util.DBUtil;

public class TransactionDAO {

    private static final String INSERT_SQL =
            "INSERT INTO transactions(customer_ssn_id,customer_name,account_number,ifsc_code," +
                    "account_balance,aadhar_card_no,pan_card_no,date,contact_number," +
                    "mode_of_transaction,amount_of_transaction,credit_debit) " +
                    "VALUES(?,?,?,?,?,?,?,?,?,?,?,?)";

    public int insert(Transaction t) throws SQLException {
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(INSERT_SQL, Statement.RETURN_GENERATED_KEYS)) {
            int i = 1;
            ps.setString(i++, t.getCustomerSsnId());
            ps.setString(i++, t.getCustomerName());
            ps.setString(i++, t.getAccountNumber());
            ps.setString(i++, t.getIfscCode());
            ps.setDouble(i++, t.getAccountBalance());
            ps.setString(i++, t.getAadharCardNo());
            ps.setString(i++, t.getPanCardNo());
            ps.setString(i++, t.getDate());
            ps.setString(i++, t.getContactNumber());
            ps.setString(i++, t.getModeOfTransaction());
            ps.setDouble(i++, t.getAmountOfTransaction());
            ps.setString(i,   t.getCreditDebit());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    int id = keys.getInt(1);
                    t.setTransactionId(id);
                    return id;
                }
            }
        }
        return -1;
    }

    public List<Transaction> findAll() throws SQLException {
        List<Transaction> out = new ArrayList<>();
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "SELECT * FROM transactions ORDER BY transaction_id DESC");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) out.add(map(rs));
        }
        return out;
    }

    public List<Transaction> findBySsn(String ssn) throws SQLException {
        List<Transaction> out = new ArrayList<>();
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "SELECT * FROM transactions WHERE customer_ssn_id=? ORDER BY transaction_id DESC")) {
            ps.setString(1, ssn);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) out.add(map(rs));
            }
        }
        return out;
    }

    public List<Transaction> findByAccountNumber(String acc) throws SQLException {
        List<Transaction> out = new ArrayList<>();
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "SELECT * FROM transactions WHERE account_number=? ORDER BY transaction_id DESC")) {
            ps.setString(1, acc);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) out.add(map(rs));
            }
        }
        return out;
    }

    private Transaction map(ResultSet rs) throws SQLException {
        Transaction t = new Transaction();
        t.setTransactionId(rs.getInt("transaction_id"));
        t.setCustomerSsnId(rs.getString("customer_ssn_id"));
        t.setCustomerName(rs.getString("customer_name"));
        t.setAccountNumber(rs.getString("account_number"));
        t.setIfscCode(rs.getString("ifsc_code"));
        t.setAccountBalance(rs.getDouble("account_balance"));
        t.setAadharCardNo(rs.getString("aadhar_card_no"));
        t.setPanCardNo(rs.getString("pan_card_no"));
        t.setDate(rs.getString("date"));
        t.setContactNumber(rs.getString("contact_number"));
        t.setModeOfTransaction(rs.getString("mode_of_transaction"));
        t.setAmountOfTransaction(rs.getDouble("amount_of_transaction"));
        t.setCreditDebit(rs.getString("credit_debit"));
        return t;
    }
}
