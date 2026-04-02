package com.example.BTVNBUOI3.service;

import com.example.BTVNBUOI3.dto.CreateStudentRequest;
import com.example.BTVNBUOI3.dto.UpdateStudentRequest;
import com.example.BTVNBUOI3.model.Student;
import java.util.List;

public interface IStudentService {
    List<Student> getAllStudent();
    Student getStudentById(Long id);
    Student createStudent(CreateStudentRequest request);
    Student updateStudent(Long id, UpdateStudentRequest request);
    void deleteStudent(Long id);
    List<Student> getStudentByMajor(String major);
    List<Student> getHonorStudent();
}
