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

}
