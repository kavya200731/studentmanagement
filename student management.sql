CREATE DATABASE IF NOT EXISTS student_db;

USE student_db;

CREATE TABLE IF NOT EXISTS students (
    studentId INT PRIMARY KEY,
    studentName VARCHAR(100),
    age INT,
    department VARCHAR(50),
    email VARCHAR(100)
);