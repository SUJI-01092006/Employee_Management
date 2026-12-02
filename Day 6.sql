CREATE DATABASE Normalization;
USE Normalization;

CREATE TABLE Student (
    StudentID INT,
    StudentName VARCHAR(50),
    DeptID INT,
    DeptName VARCHAR(50),
    HOD VARCHAR(50)
);

INSERT INTO Student VALUES
(1, 'Suji', 101, 'CSE', 'Arun'),
(2, 'Priya', 102, 'AIDS', 'Kumar'),
(3, 'Ram', 101, 'CSE', 'Arun'),
(4, 'Abi', 102, 'AIDS', 'Kumar');

SELECT * FROM Student;


-- 3NF

CREATE TABLE Student_3NF (
    StudentID INT PRIMARY KEY,
    StudentName VARCHAR(50),
    DeptID INT
);

CREATE TABLE Department (
    DeptID INT PRIMARY KEY,
    DeptName VARCHAR(50),
    HOD VARCHAR(50)
);

INSERT INTO Student_3NF VALUES
(1, 'Suji', 101),
(2, 'Priya', 102),
(3, 'Ram', 101),
(4, 'Abi', 102);

INSERT INTO Department VALUES
(101, 'CSE', 'Arun'),
(102, 'AIDS', 'Kumar');

SELECT * FROM Student_3NF;
SELECT * FROM Department;


-- BCNF

CREATE TABLE StudentSubject (
    StudentID INT,
    Subject VARCHAR(50),
    Teacher VARCHAR(50),
    PRIMARY KEY (StudentID, Subject)
);

INSERT INTO StudentSubject VALUES
(1, 'Java', 'Arun'),
(2, 'Python', 'Kumar'),
(3, 'Java', 'Arun'),
(4, 'Python', 'Kumar');

SELECT * FROM StudentSubject;

CREATE TABLE SubjectTeacher (
    Subject VARCHAR(50) PRIMARY KEY,
    Teacher VARCHAR(50)
);

CREATE TABLE Student_Subject (
    StudentID INT,
    Subject VARCHAR(50),
    PRIMARY KEY (StudentID, Subject)
);

INSERT INTO SubjectTeacher VALUES
('Java', 'Arun'),
('Python', 'Kumar');

INSERT INTO Student_Subject VALUES
(1, 'Java'),
(2, 'Python'),
(3, 'Java'),
(4, 'Python');

SELECT * FROM SubjectTeacher;
SELECT * FROM Student_Subject;