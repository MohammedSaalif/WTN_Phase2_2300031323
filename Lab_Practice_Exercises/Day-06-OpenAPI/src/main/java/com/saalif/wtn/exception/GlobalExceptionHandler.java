package com.saalif.wtn.exception;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
@ControllerAdvice
public class GlobalExceptionHandler {
    private ResponseEntity<Map<String,Object>> error(HttpStatus status, String message) {
        return ResponseEntity.status(status).body(Map.of("status", status.value(), "message", message));
    }
    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<Map<String,Object>> notFound(StudentNotFoundException e) {
        return error(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler(DuplicateStudentException.class)
    public ResponseEntity<Map<String,Object>> duplicate(DuplicateStudentException e) {
        return error(HttpStatus.CONFLICT, e.getMessage());
    }
    @ExceptionHandler(InvalidMarksException.class)
    public ResponseEntity<Map<String,Object>> invalidMarks(InvalidMarksException e) {
        return error(HttpStatus.BAD_REQUEST, e.getMessage());
    }
    @ExceptionHandler(org.springframework.web.bind.MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>> validation(org.springframework.web.bind.MethodArgumentNotValidException e) {
        Map<String,String> fields = new java.util.LinkedHashMap<>();
        for (var field : e.getBindingResult().getFieldErrors()) fields.put(field.getField(),field.getDefaultMessage());
        Map<String,Object> body = new java.util.LinkedHashMap<>();
        body.put("status",400); body.put("message","Validation failed"); body.put("errors",fields);
        return ResponseEntity.badRequest().body(body);
    }
    @ExceptionHandler(org.springframework.dao.DataIntegrityViolationException.class)
    public ResponseEntity<Map<String,Object>> uniqueConstraint(org.springframework.dao.DataIntegrityViolationException e) {
        return error(HttpStatus.CONFLICT, "Student could not be saved because a unique field already exists");
    }
}
