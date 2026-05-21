package util;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Centralised JDBC bootstrap for SQLite.
 *
 * Creates the database file (banking.db) in the JVM working directory the
 * first time {@link #getConnection()} is called, runs the schema migration,
 * and seeds 10 demo employees / 10 demo customers if the tables are empty.
 *
 * Usage:
 *     try (Connection c = DBUtil.getConnection()) { ... }
 */
public final class DBUtil {

    private static final String DB_FILE = "banking.db";
    private static final String JDBC_URL = "jdbc:sqlite:" + DB_FILE;
    private static volatile boolean initialised = false;

    private DBUtil() { }

    public static Connection getConnection() throws SQLException {
        ensureInit();
        return DriverManager.getConnection(JDBC_URL);
    }

    private static synchronized void ensureInit() throws SQLException {
        if (initialised) return;
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            throw new SQLException("sqlite-jdbc driver not found on classpath", e);
        }
        try (Connection c = DriverManager.getConnection(JDBC_URL);
             Statement s = c.createStatement()) {

            s.execute("PRAGMA foreign_keys = ON");

            // ---------- Employee ----------
            s.execute("CREATE TABLE IF NOT EXISTS employee (" +
                    "employee_id     INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "first_name      TEXT," +
                    "last_name       TEXT," +
                    "email           TEXT," +
                    "contact_number  TEXT," +
                    "designation     TEXT," +
                    "salary          REAL," +
                    "password        TEXT," +
                    "confirm_password TEXT)");

            // Seed AUTOINCREMENT sequence so IDs start at 7-digit 1000001.
            s.execute("CREATE TABLE IF NOT EXISTS sqlite_sequence " +
                    "(name TEXT, seq INTEGER)");
            try (ResultSet rs = s.executeQuery(
                    "SELECT seq FROM sqlite_sequence WHERE name='employee'")) {
                if (!rs.next()) {
                    s.executeUpdate("INSERT INTO sqlite_sequence(name,seq) " +
                            "VALUES('employee',1000000)");
                }
            }

            // ---------- Customer ----------
            s.execute("CREATE TABLE IF NOT EXISTS customer (" +
                    "customer_ssn_id  TEXT PRIMARY KEY," +
                    "first_name       TEXT," +
                    "last_name        TEXT," +
                    "email            TEXT," +
                    "date_of_birth    TEXT," +
                    "address          TEXT," +
                    "contact_number   TEXT," +
                    "aadhar_number    TEXT," +
                    "pan_number       TEXT," +
                    "account_number   TEXT," +
                    "account_type     TEXT," +
                    "account_balance  REAL," +
                    "ifsc_code        TEXT," +
                    "gender           TEXT," +
                    "marital_status   TEXT," +
                    "occupation       TEXT," +
                    "employer_name    TEXT," +
                    "employer_address TEXT," +
                    "username         TEXT," +
                    "password         TEXT)");

            // ---------- Transaction ----------
            s.execute("CREATE TABLE IF NOT EXISTS transactions (" +
                    "transaction_id        INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "customer_ssn_id       TEXT," +
                    "customer_name         TEXT," +
                    "account_number        TEXT," +
                    "ifsc_code             TEXT," +
                    "account_balance       REAL," +
                    "aadhar_card_no        TEXT," +
                    "pan_card_no           TEXT," +
                    "date                  TEXT," +
                    "contact_number        TEXT," +
                    "mode_of_transaction   TEXT," +
                    "amount_of_transaction REAL," +
                    "credit_debit          TEXT," +
                    "FOREIGN KEY(customer_ssn_id) REFERENCES customer(customer_ssn_id))");

            // ---------- Loan ----------
            s.execute("CREATE TABLE IF NOT EXISTS loan (" +
                    "loan_id                  INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "customer_ssn_id          TEXT," +
                    "loan_amount              REAL," +
                    "length_of_loan_duration  INTEGER," +
                    "loan_type                TEXT," +
                    "FOREIGN KEY(customer_ssn_id) REFERENCES customer(customer_ssn_id))");

            seedDemoData(c);
        }
        File f = new File(DB_FILE);
        System.out.println("[DBUtil] SQLite DB ready at " + f.getAbsolutePath());
        initialised = true;
    }

    /** Inserts demo rows if the corresponding table is empty. */
    private static void seedDemoData(Connection c) throws SQLException {
        // employees
        try (Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT COUNT(*) FROM employee")) {
            rs.next();
            if (rs.getInt(1) == 0) {
                String sql = "INSERT INTO employee(first_name,last_name,email," +
                        "contact_number,designation,salary,password,confirm_password) " +
                        "VALUES(?,?,?,?,?,?,?,?)";
                Object[][] data = {
                        {"Amit",  "Sharma",  "amit@bank.com",   "9000000001", "Clerk",      25000.0, "pass123"},
                        {"Sunita","Verma",   "sunita@bank.com", "9000000002", "Manager",    65000.0, "pass123"},
                        {"Rahul", "Mehta",   "rahul@bank.com",  "9000000003", "Accountant", 45000.0, "pass123"},
                        {"Pooja", "Iyer",    "pooja@bank.com",  "9000000004", "Clerk",      27000.0, "pass123"},
                        {"Vikas", "Khanna",  "vikas@bank.com",  "9000000005", "Manager",    70000.0, "pass123"},
                        {"Meera", "Nair",    "meera@bank.com",  "9000000006", "Accountant", 48000.0, "pass123"},
                        {"Arjun", "Singh",   "arjun@bank.com",  "9000000007", "Clerk",      26000.0, "pass123"},
                        {"Neha",  "Gupta",   "neha@bank.com",   "9000000008", "Manager",    72000.0, "pass123"},
                        {"Kabir", "Joshi",   "kabir@bank.com",  "9000000009", "Accountant", 50000.0, "pass123"},
                        {"Riya",  "Kapoor",  "riya@bank.com",   "9000000010", "Clerk",      28000.0, "pass123"}
                };
                try (PreparedStatement ps = c.prepareStatement(sql)) {
                    for (Object[] row : data) {
                        ps.setString(1, (String) row[0]);
                        ps.setString(2, (String) row[1]);
                        ps.setString(3, (String) row[2]);
                        ps.setString(4, (String) row[3]);
                        ps.setString(5, (String) row[4]);
                        ps.setDouble(6, (Double) row[5]);
                        ps.setString(7, (String) row[6]);
                        ps.setString(8, (String) row[6]); // confirm_password
                        ps.addBatch();
                    }
                    ps.executeBatch();
                }
            }
        }

        // customers
        try (Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT COUNT(*) FROM customer")) {
            rs.next();
            if (rs.getInt(1) == 0) {
                String sql = "INSERT INTO customer(customer_ssn_id,first_name,last_name," +
                        "email,date_of_birth,address,contact_number,aadhar_number," +
                        "pan_number,account_number,account_type,account_balance," +
                        "ifsc_code,gender,marital_status,occupation,employer_name," +
                        "employer_address,username,password) " +
                        "VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
                Object[][] d = {
                        {"180607","Rahul","Varma","rahul.v@mail.com","1995-04-12","Pune","9876500001",
                                "111122223333","ABCDE1234F","ACC1001","Savings",30000.0,"BANK0001","M","Single","Engineer","Infosys","Hinjewadi","rahulv","pass"},
                        {"180608","Sita","Raman","sita@mail.com","1990-07-19","Chennai","9876500002",
                                "222233334444","BCDEF2345G","ACC1002","Joint",50000.0,"BANK0002","F","Married","Doctor","Apollo","Anna Nagar","sitar","pass"},
                        {"190607","Sheetal","Patil","sheetal@mail.com","1988-02-22","Mumbai","9876500003",
                                "333344445555","CDEFG3456H","ACC1003","Current",40000.0,"BANK0003","F","Married","Architect","DesignCo","Andheri","sheetalp","pass"},
                        {"190617","Pooja","Patil","pooja.p@mail.com","1992-11-30","Mumbai","9876500004",
                                "444455556666","DEFGH4567I","ACC1004","Salary",70000.0,"BANK0004","F","Single","Analyst","TCS","BKC","poojap","pass"},
                        {"200607","Rahul","Sharma","rahul.s@mail.com","1985-08-08","Delhi","9876500005",
                                "555566667777","EFGHI5678J","ACC1005","Savings",20000.0,"BANK0005","M","Married","Teacher","DPS","Saket","rahuls","pass"},
                        {"210617","Pooja","Srikari","pooja.sr@mail.com","1996-03-15","Bangalore","9876500006",
                                "666677778888","FGHIJ6789K","ACC1006","Salary",25000.0,"BANK0006","F","Single","Developer","Wipro","ITPL","poojasr","pass"},
                        {"210607","Pooja","Rewa","pooja.r@mail.com","1993-09-09","Hyderabad","9876500007",
                                "777788889999","GHIJK7890L","ACC1007","Joint",35000.0,"BANK0007","F","Married","Manager","Deloitte","Hitec","poojar","pass"},
                        {"210527","Dan","Stewart","dan@mail.com","1980-01-25","Goa","9876500008",
                                "888899990000","HIJKL8901M","ACC1008","Current",35000.0,"BANK0008","M","Married","Hotelier","Taj","Panaji","dans","pass"},
                        {"280707","Sia","R","sia@mail.com","2000-06-06","Kolkata","9876500009",
                                "999900001111","IJKLM9012N","ACC1009","Savings",30000.0,"BANK0009","F","Single","Student","IIM","Joka","siar","pass"},
                        {"220888","Sonali","G","sonali@mail.com","1994-12-12","Jaipur","9876500010",
                                "000011112222","JKLMN0123O","ACC1010","Savings",15000.0,"BANK0010","F","Married","Designer","Sabyasachi","Jaipur","sonalig","pass"}
                };
                try (PreparedStatement ps = c.prepareStatement(sql)) {
                    for (Object[] r : d) {
                        for (int i = 0; i < r.length; i++) {
                            if (r[i] instanceof Double)
                                ps.setDouble(i + 1, (Double) r[i]);
                            else
                                ps.setString(i + 1, (String) r[i]);
                        }
                        ps.addBatch();
                    }
                    ps.executeBatch();
                }
            }
        }
    }

    public static void close(AutoCloseable... cs) {
        for (AutoCloseable a : cs) {
            if (a != null) try { a.close(); } catch (Exception ignored) { }
        }
    }
}
