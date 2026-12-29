package com.saalif.wtn.exception;
public class DuplicateStudentException extends RuntimeException {
    public DuplicateStudentException(String email) { super("Student with email already exists: " + email); }
}
