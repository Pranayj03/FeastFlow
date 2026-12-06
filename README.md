<<<<<<< HEAD
# FeastFlow — Food Ordering & Delivery

A JSP/Servlet + MySQL restaurant ordering application for Apache Tomcat 9 (Java 11+).

## Features
- Customer registration/login, menu search/category filtering, cart, checkout and order history.
- Admin dashboard, menu CRUD, image uploads, order management and status updates.
- Photo analysis endpoint: if `GEMINI_API_KEY` is configured, uploaded food images are sent to Gemini Vision for suggested name/category/description. Admin must review and confirm; AI never silently changes prices.
- Without an API key, the upload still works and admin can enter details manually.

## Setup
1. Install JDK 11+, Maven, MySQL 8 and Tomcat 9.
2. Run `database/schema.sql` in MySQL Workbench.
3. Update `src/main/java/com/feastflow/util/DB.java` with your MySQL username/password, or set `DB_URL`, `DB_USER`, `DB_PASSWORD` environment variables.
4. Optional photo analysis: set environment variable `GEMINI_API_KEY` to a Gemini API key.
5. In project folder run `mvn clean package`.
6. Copy `target/FeastFlow.war` to Tomcat `webapps`, start Tomcat and open `http://localhost:8080/FeastFlow/`.
7. Default admin: `admin@feastflow.local` / `Admin@123` (change immediately after first login).

## Important notes
- Configure Tomcat's upload directory permissions. Uploaded files are stored under `uploads/` in the deployed application; for production, use a persistent external directory and serve uploads safely.
- Configure HTTPS, secure cookies, CSRF protection, rate limiting, email/SMS integrations and a payment gateway before public deployment.
- The sample checkout records Cash on Delivery orders. It does not collect card details or process payments.
- The Gemini API call is optional and requires network access from the Java server. AI output is only a suggestion and must be checked by an admin.
=======
# FeastFlow
FeastFlow is a web-based food ordering application 
>>>>>>> 855d11ded2dca476ca828aed9a0f3a5ce9988b88
