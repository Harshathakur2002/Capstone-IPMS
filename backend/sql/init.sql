-- create database
CREATE DATABASE IF NOT EXISTS ipms_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE ipms_db;

-- users table
CREATE TABLE IF NOT EXISTS users (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  email VARCHAR(255) UNIQUE NOT NULL,
  password VARCHAR(255) NOT NULL,
  name VARCHAR(255),
  role VARCHAR(50)
);

-- policies
CREATE TABLE IF NOT EXISTS policies (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  policyType VARCHAR(50),
  holderName VARCHAR(255),
  age INT,
  coverageAmount DOUBLE,
  premium DOUBLE,
  status VARCHAR(50),
  startDate DATE,
  endDate DATE
);

-- claims
CREATE TABLE IF NOT EXISTS claims (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  policyId BIGINT,
  amount DOUBLE,
  description TEXT,
  status VARCHAR(50),
  submittedAt DATETIME
);

-- payments
CREATE TABLE IF NOT EXISTS payments (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  policyId BIGINT,
  amount DOUBLE,
  status VARCHAR(50),
  createdAt DATETIME
);

-- seed users
INSERT IGNORE INTO users (email,password,name,role) VALUES
('admin@demo','pass','Admin User','ADMIN'),
('user@demo','pass','Demo User','CUSTOMER');
