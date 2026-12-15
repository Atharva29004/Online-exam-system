# Online Examination System
Needs JDK 17+, Maven, MySQL 8 and Tomcat 10.1 (not Tomcat 9, which uses javax).

1. Load the database: `mysql -u root -p < schema.sql`
2. Set DB_USER / DB_PASSWORD (defaults: root / root).
3. Build: `mvn package`
4. Copy `target/online-exam.war` to Tomcat's `webapps` folder and start Tomcat.
5. Open http://localhost:8080/online-exam/

Admin login: admin@exam.com / admin123

## MVC layout
- Model: `model/` and `dao/` (JDBC)
- View: `WEB-INF/views/` (JSP, JSTL, Bootstrap)
- Controller: servlets in `web/`
