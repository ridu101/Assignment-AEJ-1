CREATE DATABASE IF NOT EXISTS student_result_db;

USE student_result_db;

CREATE TABLE students (
    id INT PRIMARY KEY,
    name VARCHAR(100),
    sub1 INT,
    sub2 INT,
    sub3 INT,
    total INT,
    grade VARCHAR(5)
);

INSERT INTO students VALUES
(101, 'Rahim', 85, 90, 88, 263, 'A+'),
(102, 'Karim', 70, 75, 80, 225, 'A'),
(103, 'Sakib', 50, 45, 60, 155, 'B'),
(104, 'Nayeem', 92, 89, 95, 276, 'A+'),
(105, 'Hasan', 65, 70, 68, 203, 'A-'),
(106, 'Rafi', 40, 42, 45, 127, 'C'),
(107, 'Jahid', 78, 74, 72, 224, 'A'),
(108, 'Mim', 88, 84, 90, 262, 'A+'),
(109, 'Tanvir', 55, 58, 60, 173, 'B'),
(110, 'Sumaiya', 95, 96, 94, 285, 'A+');

SELECT * FROM students;