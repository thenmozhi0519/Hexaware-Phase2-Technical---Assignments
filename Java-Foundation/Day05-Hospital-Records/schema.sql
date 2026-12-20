CREATE DATABASE IF NOT EXISTS hospital_db;
USE hospital_db;

CREATE TABLE department (
    dept_id INT AUTO_INCREMENT PRIMARY KEY,
    dept_name VARCHAR(50) NOT NULL UNIQUE
) ENGINE=InnoDB;

CREATE TABLE doctor (
    doctor_id INT AUTO_INCREMENT PRIMARY KEY,
    doctor_name VARCHAR(80) NOT NULL,
    phone VARCHAR(15),
    dept_id INT NOT NULL,
    CONSTRAINT fk_doctor_department FOREIGN KEY (dept_id)
        REFERENCES department (dept_id)
        ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB;

CREATE TABLE patient (
    patient_id INT AUTO_INCREMENT PRIMARY KEY,
    patient_name VARCHAR(80) NOT NULL,
    address VARCHAR(200) NOT NULL,
    phone VARCHAR(15)
) ENGINE=InnoDB;

CREATE TABLE visit (
    visit_id INT AUTO_INCREMENT PRIMARY KEY,
    patient_id INT NOT NULL,
    doctor_id INT NOT NULL,
    visit_date DATE NOT NULL,
    diagnosis VARCHAR(200),
    prescription VARCHAR(300),
    CONSTRAINT chk_visit_date CHECK (visit_date >= '2020-01-01'),
    CONSTRAINT fk_visit_patient FOREIGN KEY (patient_id)
        REFERENCES patient (patient_id)
        ON DELETE RESTRICT ON UPDATE CASCADE,
    CONSTRAINT fk_visit_doctor FOREIGN KEY (doctor_id)
        REFERENCES doctor (doctor_id)
        ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB;

CREATE TABLE billing (
    bill_id INT AUTO_INCREMENT PRIMARY KEY,
    visit_id INT NOT NULL UNIQUE,
    bill_amount DECIMAL(10,2) NOT NULL,
    status VARCHAR(10) NOT NULL DEFAULT 'OPEN',
    CONSTRAINT chk_bill_amount CHECK (bill_amount >= 0),
    CONSTRAINT chk_bill_status CHECK (status IN ('OPEN', 'PAID', 'CANCELLED')),
    CONSTRAINT fk_billing_visit FOREIGN KEY (visit_id)
        REFERENCES visit (visit_id)
        ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB;

SHOW TABLES;
