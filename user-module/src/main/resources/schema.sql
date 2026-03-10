CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    role VARCHAR(20) DEFAULT 'USER'
);

INSERT INTO users (username, password, email, role) VALUES
('user1', 'password1', 'user1@example.com', 'USER'),
('admin', 'adminpass', 'admin@example.com', 'ADMIN');
