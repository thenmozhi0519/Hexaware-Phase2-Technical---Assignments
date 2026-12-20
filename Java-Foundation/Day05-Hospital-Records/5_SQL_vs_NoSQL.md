# Task 5 - SQL versus NoSQL for Hospital Patient Records

| Point | SQL (relational, for example MySQL or PostgreSQL) | NoSQL (for example MongoDB, Redis, Cassandra) |
|---|---|---|
| Structure | Data is stored in tables with fixed columns. Relationships use primary and foreign keys. Schema is defined before the data is inserted. | Data is stored as documents, key-value pairs, wide columns or graphs. The structure can differ from one record to the next. |
| Consistency | Strong consistency with ACID transactions. A payment and the matching bill status change together or not at all. | Many systems give eventual consistency (data becomes consistent after a short delay) to gain speed and availability. Some now support transactions, but with limits. |
| Scalability | Scales up easily (a bigger server). Scaling out across many servers is possible but harder. | Designed to scale out across many cheap servers by splitting the data (sharding). |
| Typical use | Banking, hospitals, ERP, orders and billing, anything with clear relationships and strict accuracy. | Social media feeds, real-time analytics, caching, IoT sensor data, product catalogues with changing fields. |

## What suits this hospital data

The patient, doctor, department, visit and billing data are closely related, and billing must always be accurate. Foreign keys, CHECK constraints and transactions protect the data from mistakes, such as a bill for a visit that does not exist. So SQL is the better main choice here.

NoSQL can still be useful beside it, for example to store large scanned reports or continuous data from patient monitoring devices, where the structure changes and speed matters more than relationships.
