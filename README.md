# Banking Management System (Java Web)

A complete Banking Management System built as an **Eclipse Dynamic Web
Project** with **Servlet + JSP + SQLite** following the **MVC** architecture.
No Spring, no Hibernate, no Maven.

## Tech Stack

- Java 8+
- Jakarta Servlet 3.x / 4.0 (`javax.servlet`)
- JSP + JSTL 1.2
- SQLite via `sqlite-jdbc` (drop the JAR into `WebContent/WEB-INF/lib/`)
- Bootstrap 5 (CDN)
- Apache Tomcat 9.0

## Project Structure (Eclipse Dynamic Web Project)

```
Banking_Management_System_JAVA_WEB/
├── .project                            # Eclipse project descriptor
├── .classpath                          # Eclipse Java + Web Container classpath
├── .settings/                          # Eclipse facet / compiler settings
│   ├── org.eclipse.jdt.core.prefs
│   ├── org.eclipse.jst.common.project.facet.core.prefs
│   ├── org.eclipse.wst.common.component
│   └── org.eclipse.wst.common.project.facet.core.xml
├── README.md  CHANGELOG.md  .gitignore
├── src/                                # Java sources (compiled to build/classes)
│   ├── model/                          # POJOs + BankAccount hierarchy
│   ├── dao/                            # JDBC DAOs
│   ├── servlet/                        # Controllers
│   └── util/                           # DBUtil + SessionFilter
└── WebContent/                         # Web Application Root
    ├── index.jsp                       # Landing page (redirects by session)
    ├── css/style.css
    ├── jsp/                            # All view templates incl. error pages
    │   ├── header.jsp / footer.jsp
    │   ├── home.jsp
    │   ├── employee_*.jsp / customer_*.jsp / transaction_*.jsp / loan_*.jsp
    │   ├── netbanking_*.jsp / customer_login.jsp / customer_mvc_*.jsp
    │   ├── collections_demo.jsp / fund_transfer.jsp / balance_inquiry.jsp
    │   ├── db_queries.jsp
    │   └── error_404.jsp / error_500.jsp
    └── WEB-INF/
        ├── web.xml                     # Servlet / filter / error-page mappings
        └── lib/                        # <-- drop sqlite-jdbc-<ver>.jar here
                                        #     (and jstl-1.2.jar if your Tomcat
                                        #      doesn't already bundle JSTL)
```

## How to Build & Deploy

### Option A - Import into Eclipse

1. **File -> Import -> Existing Projects into Workspace** -> select this folder.
2. Make sure **Apache Tomcat v9.0** is registered as a Targeted Runtime
   (`Project -> Properties -> Targeted Runtimes`). The `.classpath` already
   references it, so the Servlet/JSP APIs resolve automatically.
3. Drop these JARs into `WebContent/WEB-INF/lib/`:
   - `sqlite-jdbc-3.45.x.jar` (download from
     [https://github.com/xerial/sqlite-jdbc](https://github.com/xerial/sqlite-jdbc))
   - `jstl-1.2.jar` (only if your Tomcat install does not bundle JSTL)
4. Right-click the project -> **Run As -> Run on Server** -> Tomcat 9.

### Option B - Build a WAR by hand (no IDE)

```bash
# 1. Compile the Java sources into WebContent/WEB-INF/classes
mkdir -p WebContent/WEB-INF/classes
javac -d WebContent/WEB-INF/classes \
      -cp "WebContent/WEB-INF/lib/*:$CATALINA_HOME/lib/servlet-api.jar:$CATALINA_HOME/lib/jsp-api.jar" \
      $(find src -name "*.java")

# 2. Bundle into a war (run from inside WebContent/)
cd WebContent
jar -cvf ../BankingManagementSystem.war .
cd ..

# 3. Drop BankingManagementSystem.war into $CATALINA_HOME/webapps/ and start Tomcat
```

Then open `http://localhost:8080/BankingManagementSystem/`.

## Database

- File: `banking.db` (auto-created in Tomcat's working directory on first request).
- Tables `employee`, `customer`, `transactions`, `loan` are created on boot.
- 10 demo employees and 10 demo customers are seeded automatically.

## Default Demo Login

After the first request hits any servlet, log in with any seeded employee:

| Employee ID | Password   |
|-------------|------------|
| `1000001`   | `pass123`  |

(See `DBUtil.seedDemoData()` for the full list.)

## Module Map

| Module | Feature                                    | Endpoints                                            |
|--------|--------------------------------------------|------------------------------------------------------|
| 1      | Employee Registration / Login              | `/empRegister`, `/empLogin`                          |
| 2      | Customer CRUD                              | `/customer?action=add\|list\|edit\|delete`           |
| 3      | Transactions                               | `/transaction?action=add\|search`                    |
| 4      | Loan management                            | `/loan?action=add\|list\|edit\|delete`               |
| 5      | NetBanking login (Servlet + JSP)           | `/netbankingLogin`, `/jsp/netbanking_login_jsp.jsp`  |
| 5      | Customer login                             | `/customerLogin`                                     |
| 6      | Customer Registration MVC                  | `/customerMvc?action=...`                            |
| 7      | Collections, Fund Transfer, Balance        | `/collections`, `/fundTransfer`, `/balanceInquiry`   |
| 8      | DB queries (Clerk +1000, Manager +10%, etc)| `/dbQueries?op=...`                                  |
