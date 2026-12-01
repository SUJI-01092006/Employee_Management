
CREATE DATABASE College;
USE College;

CREATE TABLE Students (
    id INT PRIMARY KEY,
    name VARCHAR(50),
    dept_id INT
);

INSERT INTO Students VALUES
(1, 'Suji', 101),
(2, 'Arun', 102),
(3, 'Priya', 103),
(4, 'Kavi', 104);

CREATE TABLE Department (
    dept_id INT PRIMARY KEY,
    dept_name VARCHAR(50)
);

INSERT INTO Department VALUES
(101, 'CSE'),
(102, 'AIDS'),
(103, 'ECE'),
(105, 'IT');

CREATE TABLE Marks (
    mark_id INT PRIMARY KEY,
    student_id INT,
    marks INT
);

INSERT INTO Marks VALUES
(1, 1, 90),
(2, 2, 85),
(3, 3, 95),
(4, 4, 75);

CREATE TABLE Coursess (
    course_id INT PRIMARY KEY,
    student_id INT,
    course_name VARCHAR(50)
);

INSERT INTO Coursess VALUES
(1, 1, 'Java'),
(2, 2, 'Python'),
(3, 3, 'SQL'),
(4, 5, 'React');

#Inner Join 
SELECT *
FROM Students
INNER JOIN Department
ON Students.dept_id = Department.dept_id;

#Left Joint
SELECT *
FROM Students
LEFT JOIN Department
ON Students.dept_id = Department.dept_id;

#Right Join
SELECT *
FROM Students
RIGHT JOIN Department
ON Students.dept_id = Department.dept_id;

SELECT *
FROM Students
LEFT JOIN Department
ON Students.dept_id = Department.dept_id
UNION
SELECT *
FROM Students
RIGHT JOIN Department
ON Students.dept_id = Department.dept_id;

SELECT Students.name, Department.dept_name,
       Marks.marks, Coursess.course_name
FROM Students
INNER JOIN Department
ON Students.dept_id = Department.dept_id
INNER JOIN Marks
ON Students.id = Marks.student_id
INNER JOIN Coursess
ON Students.id = Coursess.student_id;

SELECT Students.name, Department.dept_name,
       Marks.marks, Courses.course_name
FROM Students
LEFT JOIN Department
ON Students.dept_id = Department.dept_id
LEFT JOIN Marks
ON Students.id = Marks.student_id
LEFT JOIN Courses
ON Students.id = Courses.student_id;

SELECT Students.name, Department.dept_name,
       Marks.marks, Courses.course_name
FROM Students
LEFT JOIN Department
ON Students.dept_id = Department.dept_id
LEFT JOIN Marks
ON Students.id = Marks.student_id
LEFT JOIN Courses
ON Students.id = Courses.student_id
UNION
SELECT Students.name, Department.dept_name,
       Marks.marks, Courses.course_name
FROM Students
RIGHT JOIN Department
ON Students.dept_id = Department.dept_id
RIGHT JOIN Marks
ON Students.id = Marks.student_id
RIGHT JOIN Courses
ON Students.id = Courses.student_id;
