# Banking Management System (Java Web)

A complete Banking Management System built with **Servlet + JSP + SQLite** following the **MVC** architecture. No Spring, no Hibernate.

## Tech Stack

- Java 8+
- Jakarta Servlet 3.x (`javax.servlet`)
- JSP + JSTL
- SQLite via `sqlite-jdbc` (bundled in `WEB-INF/lib/`)
- Bootstrap 5 (CDN)
- Apache Tomcat 9.0

## Project Structure

```
Banking_Management_System_JAVA_WEB/
├── pom.xml                              # Optional Maven build (produces .war)
├── README.md
├── lib/                                 # Drop sqlite-jdbc.jar here for IDE classpath
└── src/main/
    ├── java/
    │   ├── model/                       # Plain POJOs
    │   │   ├── Employee.java
    │   │   ├── Customer.java
    │   │   ├── Transaction.java
    │   │   ├── Loan.java
    │   │   ├── BankAccount.java         # Module 7 inheritance
    │   │   ├── SavingsAccount.java
    │   │   └── CheckingAccount.java
    │   ├── dao/                         # JDBC DAOs
    │   │   ├── EmployeeDAO.java
    │   │   ├── CustomerDAO.java
    │   │   ├── TransactionDAO.java
    │   │   └── LoanDAO.java
    │   ├── servlet/                     # Controllers
    │   │   ├── EmployeeRegisterServlet.java
    │   │   ├── EmployeeLoginServlet.java
    │   │   ├── LogoutServlet.java
    │   │   ├── CustomerServlet.java     # Add / Edit / Delete / List
    │   │   ├── TransactionServlet.java  # Add / Search
    │   │   ├── LoanServlet.java         # Manage (CRUD)
    │   │   ├── NetBankingLoginServlet.java
    │   │   ├── CustomerLoginServlet.java
    │   │   ├── CustomerMvcServlet.java  # Account-details CRUD (US004/US005)
    │   │   ├── CollectionsServlet.java  # Module 7 collections demo
    │   │   ├── FundTransferServlet.java
    │   │   ├── BalanceInquiryServlet.java
    │   │   └── DBQueriesServlet.java    # Module 8 PL/SQL-style operations
    │   └── util/
    │       ├── DBUtil.java              # SQLite connection + schema bootstrap + demo data
    │       └── SessionFilter.java       # Session-guard filter
    └── webapp/
        ├── index.jsp                    # Landing page
        ├── css/style.css
        ├── WEB-INF/
        │   ├── web.xml
        │   └── lib/                     # Place sqlite-jdbc-<ver>.jar here at deploy time
        └── jsp/
            ├── header.jsp, footer.jsp
            ├── home.jsp
            ├── employee_register.jsp / employee_register_success.jsp / employee_login.jsp
            ├── customer_add.jsp / customer_list.jsp / customer_edit.jsp / customer_delete.jsp
            ├── transaction_add.jsp / transaction_search.jsp
            ├── loan_manage.jsp
            ├── netbanking_login.jsp / netbanking_login_jsp.jsp / customer_login.jsp
            ├── customer_mvc_list.jsp / customer_mvc_form.jsp
            ├── collections_demo.jsp / fund_transfer.jsp / balance_inquiry.jsp
            ├── db_queries.jsp
            └── error_404.jsp / error_500.jsp
```

## Build & Run

### Option A: Maven (recommended)

```bash
mvn clean package
# -> target/BankingManagementSystem.war
```

Drop the war into `$CATALINA_HOME/webapps/` and start Tomcat 9. Open
`http://localhost:8080/BankingManagementSystem/`.

### Option B: Manual (no Maven)

1. Download `sqlite-jdbc-3.45.x.jar` and place it under
   `src/main/webapp/WEB-INF/lib/`.
2. Compile `.java` files into `WEB-INF/classes/` keeping the package
   structure (`model`, `dao`, `servlet`, `util`).
3. Zip the contents of `src/main/webapp/` into a `.war`.
4. Deploy to Tomcat 9.

## Database

- File: `banking.db` (auto-created in Tomcat's working directory on first request).
- Tables `employee`, `customer`, `transactions`, `loan` are created on boot.
- 10 demo employees and 10 demo customers are seeded automatically.

## Default Demo Login

After first startup, log in with any seeded employee:

| Employee ID | Password   |
|-------------|------------|
| `1000001`   | `pass123`  |

(See `DBUtil.seedDemoData()` for the full list.)

## Module Map

| Module | Feature                                    | Endpoints                                            |
|--------|--------------------------------------------|------------------------------------------------------|
| 1      | Employee Registration / Login              | `/empRegister`, `/empLogin`                          |
| 2      | Customer CRUD                              | `/customer?action=add|list|edit|delete`              |
| 3      | Transactions                               | `/transaction?action=add|search`                     |
| 4      | Loan management                            | `/loan?action=add|list|edit|delete`                  |
| 5      | NetBanking login (Servlet + JSP)           | `/netbankingLogin`, `/jsp/netbanking_login_jsp.jsp`  |
| 5      | Customer login                             | `/customerLogin`                                     |
| 6      | Customer Registration MVC                  | `/customerMvc?action=...`                            |
| 7      | Collections, Fund Transfer, Balance        | `/collections`, `/fundTransfer`, `/balanceInquiry`   |
| 8      | DB queries (Clerk +1000, Manager +10%, etc)| `/dbQueries?op=...`                                  |
