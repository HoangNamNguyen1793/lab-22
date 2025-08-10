
CREATE DATABASE student_management
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;


USE student_management;


CREATE TABLE students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) ,
    phone VARCHAR(20),
    email VARCHAR(100) ,
    address VARCHAR(255),
);


INSERT INTO students (name, phone, email, address) VALUES
('Nguyen Van A', '0123456789', 'a@example.com', 'Hanoi'),
('Tran Thi B', '0987654321', 'b@example.com', 'Ho Chi Minh'),
('Le Van C', '0911222333', 'c@example.com', 'Da Nang');
