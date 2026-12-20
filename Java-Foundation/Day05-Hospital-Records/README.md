# Day 5 - Databases, Normalisation and Data Definition, MySQL 8.4 LTS (Set 3: Hospital Patient Records)

## Where each task is

| Task | What was asked | Files |
|---|---|---|
| 1 | Normalise to 3NF into Patient, Doctor, Department, Visit and Billing, explain each step | 1_Normalisation.md (includes the ER diagram) |
| 2 | Schema with constraints: valid visit dates, non-negative bill amounts, default status OPEN | schema.sql, constraint_tests.sql |
| 3 | Create a user-defined database, rename a table, drop and recreate a database, with the effect on files | database_operations.sql, 3_Database_Operations.md |
| 4 | Insert, update, delete sample data, patients visited in a month, doctors by department | seed_data.sql, queries.sql |
| 5 | SQL versus NoSQL comparison table | 5_SQL_vs_NoSQL.md |

Console output of every script is in the output folder.

## Constraints used

| Rule | How it is enforced |
|---|---|
| Valid visit dates | visit_date is a DATE column (impossible dates such as 30 February are rejected) and CHECK (visit_date >= '2020-01-01'). MySQL does not allow CURDATE() inside a CHECK, so a "not in the future" rule would need a trigger. |
| Non-negative bill amount | CHECK (bill_amount >= 0), and DECIMAL(10,2) so money has no rounding errors |
| Default status OPEN | status VARCHAR(10) NOT NULL DEFAULT 'OPEN', plus CHECK (status IN ('OPEN', 'PAID', 'CANCELLED')) |
| No duplicates | PRIMARY KEY on every table, UNIQUE dept_name, UNIQUE visit_id in billing (one bill per visit) |
| Links between tables | Foreign keys. Deleting a department, doctor or patient that has related rows is blocked (ON DELETE RESTRICT) so medical history is never lost. ON UPDATE CASCADE keeps ids in sync. A bill is removed with its visit (ON DELETE CASCADE). |

## How to run

Run the scripts in this order with MySQL 8.4 (MySQL Workbench: File, Open SQL Script, then click the lightning icon; or the command line):

```
mysql -u root -p < schema.sql
mysql -u root -p < seed_data.sql
mysql -u root -p --force < constraint_tests.sql
mysql -u root -p < database_operations.sql
mysql -u root -p < queries.sql
```

constraint_tests.sql contains inserts that are meant to fail, so the errors in its output are expected.
