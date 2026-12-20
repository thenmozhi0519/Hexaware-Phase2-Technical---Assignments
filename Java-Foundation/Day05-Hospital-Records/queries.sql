USE hospital_db;

INSERT INTO patient (patient_name, address, phone)
VALUES ('Sangeetha Mohan', '9 Nehru Nagar, Trichy', '9876500011');

INSERT INTO visit (patient_id, doctor_id, visit_date, diagnosis, prescription)
VALUES (LAST_INSERT_ID(), 5, '2026-12-18', 'Seasonal flu', 'Paracetamol and rest');

INSERT INTO billing (visit_id, bill_amount)
VALUES (LAST_INSERT_ID(), 400.00);

SELECT bill_id, visit_id, bill_amount, status FROM billing WHERE bill_id = 10;
UPDATE billing SET status = 'PAID' WHERE bill_id = 10;
SELECT bill_id, visit_id, bill_amount, status FROM billing WHERE bill_id = 10;

SELECT patient_id, patient_name, phone FROM patient WHERE patient_id = 4;
UPDATE patient SET phone = '9876500099' WHERE patient_id = 4;
SELECT patient_id, patient_name, phone FROM patient WHERE patient_id = 4;

SELECT bill_id, visit_id, bill_amount, status FROM billing WHERE status = 'CANCELLED';
DELETE FROM billing WHERE status = 'CANCELLED';
SELECT COUNT(*) AS cancelled_bills_left FROM billing WHERE status = 'CANCELLED';

SELECT p.patient_name, v.visit_date, d.doctor_name, v.diagnosis
FROM visit v
JOIN patient p ON v.patient_id = p.patient_id
JOIN doctor d ON v.doctor_id = d.doctor_id
WHERE v.visit_date >= '2026-11-01' AND v.visit_date < '2026-12-01'
ORDER BY v.visit_date;

SELECT dept.dept_name, doc.doctor_name
FROM department dept
JOIN doctor doc ON doc.dept_id = dept.dept_id
ORDER BY dept.dept_name, doc.doctor_name;

SELECT dept.dept_name, COUNT(*) AS number_of_doctors
FROM department dept
JOIN doctor doc ON doc.dept_id = dept.dept_id
GROUP BY dept.dept_name
ORDER BY dept.dept_name;
