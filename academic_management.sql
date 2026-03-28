-- Create the database
CREATE DATABASE academic_management;
USE academic_management;

-- Create User table
CREATE TABLE User (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role ENUM('student', 'instructor', 'admin')
    );

-- Create Department table
CREATE TABLE Department (
    department_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) UNIQUE
);

-- Create Course table
CREATE TABLE Course (
    course_id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100),
    instructor_id INT,
    department_id INT,
    FOREIGN KEY (instructor_id) REFERENCES User(user_id),
    FOREIGN KEY (department_id) REFERENCES Department(department_id)
);

-- Create Registration table
CREATE TABLE Registration (
    registration_id INT AUTO_INCREMENT PRIMARY KEY,
    course_id INT,
    student_id INT,
    FOREIGN KEY (course_id) REFERENCES Course(course_id),
    FOREIGN KEY (student_id) REFERENCES User(user_id)
);

-- Create Grade table
CREATE TABLE Grade (
    grade_id INT AUTO_INCREMENT PRIMARY KEY,
    registration_id INT,
    score INT,
    letter VARCHAR(2),
    FOREIGN KEY (registration_id) REFERENCES Registration(registration_id)
);

-- Create Assignments Table
CREATE TABLE Assignment (
    assignment_id INT AUTO_INCREMENT PRIMARY KEY,
    course_id INT,
    title VARCHAR(100),
    description TEXT,
    due_date DATE,
    FOREIGN KEY (course_id) REFERENCES Course(course_id)
);

-- Create Submissions Table
CREATE TABLE Submission (
    submission_id INT AUTO_INCREMENT PRIMARY KEY,
    assignment_id INT,
    student_id INT,
    submission_date DATE,
    grade_id INT,
    FOREIGN KEY (assignment_id) REFERENCES Assignment(assignment_id),
    FOREIGN KEY (student_id) REFERENCES User(user_id),
    FOREIGN KEY (grade_id) REFERENCES Grade(grade_id)
);

INSERT INTO User (name, email, password, role) VALUES
('Alice Johnson', 'alice@student.com', 'pass123', 'student'),
('Bob Smith', 'bob@student.com', 'pass123', 'student'),
('Dr. Emily Clark', 'emily@instructor.com', 'pass123', 'instructor'),
('Prof. John Doe', 'john@instructor.com', 'pass123', 'instructor'),
('Admin User', 'admin@admin.com', 'adminpass', 'admin');

INSERT INTO Department (name) VALUES
('Computer Science'),
('Mathematics'),
('Physics');

INSERT INTO Course (title, instructor_id, department_id) VALUES
('Data Structures', 3, 1),
('Calculus I', 4, 2),
('Quantum Mechanics', 4, 3);

INSERT INTO Registration (course_id, student_id) VALUES
(1, 1),
(2, 1),
(1, 2),
(3, 2);

INSERT INTO Grade (registration_id, score, letter) VALUES
(1, 88, 'B+'),
(2, 92, 'A'),
(3, 75, 'C'),
(4, 85, 'B');

INSERT INTO Assignment (course_id, title, description, due_date) VALUES
(1, 'Linked Lists', 'Implement linked list operations.', '2025-05-01'),
(2, 'Derivatives', 'Solve derivative problems.', '2025-05-03'),
(3, 'Wave Functions', 'Analyze wave equations.', '2025-05-05');


INSERT INTO Submission (assignment_id, student_id, submission_date, grade_id) VALUES
(1, 1, '2025-04-20', 1),
(2, 1, '2025-04-21', 2),
(1, 2, '2025-04-20', 3),
(3, 2, '2025-04-21', 4);


