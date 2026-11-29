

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



--sample data

INSERT INTO vehicles (vehicle_no, owner_name, mobile, model)
VALUES
('TN-76-AB-1234', 'Arun Kumar', '9876543210', 'TVS Raider'),
('TN-76-CD-5678', 'Bharath', '9876543211', 'Royal Enfield Classic 350'),
('TN-72-EF-9012', 'Karthik', '9876543212', 'Honda Activa 6G'),
('TN-74-GH-3456', 'Suresh', '9876543213', 'Yamaha R15'),
('TN-76-IJ-7890', 'Praveen', '9876543214', 'Bajaj Pulsar NS200'),
('TN-72-KL-1122', 'Vijay', '9876543215', 'TVS Apache RTR 160');


INSERT INTO job_cards
(job_no, vehicle_no, in_date, complaint, status, amount)
VALUES
('JC-0011', 'TN-76-AB-1234', '2026-11-20',
 'Engine oil change and general service', 'Delivered', 850.00),

('JC-0012', 'TN-76-CD-5678', '2026-11-21',
 'Brake noise and clutch adjustment', 'Ready', 1500.00),

('JC-0013', 'TN-72-EF-9012', '2026-11-22',
 'Battery not charging', 'In_Progress', 1200.00),

('JC-0014', 'TN-74-GH-3456', '2026-11-23',
 'Chain adjustment and rear brake issue', 'Received', 0.00),

('JC-0015', 'TN-76-IJ-7890', '2026-11-23',
 'Engine overheating problem', 'In_Progress', 2500.00),

('JC-0016', 'TN-72-KL-1122', '2026-11-24',
 'Full service and air filter replacement', 'Delivered', 1800.00);



