package com.example.BTVNBUOI3.controller;

import com.example.BTVNBUOI3.dto.CreateStudentRequest;
import com.example.BTVNBUOI3.dto.UpdateStudentRequest;
import com.example.BTVNBUOI3.model.Student;
import com.example.BTVNBUOI3.respository.ApiResponse;
import com.example.BTVNBUOI3.service.Impl.StudentServiceImpl;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
    @RequestMapping("api/students")
    public class StudentController {
        private final StudentServiceImpl studentService;

        public StudentController(StudentServiceImpl studentService){
            this.studentService=studentService;
        }

        @GetMapping
        public ResponseEntity<ApiResponse<List<Student>>> getAllStudent(){
            return ResponseEntity.ok(ApiResponse.success(studentService.getAllStudent()));
        }

        @GetMapping("/{id}")
        public ResponseEntity<ApiResponse<Student>> getStudentById(@Valid @PathVariable Long id){
                Student st = studentService.getStudentById(id);
                return ResponseEntity.ok(ApiResponse.success(st));
        }

        @PostMapping
        public ResponseEntity<ApiResponse<Student>> createStudent(@Valid @RequestBody CreateStudentRequest request){
            Student st = studentService.createStudent(request);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.create(st));
        }

        @PutMapping("/{id}")
        public ResponseEntity<ApiResponse<Student>> updateStudent(@PathVariable Long id, @Valid @RequestBody UpdateStudentRequest request){
            Student st = studentService.updateStudent(id, request);
            return ResponseEntity.ok(ApiResponse.success(st));
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<ApiResponse<Student>> deletdStudent(@PathVariable Long id){
            studentService.deleteStudent(id);
            return ResponseEntity.ok(new ApiResponse<>(200, "Xóa thành công", null));
        }

        public ResponseEntity<ApiResponse<List<Student>>> getStudentByMajor(@PathVariable @NotBlank String major) {
            List<Student> filteredStudent = studentService.getStudentByMajor(major);
            return ResponseEntity.ok(ApiResponse.success(filteredStudent));
        }

        @GetMapping("/honors")
        public ResponseEntity<ApiResponse<List<Student>>> getHonorStudents() {
            List<Student> filteredStudent = studentService.getHonorStudent();
            return ResponseEntity.ok(ApiResponse.success(filteredStudent));
    }



    }
