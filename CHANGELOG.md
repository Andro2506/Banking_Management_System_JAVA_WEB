# Changelog

## 1.0.0 - Initial Release

### Added

- **Module 1** Employee registration and login (`/empRegister`, `/empLogin`).
  7-digit auto-generated employee ID, password / confirm-password validation,
  green success acknowledgement screen and post-login JS popup.
- **Module 2** Customer CRUD (`/customer?action=...`). Address, phone, email
  are the only editable fields; SSN and account number are immutable.
- **Module 3** Transactions (`/transaction?action=...`). Add and search by
  SSN or account number. Insufficient-funds protection on Debits, automatic
  customer-balance update after each transaction.
- **Module 4** Loan management (`/loan?action=...`). View-before-update and
  view-before-delete flows. Customer SSN cannot be changed during edit.
- **Module 5** NetBanking login implemented twice - once as a Servlet
  (`/netbankingLogin`) and once as a JSP (`/jsp/netbanking_login_jsp.jsp`).
  Customer-side login (`/customerLogin`) validates against the customer table.
- **Module 6** Customer-Registration MVC CRUD (`/customerMvc?action=...`).
  Account#, Holder, Gender, DOB, City/State, Type, Balance. Session-guarded.
- **Module 7** Java Collections demo (`/collections`), Fund Transfer
  (`/fundTransfer`), Balance Inquiry (`/balanceInquiry`).
  - In-memory `LinkedHashMap` registry in `ServletContext`.
  - Inheritance: abstract `BankAccount` -> `SavingsAccount`, `CheckingAccount`.
  - Custom `InsufficientFundsException`.
  - Fund transfer commits both balance updates inside a single JDBC
    transaction.
- **Module 8** DB-side operations (`/dbQueries?op=...`):
  - +Rs.1000 to all Clerks (US002).
  - +10% to all Managers (US003).
  - Customer search by SSN (US002 customer DB).
  - Balance >= 30,000 filter, Joint total, IN-list account search,
    average ex-Joint (file-style queries).
  - Per-customer transaction history with the latest balance (US005/US006).

### Infrastructure

- `DBUtil` - lazy SQLite bootstrap. Creates `employee`, `customer`,
  `transactions`, `loan` tables (`CREATE IF NOT EXISTS`), seeds 10 demo
  employees + 10 demo customers (matches the file-test data) the first time
  any servlet asks for a connection. The `employee_id` AUTOINCREMENT
  sequence is pre-seeded at `1000000` so the first generated ID is
  `1000001` (7-digit per spec).
- `SessionFilter` - blocks every post-login URL when no `employee` is bound
  to the session and redirects to the login screen.
- Bootstrap 5 (CDN) is wired through a shared `header.jsp` / `footer.jsp`
  pair; `style.css` is the small custom layer on top.
- Custom 404 / 500 error pages (`error_404.jsp`, `error_500.jsp`) wired in
  `web.xml`.

### Build

- `pom.xml` produces `BankingManagementSystem.war` for Tomcat 9. Without
  Maven, drop `sqlite-jdbc-3.45.x.jar` into `WEB-INF/lib/` and build the war
  manually.
