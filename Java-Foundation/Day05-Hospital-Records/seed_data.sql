USE hospital_db;

INSERT INTO department (dept_name) VALUES
    ('Cardiology'),
    ('Orthopaedics'),
    ('Paediatrics'),
    ('General Medicine');

INSERT INTO doctor (doctor_name, phone, dept_id) VALUES
    ('Dr. Meena Raghavan', '9840000001', 1),
    ('Dr. Arun Kumar', '9840000002', 1),
    ('Dr. Priya Subramanian', '9840000003', 2),
    ('Dr. Karthik Rajan', '9840000004', 3),
    ('Dr. Lakshmi Narayanan', '9840000005', 4),
    ('Dr. Suresh Babu', '9840000006', 4);

INSERT INTO patient (patient_name, address, phone) VALUES
    ('Ravi Kumar', '12 Gandhi Street, Trichy', '9876500001'),
    ('Anitha Devi', '45 Anna Nagar, Trichy', '9876500002'),
    ('Mohammed Irfan', '7 Cantonment Road, Trichy', '9876500003'),
    ('Kavitha Selvam', '23 Srirangam Main Road, Trichy', '9876500004'),
    ('Senthil Murugan', '88 Thillai Nagar, Trichy', '9876500005'),
    ('Divya Bharathi', '16 Woraiyur Street, Trichy', '9876500006'),
    ('Arjun Prakash', '5 K K Nagar, Trichy', '9876500007'),
    ('Fathima Begum', '31 Palakarai, Trichy', '9876500008'),
    ('Vignesh Raj', '60 Ariyamangalam, Trichy', '9876500009'),
    ('Meenakshi Sundaram', '9 Puthur, Trichy', '9876500010');

INSERT INTO visit (patient_id, doctor_id, visit_date, diagnosis, prescription) VALUES
    (1, 5, '2026-10-05', 'Fever and cold', 'Paracetamol 500mg, rest'),
    (2, 1, '2026-10-12', 'Chest pain', 'ECG advised, Aspirin'),
    (3, 3, '2026-10-20', 'Knee pain', 'Physiotherapy, pain relief gel'),
    (4, 4, '2026-11-02', 'Viral fever', 'Fever syrup, plenty of fluids'),
    (5, 2, '2026-11-05', 'High blood pressure', 'Amlodipine 5mg'),
    (6, 5, '2026-11-09', 'Stomach infection', 'ORS and antibiotics'),
    (7, 3, '2026-11-14', 'Wrist fracture follow-up', 'Cast check, calcium tablets'),
    (1, 6, '2026-11-18', 'Fever with body pain', 'Blood test advised, antibiotic'),
    (8, 1, '2026-11-22', 'Palpitations', 'Echo test advised'),
    (9, 4, '2026-11-27', 'Cough', 'Cough syrup'),
    (10, 5, '2026-12-03', 'Diabetes check-up', 'Metformin 500mg'),
    (3, 3, '2026-12-08', 'Knee pain review', 'Physiotherapy continued'),
    (5, 2, '2026-12-12', 'Blood pressure review', 'Amlodipine continued'),
    (2, 1, '2026-12-15', 'ECG review', 'Statin tablets');

INSERT INTO billing (visit_id, bill_amount, status) VALUES
    (1, 350.00, 'PAID'),
    (2, 1500.00, 'PAID'),
    (3, 800.00, 'PAID'),
    (4, 400.00, 'PAID'),
    (5, 600.00, 'PAID'),
    (7, 700.00, 'PAID'),
    (10, 350.00, 'PAID'),
    (11, 300.00, 'PAID'),
    (12, 650.00, 'CANCELLED');

INSERT INTO billing (visit_id, bill_amount) VALUES
    (6, 450.00),
    (8, 500.00),
    (9, 2200.00),
    (13, 600.00),
    (14, 900.00);

SELECT 'department' AS table_name, COUNT(*) AS row_count FROM department
UNION ALL SELECT 'doctor', COUNT(*) FROM doctor
UNION ALL SELECT 'patient', COUNT(*) FROM patient
UNION ALL SELECT 'visit', COUNT(*) FROM visit
UNION ALL SELECT 'billing', COUNT(*) FROM billing;

SELECT bill_id, visit_id, bill_amount, status FROM billing ORDER BY bill_id;
