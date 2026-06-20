package com.example.studentmanagementsystem.Controller;

import com.example.studentmanagementsystem.DTO.StudentRequestDto;
import com.example.studentmanagementsystem.DTO.StudentResponseDto;
import com.example.studentmanagementsystem.Service.StudentService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Validated
@RequestMapping("/api/v1/students")
@RestController
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studService;

    @PostMapping
    public ResponseEntity<StudentResponseDto> createStudent(@Valid @RequestBody StudentRequestDto studentReqDto){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(studService.createStudent(studentReqDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentResponseDto> updateStudent(@Positive @PathVariable Long id, @Valid @RequestBody StudentRequestDto studentRequestDto){
        return ResponseEntity.ok(studService.updateStudent(id,studentRequestDto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDto> getStudent(@Positive @PathVariable Long id){
        return ResponseEntity.ok(studService.getStudent(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@Positive @PathVariable Long id){
        studService.deleteStudent(id);
        return ResponseEntity.status(HttpStatus.OK).body("Deleted Successfully");
    }

    @GetMapping
    public ResponseEntity<List<StudentResponseDto>> getAllStudents(){
        return ResponseEntity.ok(studService.getAllStudents());
    }

    @GetMapping(params = "email")
    public ResponseEntity<StudentResponseDto> getByEmail(@Email @RequestParam String email){
        return ResponseEntity.ok(studService.findByEmail(email));
    }

    @GetMapping(params = "course")
    public ResponseEntity<List<StudentResponseDto>> getByCourse(@NotEmpty @RequestParam String course){
        return ResponseEntity.ok(studService.findByCourse(course));
    }

    @GetMapping(params = "age")
    public ResponseEntity<List<StudentResponseDto>> findByAge(@Min(18)@Max(60) @RequestParam Integer age){
        return ResponseEntity.ok(studService.findByAge(age));
    }

    @GetMapping(params = "minAge")
    public ResponseEntity<List<StudentResponseDto>> findByAgeGreaterThanEqual(@Min(18)@Max(60) @RequestParam Integer minAge){
        return ResponseEntity.ok(studService.findByAgeGreaterThanEqual(minAge));
    }

    @GetMapping(params = "maxAge")
    public ResponseEntity<List<StudentResponseDto>> findByAgeLessThanEqual(@Min(18)@Max(60) @RequestParam Integer maxAge){
        return ResponseEntity.ok(studService.findByAgeLessThanEqual(maxAge));
    }

    @GetMapping(params = "courseContains")
    public ResponseEntity<List<StudentResponseDto>> findByCourseContainingIgnoreCase(@NotEmpty @RequestParam String courseContains){
        return ResponseEntity.ok(studService.findByCourseContainingIgnoreCase(courseContains));
    }

    @GetMapping(params = "nameContains")
    public ResponseEntity<List<StudentResponseDto>> findByNameContainingIgnoreCase(@NotEmpty @RequestParam String nameContains){
        return ResponseEntity.ok(studService.findByNameContainingIgnoreCase(nameContains));
    }
}