-- Run this once in pgAdmin or psql BEFORE starting the application.
-- (The "students" table itself is created automatically by Hibernate.)

CREATE DATABASE studentdb;

-- Optional: manual table definition (only needed if you set spring.jpa.hibernate.ddl-auto=none)
-- \c studentdb
-- CREATE TABLE students (
--     id         BIGINT PRIMARY KEY,
--     name       VARCHAR(255) NOT NULL,
--     email      VARCHAR(255) NOT NULL UNIQUE,
--     department VARCHAR(255) NOT NULL,
--     semester   VARCHAR(255) NOT NULL
-- );
