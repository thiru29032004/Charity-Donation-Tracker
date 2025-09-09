CREATE DATABASE donationdb;
use donationdb;

CREATE DATABASE donationdb;

USE donationdb;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    role ENUM('DONOR','NGO','ADMIN') NOT NULL
);

-- Insert sample users
INSERT INTO users (username, password, role) 
VALUES 
('donor1', '123', 'DONOR'),
('ngo1', '123', 'NGO'),
('admin1', '123', 'ADMIN');

select * from users;
select * from causes;
