# Credix Bank — ATM Web Simulation

A full-stack ATM machine web simulation built with HTML, CSS, JavaScript, Java Servlets, and MySQL. It simulates core ATM banking workflows including user authentication, account dashboard access, balance inquiries, deposits, withdrawals, and PIN/account settings.

## Tech Stack

* **Frontend:** HTML5, CSS3, Vanilla JavaScript
* **Backend:** Java (JDK 17+), Java Servlets (`javax.servlet`), JDBC
* **Database:** MySQL (`mysql-connector-j-9.6.0.jar`)
* **Web Server:** Apache Tomcat 9

## Project Structure

```text
ATMProject/
├── database/
│   └── schema.sql              # MySQL database schema (and optional test data)
├── WEB-INF/
│   ├── classes/                # Compiled .class files (generated locally, gitignored)
│   ├── lib/
│   │   └── mysql-connector-j-9.6.0.jar
│   └── web.xml                 # Servlet configuration
├── ATMServlet.java             # Core ATM request handler
├── DBConnection.java           # MySQL JDBC connection utility
├── index.html                  # Entry / login page
├── welcome.html                # Welcome screen
├── dashboard.html              # Main ATM dashboard
├── account.html                # Account details page
├── set.html                    # PIN / settings page
├── loading.html                # Transition screen
├── atm.js                      # Frontend logic and servlet requests
├── style.css / primary.css / welcome.css
├── Dockerfile                  # Container setup for cloud deployment
├── .gitignore
└── README.md
```

## Prerequisites

* **Java Development Kit (JDK):** JDK 11 or JDK 17+
* **Web Server:** Apache Tomcat 9
* **Database:** MySQL Server (standalone or via XAMPP)

## Database Setup & Import Instructions

1. Start your local MySQL server (via **XAMPP Control Panel** or **MySQL Services**).
2. Create a new database (for example, `atm_db`):
   ```sql
   CREATE DATABASE atm_db;
   ```
3. Import the schema using **either** method below:
   * **MySQL Workbench:** Go to **Server → Data Import → Import from Self-Contained File**, select `database/schema.sql`, set **Default Target Schema** to `atm_db`, and click **Start Import**.
   * **phpMyAdmin (XAMPP):** Open `http://localhost/phpmyadmin`, select `atm_db`, open the **Import** tab, choose `database/schema.sql`, and click **Import**.
   * **Command Line:**
     ```bash
     mysql -u root -p atm_db < database/schema.sql
     ```

## Local Setup & Running the Project

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/YOUR_USERNAME/ATMProject.git](https://github.com/YOUR_USERNAME/ATMProject.git)
   cd ATMProject
   ```

2. **Configure database credentials:**
   By default, `DBConnection.java` connects to `jdbc:mysql://localhost:3306/atm_db` with user `root` and an empty password. Update the default values in `DBConnection.java` or set the `DB_URL`, `DB_USER`, and `DB_PASS` environment variables to match your local MySQL setup.

3. **Compile the Java Servlets:**
   Create the `WEB-INF/classes` directory and compile the `.java` files against Tomcat's `servlet-api.jar` and the MySQL driver:

   * **Windows (Command Prompt):**
     ```cmd
     mkdir WEB-INF\classes
     javac -cp "C:\path\to\apache-tomcat-9\lib\servlet-api.jar;WEB-INF\lib\*" -d WEB-INF\classes ATMServlet.java DBConnection.java
     ```
   * **macOS / Linux:**
     ```bash
     mkdir -p WEB-INF/classes
     javac -cp "/path/to/apache-tomcat-9/lib/servlet-api.jar:WEB-INF/lib/*" -d WEB-INF/classes ATMServlet.java DBConnection.java
     ```

4. **Deploy to Apache Tomcat 9:**
   * Copy the `ATMProject` folder into `<TOMCAT_HOME>/webapps/`.
   * Start Tomcat (`startup.bat` on Windows or `./startup.sh` on macOS/Linux).
   * Open your browser and visit:
     ```text
     http://localhost:8080/ATMProject/
     ```

## Cloud Deployment (Docker)

This repository includes a `Dockerfile` configured for Apache Tomcat 9. To deploy on a platform like Render:
1. Provision a cloud MySQL database (e.g., Aiven or TiDB Cloud) and import `database/schema.sql`.
2. Create a new **Web Service** linked to this GitHub repo using the **Docker** runtime.
3. Add `DB_URL`, `DB_USER`, and `DB_PASS` under **Environment Variables** and deploy.