CREATE DATABASE IF NOT EXISTS studentdb_testing;
USE studentdb_testing;
CREATE TABLE IF NOT EXISTS students (
  student_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  student_name VARCHAR(100) NOT NULL,
  department VARCHAR(50) NOT NULL,
  email VARCHAR(150) NOT NULL UNIQUE,
  marks DOUBLE NOT NULL
);
