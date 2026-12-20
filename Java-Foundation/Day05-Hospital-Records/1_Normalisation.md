# Task 1 - Normalisation to 3NF

## The original wide sheet

The hospital keeps every visit in one sheet:

| patient | address | doctor | department | visit_date | diagnosis | prescription | bill_amount |
|---|---|---|---|---|---|---|---|
| Ravi Kumar | 12 Gandhi Street, Trichy | Dr. Lakshmi Narayanan | General Medicine | 2026-10-05 | Fever and cold | Paracetamol 500mg, rest | 350 |
| Ravi Kumar | 12 Gandhi Street, Trichy | Dr. Suresh Babu | General Medicine | 2026-11-18 | Fever with body pain | Blood test advised, antibiotic | 500 |
| Anitha Devi | 45 Anna Nagar, Trichy | Dr. Meena Raghavan | Cardiology | 2026-10-12 | Chest pain | ECG advised, Aspirin | 1500 |
| Kavitha Selvam | 23 Srirangam Main Road, Trichy | Dr. Karthik Rajan | Paediatrics | 2026-11-02 | Viral fever | Fever syrup | 400 |
| Senthil Murugan | 88 Thillai Nagar, Trichy | Dr. Arun Kumar | Cardiology | 2026-11-05 | High blood pressure | Amlodipine 5mg | 600 |

## Problems (anomalies) in this sheet

- Insert anomaly: a new doctor or a new department cannot be stored until a patient visits them.
- Update anomaly: when Ravi Kumar changes his address, every one of his rows must be changed. If one row is missed, the data disagrees with itself. The same happens if a doctor moves to another department.
- Delete anomaly: if the only visit of Dr. Karthik Rajan is deleted, the Paediatrics department and the doctor's details disappear with it.
- Repetition: the address and the department name are repeated in every visit row, which wastes space.

## Decomposition steps

### Step 1 - First Normal Form (1NF)

Rule: every cell holds one value, and every row can be identified uniquely.

- Every cell already holds a single value. The address is kept as one text value and the prescription is kept as one note for the visit.
- Names are not unique (two patients can share a name), so IDs are added: patient_id, doctor_id and visit_id.
- The visit is identified by visit_id.

### Step 2 - Second Normal Form (2NF)

Rule: no column may depend on only a part of the key. Think of a visit as identified by patient + doctor + date.

- Address depends only on the patient, not on the whole visit. So the Patient table is created.
- Doctor name, phone and department depend only on the doctor, not on the whole visit. So the Doctor table is created.
- What stays in Visit: visit_date, diagnosis and prescription, which describe the visit itself.

### Step 3 - Third Normal Form (3NF)

Rule: no column may depend on another non-key column (no transitive dependency).

- In the Doctor table, the department depends on the doctor, and any department details depend on the department, not on the doctor. So the Department table is created and Doctor keeps only dept_id.
- The bill amount depends on the visit, and a bill has its own life: its own status (OPEN, PAID, CANCELLED). So the Billing table is created, linked to the visit.

## Final tables

| Table | Primary key | Foreign keys | Other columns |
|---|---|---|---|
| Department | dept_id | none | dept_name |
| Doctor | doctor_id | dept_id references Department | doctor_name, phone |
| Patient | patient_id | none | patient_name, address, phone |
| Visit | visit_id | patient_id references Patient, doctor_id references Doctor | visit_date, diagnosis, prescription |
| Billing | bill_id | visit_id references Visit (one bill per visit) | bill_amount, status |

## ER diagram

```mermaid
erDiagram
    DEPARTMENT ||--o{ DOCTOR : has
    DOCTOR ||--o{ VISIT : treats
    PATIENT ||--o{ VISIT : makes
    VISIT ||--o| BILLING : billed_by

    DEPARTMENT {
        int dept_id PK
        varchar dept_name
    }
    DOCTOR {
        int doctor_id PK
        varchar doctor_name
        varchar phone
        int dept_id FK
    }
    PATIENT {
        int patient_id PK
        varchar patient_name
        varchar address
        varchar phone
    }
    VISIT {
        int visit_id PK
        int patient_id FK
        int doctor_id FK
        date visit_date
        varchar diagnosis
        varchar prescription
    }
    BILLING {
        int bill_id PK
        int visit_id FK
        decimal bill_amount
        varchar status
    }
```

How to read it: one department has many doctors, one doctor treats many visits, one patient makes many visits, and one visit has at most one bill.
