CREATE DATABASE IF NOT EXISTS studentdb_validation;
USE studentdb_validation;
CREATE TABLE IF NOT EXISTS students (
  student_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  student_name VARCHAR(100) NOT NULL,
  department VARCHAR(50) NOT NULL,
  email VARCHAR(150) NOT NULL UNIQUE,
  marks DOUBLE NOT NULL
);
