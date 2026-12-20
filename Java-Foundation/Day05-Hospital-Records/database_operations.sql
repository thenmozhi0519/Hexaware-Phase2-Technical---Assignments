CREATE DATABASE hospital_practice;
SHOW DATABASES;

USE hospital_practice;
CREATE TABLE test_visit (
    id INT PRIMARY KEY,
    note VARCHAR(50)
) ENGINE=InnoDB;
INSERT INTO test_visit VALUES (1, 'first test row');
SHOW TABLES;

RENAME TABLE test_visit TO test_visit_old;
SHOW TABLES;
SELECT * FROM test_visit_old;

DROP DATABASE hospital_practice;
SHOW DATABASES;

CREATE DATABASE hospital_practice;
USE hospital_practice;
SHOW TABLES;
