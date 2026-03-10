CREATE TABLE admins (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    email VARCHAR(100)
);

INSERT INTO admins (username, password, email) VALUES
('admin', 'adminpass', 'admin@example.com');
