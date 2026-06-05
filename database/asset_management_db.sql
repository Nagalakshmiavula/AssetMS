CREATE DATABASE IF NOT EXISTS asset_management_db;
USE asset_management_db;

CREATE TABLE IF NOT EXISTS admin (
  admin_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(150) UNIQUE NOT NULL,
  password VARCHAR(255) NOT NULL,
  role VARCHAR(30) NOT NULL
);

CREATE TABLE IF NOT EXISTS employee (
  emp_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  employee_id VARCHAR(50) UNIQUE NOT NULL,
  name VARCHAR(120) NOT NULL,
  role VARCHAR(80) NOT NULL,
  department VARCHAR(20) NOT NULL,
  phone_number VARCHAR(20) NOT NULL,
  email VARCHAR(150) UNIQUE NOT NULL,
  password VARCHAR(255) NOT NULL,
  status VARCHAR(20) NOT NULL
);

CREATE TABLE IF NOT EXISTS asset (
  asset_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  asset_code VARCHAR(30) UNIQUE NOT NULL,
  asset_name VARCHAR(120) NOT NULL,
  category VARCHAR(80) NOT NULL,
  brand VARCHAR(80) NOT NULL,
  purchase_date DATE,
  warranty_date DATE,
  asset_status VARCHAR(30) NOT NULL,
  asset_condition VARCHAR(50) NOT NULL
);

CREATE TABLE IF NOT EXISTS asset_allocation (
  allocation_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  emp_id BIGINT,
  asset_id BIGINT,
  allocated_date DATE,
  return_deadline DATE,
  returned_date DATE,
  allocation_status VARCHAR(30),
  CONSTRAINT fk_allocation_employee FOREIGN KEY (emp_id) REFERENCES employee(emp_id),
  CONSTRAINT fk_allocation_asset FOREIGN KEY (asset_id) REFERENCES asset(asset_id)
);

CREATE TABLE IF NOT EXISTS ticket (
  ticket_id BIGINT AUTO_INCREMENT PRIMARY KEY,
  emp_id BIGINT,
  asset_id BIGINT,
  issue_type VARCHAR(20),
  issue_description TEXT,
  ticket_status VARCHAR(20),
  created_date DATE,
  CONSTRAINT fk_ticket_employee FOREIGN KEY (emp_id) REFERENCES employee(emp_id),
  CONSTRAINT fk_ticket_asset FOREIGN KEY (asset_id) REFERENCES asset(asset_id)
);

-- Admin is auto-created by backend startup if not present:
-- email: admin@gmail.com
-- password: admin123
