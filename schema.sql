CREATE DATABASE online_exam; USE online_exam;
CREATE TABLE users(id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(80) NOT NULL, email VARCHAR(120) NOT NULL UNIQUE,
 password VARCHAR(100) NOT NULL, role ENUM('admin','student') NOT NULL DEFAULT 'student');
CREATE TABLE questions(id INT AUTO_INCREMENT PRIMARY KEY, text VARCHAR(500) NOT NULL, a VARCHAR(200) NOT NULL,
 b VARCHAR(200) NOT NULL, c VARCHAR(200) NOT NULL, d VARCHAR(200) NOT NULL, answer CHAR(1) NOT NULL);
CREATE TABLE results(id INT AUTO_INCREMENT PRIMARY KEY, user_id INT NOT NULL, score INT NOT NULL, total INT NOT NULL,
 taken_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, FOREIGN KEY(user_id) REFERENCES users(id));
INSERT INTO users(name,email,password,role) VALUES('Admin','admin@exam.com','1cbfcb1c5c915d5642d84c0c502d2399:5e19027dafc9413c4a3cfb6469ba12b1743c40ab075a8d6b5f462f6496246926','admin');
INSERT INTO questions(text,a,b,c,d,answer) VALUES
('Which method handles a GET request in a servlet?','doPost','doGet','init','destroy','B'),
('Which object stores data for one user across requests?','request','response','HttpSession','ServletConfig','C'),
('Which JDBC interface prevents SQL injection when parameters are used?','Statement','PreparedStatement','ResultSet','Driver','B'),
('In MVC, what is the usual role of a JSP?','Model','Controller','View','Database','C');
