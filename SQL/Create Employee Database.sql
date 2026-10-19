-- NOTE: It is NOT permitted to change the SQL Script

DROP DATABASE IF EXISTS javaEmployeeDB;
CREATE DATABASE javaEmployeeDB;
USE javaEmployeeDB;

CREATE USER IF NOT EXISTS JavaApp IDENTIFIED BY 'JavaApp';
GRANT ALL ON javaEmployeeDB.* TO JavaApp;

-- ******************************************************

DROP TABLE IF EXISTS Department;
CREATE TABLE Department (
	Department_id INT NOT NULL,
	Department_name VARCHAR(40) NOT NULL,
	PRIMARY KEY (Department_id),
	UNIQUE KEY (Department_name)
);

INSERT INTO Department VALUES
   (1,'Finance'),
   (2,'Marketing'),
   (3,'Human Resources'),
   (4,'Production'),
   (5,'Development'),
   (6,'Quality Management'),
   (7,'Sales'),
   (8,'Research'),
   (9,'Customer Service');

-- ******************************************************

DROP TABLE IF EXISTS Employee;
CREATE TABLE Employee (
	Employee_id int NOT NULL AUTO_INCREMENT,
	Employee_name VARCHAR(64) NOT NULL,		-- emp name does NOT need to be unique
	Employee_code VARCHAR(10) NOT NULL,		-- emp code DOES need to be unique
	Department_id int NOT NULL,
	PRIMARY KEY (Employee_id),
	UNIQUE KEY (Employee_code),
	FOREIGN KEY (Department_id)  REFERENCES Department (Department_id)
);

INSERT INTO Employee (Employee_name, Employee_code, Department_id) 
	VALUES 
	('Ella Fitzgerald', '010', 1),
	('Duke Ellington', '007', 1),
	('Sarah Vaughan', '013', 1),
	('Art Blakey', '014', 2),
	('Billie Holiday', '011', 2),
	('Charlie Parker', '008', 2),
	('Thelonious Monk', '009', 3),
	('Chet Baker', '012', 3),
	('Sonny Rollins', '018', 3),
	('Dizzy Gillespie', '015', 4),
	('Miles Davis', '005', 4),
	('Wes Montgomery', '017', 5),
	('John Coltrane', '006', 5),
    ('Louis Armstrong', '004', 6),
	('Nina Simone', '016', 7);

-- ******************************************************

DROP TABLE IF EXISTS PayCategory;
CREATE TABLE PayCategory (
	PayCategory_id int NOT NULL,
	PayCategory_name VARCHAR(30) NOT NULL,
	PRIMARY KEY (PayCategory_id),
	UNIQUE KEY (PayCategory_name)
);

INSERT INTO PayCategory (PayCategory_id, PayCategory_name)
	VALUES
    (1, 'Hourly'),
    (2, 'Salary');

-- ******************************************************

DROP TABLE IF EXISTS Payroll;
CREATE TABLE Payroll (
	Payroll_id int NOT NULL AUTO_INCREMENT,
	Employee_id int NOT NULL,
	PayCategory_id INT NOT NULL,
	Hourly_Rate DOUBLE NULL,
	Annual_Salary DOUBLE NULL,
	PRIMARY KEY (Payroll_id),
	FOREIGN KEY (Employee_id) REFERENCES Employee (Employee_id),
	FOREIGN KEY (PayCategory_id) REFERENCES PayCategory (PayCategory_id)
	);

INSERT INTO Payroll (Employee_id, PayCategory_id, Hourly_Rate, Annual_Salary)
VALUES
    (1, 2, 0, 45000),
    (2, 2, 0, 41000),
    (3, 1, 19.95, 0),
    
    (4, 2, 0, 45000),
    (5, 1, 19.95, 0),
    (6, 1, 19.95, 0),
    
    (7, 2, 0, 45000),
    (8, 1, 19.95, 0),
    (9, 1, 19.95, 0),
    
    (10, 2, 0, 45000),
    (11, 2, 0, 45000),
    
    (12, 2, 0, 45000),
    (13, 1, 19.95, 0),
    
    (14, 2, 0, 45000),
    (15, 1, 19.95, 0);

-- ******************************************************

-- SELECT * FROM Employee;
-- SELECT * FROM Payroll;