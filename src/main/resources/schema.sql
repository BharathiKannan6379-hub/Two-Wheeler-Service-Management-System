

CREATE DATABASE IF NOT EXISTS TwoWheeler_service_db;
USE TwoWheeler_service_db;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    role VARCHAR(20) DEFAULT 'admin'
);

CREATE TABLE vehicles (
    vehicle_no VARCHAR(20) NOT NULL,
    owner_name VARCHAR(100) NOT NULL,
    mobile VARCHAR(10) NOT NULL,
    model VARCHAR(100) NOT NULL,
    PRIMARY KEY (vehicle_no)
);


CREATE TABLE job_cards (
    job_no VARCHAR(20) NOT NULL,
    vehicle_no VARCHAR(20) NOT NULL,
    in_date DATE NOT NULL,
    complaint TEXT NOT NULL,
    status VARCHAR(20) DEFAULT 'Received',
    amount DECIMAL(10,2) DEFAULT '0.00',
    PRIMARY KEY (job_no),
    FOREIGN KEY (vehicle_no)
    REFERENCES vehicles(vehicle_no),

    CHECK (status IN ('Received', 'In_Progress','Ready', 'Delivered'))
);

INSERT INTO users (username, password, role) VALUES 
('admin', '$2a$12$rSTHS7dr/AK.JHt6z32ypOxMtVnR3wq24.OTdcHn2v.H0xJU2ZJ.i', 'admin');

