USE hospital_db;

INSERT INTO billing (visit_id, bill_amount, status) VALUES (1, -100.00, 'OPEN');

INSERT INTO billing (visit_id, bill_amount, status) VALUES (1, 100.00, 'WAITING');

INSERT INTO visit (patient_id, doctor_id, visit_date, diagnosis) VALUES (1, 5, '2019-12-31', 'Old date');

INSERT INTO visit (patient_id, doctor_id, visit_date, diagnosis) VALUES (999, 5, '2026-12-01', 'Patient does not exist');

INSERT INTO department (dept_name) VALUES ('Cardiology');

DELETE FROM department WHERE dept_id = 1;

SELECT bill_id, bill_amount, status FROM billing WHERE bill_id = 10;
