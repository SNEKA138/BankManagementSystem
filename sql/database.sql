-- =====================================================
-- Database Script for Bank Management System
-- =====================================================
-- Academic Project
-- Technology: MySQL
-- Purpose:
--  - Create database
--  - Create required tables
--  - Insert default officer (admin)
-- =====================================================

-- ---------- Create Database ----------
CREATE DATABASE IF NOT EXISTS bank_system;
USE bank_system;

-- =====================================================
-- USERS TABLE
-- =====================================================
-- Stores all bank user details
-- Account Status:
--   ACTIVE  -> normal operations allowed
--   FROZEN  -> transactions blocked by officer
-- =====================================================

CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,
    account_number VARCHAR(20) UNIQUE NOT NULL,
    balance DOUBLE DEFAULT 0,
    monthly_income DOUBLE NOT NULL,
    credit_score INT NOT NULL,
    existing_loans DOUBLE DEFAULT 0,
    account_status VARCHAR(10) DEFAULT 'ACTIVE'
);

-- =====================================================
-- OFFICERS TABLE
-- =====================================================
-- Stores bank officer (admin) credentials
-- Credentials are predefined for security & simplicity
-- =====================================================

CREATE TABLE officers (
    officer_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL
);

-- Insert default officer credentials
-- Username: admin
-- Password: admin123
INSERT INTO officers (username, password)
VALUES ('admin', 'admin123');

-- =====================================================
-- TRANSACTIONS TABLE
-- =====================================================
-- Stores deposit & withdrawal history
-- =====================================================

CREATE TABLE transactions (
    transaction_id INT AUTO_INCREMENT PRIMARY KEY,
    account_number VARCHAR(20) NOT NULL,
    type VARCHAR(20) NOT NULL, -- DEPOSIT / WITHDRAW
    amount DOUBLE NOT NULL,
    date DATETIME DEFAULT CURRENT_TIMESTAMP,

    -- Foreign Key Constraint
    CONSTRAINT fk_account
        FOREIGN KEY (account_number)
        REFERENCES users(account_number)
        ON DELETE CASCADE
);

-- =====================================================
-- END OF SCRIPT
-- =====================================================
