
-- Loan Management System
-- Version MySQL / XAMPP

CREATE DATABASE IF NOT EXISTS schema
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE schema;

-- Table clients
CREATE TABLE IF NOT EXISTS clients (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    phone VARCHAR(30)
) ENGINE=InnoDB;

-- Table loans
CREATE TABLE IF NOT EXISTS loans (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    client_id BIGINT NOT NULL,
    amount DECIMAL(15,2) NOT NULL CHECK (amount > 0),
    interest_rate DECIMAL(5,2) NOT NULL,
    duration_months INT NOT NULL,
    status VARCHAR(30) NOT NULL,
    CONSTRAINT fk_loans_clients
        FOREIGN KEY (client_id) REFERENCES clients(id)
) ENGINE=InnoDB;

-- Table payments
CREATE TABLE IF NOT EXISTS payments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    loan_id BIGINT NOT NULL,
    amount DECIMAL(15,2) NOT NULL CHECK (amount > 0),
    payment_date DATE NOT NULL,
    status VARCHAR(30) NOT NULL,
    CONSTRAINT fk_payments_loans
        FOREIGN KEY (loan_id) REFERENCES loans(id)
) ENGINE=InnoDB;

-- Sample clients
INSERT INTO clients (first_name, last_name, email, phone)
VALUES
('Awa', 'Traore', 'awa@example.org', '76000000'),
('Moussa', 'Diallo', 'moussa@example.org', '77000000');

-- Sample loans
INSERT INTO loans
(client_id, amount, interest_rate, duration_months, status)
VALUES
(1, 500000.00, 8.50, 12, 'ACTIVE'),
(1, 250000.00, 7.00, 6, 'PENDING'),
(2, 300000.00, 9.00, 10, 'ACTIVE');

-- Sample payments
INSERT INTO payments
(loan_id, amount, payment_date, status)
VALUES
(1, 45000.00, '2026-01-15', 'COMPLETED'),
(1, 45000.00, '2026-02-15', 'PENDING'),
(3, 33000.00, '2026-02-01', 'COMPLETED');
