# Task 3 - Create, Rename a Table, Drop and Recreate a Database

Script: database_operations.sql. A separate practice database (hospital_practice) is used so the real hospital_db is never touched. Output: output/4_database_operations_output.txt.

| Step | Command | What happens | What happens to the files |
|---|---|---|---|
| 1 | (before the script) SELECT @@datadir; | Shows the folder where MySQL keeps all its databases. On Windows it is usually under C:\ProgramData\MySQL\MySQL Server 8.4\Data. | This is the data directory. |
| 2 | CREATE DATABASE hospital_practice; | A new empty database is created. SHOW DATABASES now lists it. | MySQL creates a new folder named hospital_practice inside the data directory. |
| 3 | CREATE TABLE test_visit (...) ENGINE=InnoDB; and INSERT | A table with one row is created | With InnoDB's default file-per-table setting, a file test_visit.ibd is created in that folder. It holds the table's rows and indexes. |
| 4 | RENAME TABLE test_visit TO test_visit_old; | The table gets the new name. The row is still there, and SELECT on the new name shows it. | The file is renamed to test_visit_old.ibd. The data inside is unchanged. |
| 5 | DROP DATABASE hospital_practice; | The database, its tables and all rows are removed. SHOW DATABASES no longer lists it. | The folder and every file in it are deleted from disk. This cannot be undone without a backup. |
| 6 | CREATE DATABASE hospital_practice; | A new database with the same name is created. SHOW TABLES returns an empty result. | A new empty folder is created. The old table and its row do not come back. |

## Important points

- DROP DATABASE removes the data permanently, so always take a backup first (for example with mysqldump).
- Recreating a database with the same name gives a fresh empty database. It is not a restore.
- MySQL has no RENAME DATABASE command (it was removed because it was unsafe). To rename a database, create a new database, move every table with RENAME TABLE old_db.table TO new_db.table, and then drop the old database. A mysqldump and restore also works.
