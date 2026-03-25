CREATE DATABASE IF NOT EXISTS HospitalSS13_DB;
USE HospitalSS13_DB;

CREATE TABLE IF NOT EXISTS Medicine_Inventory (
    medicine_id INT PRIMARY KEY,
    medicine_name VARCHAR(100),
    quantity INT CHECK (quantity >= 0)
);

CREATE TABLE IF NOT EXISTS Prescription_History (
    history_id INT AUTO_INCREMENT PRIMARY KEY,
    patient_id INT,
    medicine_id INT,
    date DATETIME,
    FOREIGN KEY (medicine_id) REFERENCES Medicine_Inventory(medicine_id)
);

CREATE TABLE IF NOT EXISTS Patient_Wallet (
    patient_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_name VARCHAR(100),
    age INT,
    balance DOUBLE DEFAULT 0 CHECK (balance >= 0),
    status VARCHAR(50) DEFAULT 'DANG_DIEU_TRI' -- 'DANG_DIEU_TRI', 'DA_XUAT_VIEN'
);

CREATE TABLE IF NOT EXISTS Hospital_Beds (
    bed_id INT PRIMARY KEY,
    bed_name VARCHAR(50),
    status VARCHAR(20) DEFAULT 'TRONG' -- 'TRONG', 'DA_CO_NGUOI'
);

CREATE TABLE IF NOT EXISTS Invoices (
    invoice_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_id INT,
    amount DOUBLE,
    status VARCHAR(20),
    FOREIGN KEY (patient_id) REFERENCES Patient_Wallet(patient_id)
);

CREATE TABLE IF NOT EXISTS Patient_Services (
    service_id INT PRIMARY KEY AUTO_INCREMENT,
    patient_id INT,
    service_name VARCHAR(100),
    price DOUBLE,
    FOREIGN KEY (patient_id) REFERENCES Patient_Wallet(patient_id)
);

INSERT INTO Hospital_Beds VALUES (101, 'Giuong A1', 'TRONG'), (102, 'Giuong A2', 'TRONG');
INSERT INTO Patient_Wallet (patient_id, patient_name, age, balance, status) VALUES (1, 'Nguyen Van A', 30, 5000000, 'DANG_DIEU_TRI');