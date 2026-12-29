CREATE DATABASE IF NOT EXISTS studentdb_advanced;
USE studentdb_advanced;
CREATE TABLE IF NOT EXISTS departments (department_id BIGINT PRIMARY KEY AUTO_INCREMENT,name VARCHAR(255) NOT NULL UNIQUE);
CREATE TABLE IF NOT EXISTS courses (course_id BIGINT PRIMARY KEY AUTO_INCREMENT,title VARCHAR(255) NOT NULL UNIQUE);
CREATE TABLE IF NOT EXISTS addresses (address_id BIGINT PRIMARY KEY AUTO_INCREMENT,city VARCHAR(255) NOT NULL,locality VARCHAR(255) NOT NULL);
CREATE TABLE IF NOT EXISTS students (student_id BIGINT PRIMARY KEY AUTO_INCREMENT,student_name VARCHAR(100) NOT NULL,
  email VARCHAR(150) NOT NULL UNIQUE,marks DOUBLE NOT NULL,department_id BIGINT NOT NULL,address_id BIGINT NOT NULL UNIQUE,
  FOREIGN KEY(department_id) REFERENCES departments(department_id),FOREIGN KEY(address_id) REFERENCES addresses(address_id));
CREATE TABLE IF NOT EXISTS student_courses (student_id BIGINT NOT NULL,course_id BIGINT NOT NULL,PRIMARY KEY(student_id,course_id),
  FOREIGN KEY(student_id) REFERENCES students(student_id),FOREIGN KEY(course_id) REFERENCES courses(course_id));
