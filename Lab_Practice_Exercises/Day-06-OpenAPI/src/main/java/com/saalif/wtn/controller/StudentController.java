package com.saalif.wtn.controller;
import com.saalif.wtn.model.Student;
import com.saalif.wtn.service.StudentService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation; import io.swagger.v3.oas.annotations.Parameter; import io.swagger.v3.oas.annotations.responses.ApiResponse; import io.swagger.v3.oas.annotations.responses.ApiResponses;
@RestController @RequestMapping("/students")
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service) {this.service=service;}
    @Operation(summary="List all students") @ApiResponses({@ApiResponse(responseCode="200",description="Student records returned")})
    @GetMapping
    public List<Student> getAllStudents() {return service.getAllStudents();}
    @Operation(summary="Get one student by ID") @ApiResponses({@ApiResponse(responseCode="200",description="Student returned"),@ApiResponse(responseCode="404",description="Student not found")})
    @GetMapping("/{id}")
    public Student getStudentById(@Parameter(description="Student ID",example="1") @PathVariable Long id) {return service.getStudentById(id);}
    @Operation(summary="Create a student") @ApiResponses({@ApiResponse(responseCode="201",description="Student created"),@ApiResponse(responseCode="400",description="Validation failed"),@ApiResponse(responseCode="409",description="Duplicate student")})
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Student createStudent(@Valid @RequestBody Student student) {return service.createStudent(student);}
    @Operation(summary="Update a student") @ApiResponses({@ApiResponse(responseCode="200",description="Student updated"),@ApiResponse(responseCode="400",description="Validation failed"),@ApiResponse(responseCode="404",description="Student not found"),@ApiResponse(responseCode="409",description="Duplicate student")})
    @PutMapping("/{id}")
    public Student updateStudent(@Parameter(description="Student ID",example="1") @PathVariable Long id,@Valid @RequestBody Student student) {return service.updateStudent(id,student);}
    @Operation(summary="Delete a student") @ApiResponses({@ApiResponse(responseCode="200",description="Student deleted"),@ApiResponse(responseCode="404",description="Student not found")})
    @DeleteMapping("/{id}")
    public Map<String,Object> deleteStudent(@Parameter(description="Student ID",example="1") @PathVariable Long id) {service.deleteStudent(id);return Map.of("message","Student deleted successfully","studentId",id);}
    @Operation(summary="Filter by department") @ApiResponses({@ApiResponse(responseCode="200",description="Matching students")})
    @GetMapping("/department")
    public List<Student> byDepartment(@Parameter(description="Filter value") @RequestParam String department) {return service.byDepartment(department);}
    @Operation(summary="Filter by exact student name") @ApiResponses({@ApiResponse(responseCode="200",description="Matching students")})
    @GetMapping("/name")
    public List<Student> byName(@Parameter(description="Filter value") @RequestParam String name) {return service.byName(name);}
    @Operation(summary="Filter by marks greater than threshold") @ApiResponses({@ApiResponse(responseCode="200",description="Matching students")})
    @GetMapping("/marks")
    public List<Student> aboveMarks(@Parameter(description="Filter value") @RequestParam double min) {return service.aboveMarks(min);}
}
