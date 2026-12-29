package com.saalif.wtn.realestate.common;
import java.util.Map;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
@RestControllerAdvice
public class ApiErrors {
    @ExceptionHandler(ApiException.class)
    ResponseEntity<Map<String,Object>> api(ApiException e){return error(e.status(),e.getMessage());}
    @ExceptionHandler(MethodArgumentNotValidException.class)
    ResponseEntity<Map<String,Object>> validation(MethodArgumentNotValidException e){
       var f=e.getBindingResult().getFieldErrors().stream().findFirst();
       return error(HttpStatus.BAD_REQUEST,f.map(x->x.getField()+": "+x.getDefaultMessage()).orElse("Invalid input"));
    }
    @ExceptionHandler({HttpMessageNotReadableException.class,IllegalArgumentException.class})
    ResponseEntity<Map<String,Object>> malformed(Exception e){return error(HttpStatus.BAD_REQUEST,"Invalid request values");}
    @ExceptionHandler(DataIntegrityViolationException.class)
    ResponseEntity<Map<String,Object>> conflict(Exception e){return error(HttpStatus.CONFLICT,"Duplicate or conflicting record");}
    @ExceptionHandler(MaxUploadSizeExceededException.class)
    ResponseEntity<Map<String,Object>> tooLarge(Exception e){return error(HttpStatus.PAYLOAD_TOO_LARGE,"File exceeds 5 MB");}
    private ResponseEntity<Map<String,Object>> error(HttpStatus s,String message){return ResponseEntity.status(s).body(Map.of("status",s.value(),"message",message));}
}
