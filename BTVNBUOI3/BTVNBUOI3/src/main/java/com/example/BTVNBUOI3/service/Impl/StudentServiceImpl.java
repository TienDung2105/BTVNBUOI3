package com.example.BTVNBUOI3.service.Impl;

import com.example.BTVNBUOI3.dto.CreateStudentRequest;
import com.example.BTVNBUOI3.dto.UpdateStudentRequest;
import com.example.BTVNBUOI3.exception.DuplicateResourceException;
import com.example.BTVNBUOI3.exception.ResourceNotFoundException;
import com.example.BTVNBUOI3.model.Student;
import com.example.BTVNBUOI3.service.IStudentService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentServiceImpl implements IStudentService {
    private final List<Student> students= new ArrayList<>();
    private Long nextId = 1L;



    @Override
    public List<Student> getAllStudent() {
        return students;
    }

    @Override
    public Student getStudentById(Long id) {
        return students.stream().filter(s->s.getId().equals(id))
                .findFirst()
                .orElseThrow(()-> new ResourceNotFoundException("Student", "id", id));
    }

    @Override
    public Student createStudent(CreateStudentRequest request) {
        boolean studentCodeExists= students.stream()
                .anyMatch(s->s.getStudentCode().equals(request.getStudentCode()));
        if(studentCodeExists){
            throw new DuplicateResourceException("Student", "studentCode", request.getStudentCode());
        }

        boolean emailExists= students.stream()
                .anyMatch(s->s.getEmail().equals(request.getEmail()));
        if (emailExists){
            throw new DuplicateResourceException("Student", "email", request.getEmail());
        }

        Student newStudent= new Student();
        newStudent.setId(nextId++);
        newStudent.setStudentCode(request.getStudentCode());
        newStudent.setName(request.getName());
        newStudent.setEmail(request.getEmail());
        newStudent.setPhone(request.getPhone());
        newStudent.setDateOfBirth(request.getDateOfBirth());
        newStudent.setGpa(request.getGpa());
        newStudent.setMajor(request.getMajor());
        newStudent.setYear(request.getYear());

        students.add(newStudent);
        return newStudent;
    }

    @Override
    public Student updateStudent(Long id, UpdateStudentRequest request) {
        Student findStudent = students.stream().filter(s->s.getId().equals(id))
                .findFirst()
                .orElseThrow(()->new ResourceNotFoundException("Student", "id", id));

        boolean emailExists= students.stream()
                .anyMatch(s->s.getEmail().equals(request.getEmail()));
        if (emailExists){
            throw new DuplicateResourceException("Student", "email", request.getEmail());
        }

        findStudent.setId(nextId++);
        findStudent.setName(request.getName());
        findStudent.setEmail(request.getEmail());
        findStudent.setPhone(request.getPhone());
        findStudent.setDateOfBirth(request.getDateOfBirth());
        findStudent.setGpa(request.getGpa());
        findStudent.setMajor(request.getMajor());
        findStudent.setYear(request.getYear());
        return findStudent;
    }

    @Override
    public void deleteStudent(Long id) {
        boolean removed= students.removeIf(s->s.getId().equals(id));

        if(removed){
            throw new ResourceNotFoundException("Student", "id", id);
        }
    }

    @Override
    public List<Student> getStudentByMajor(String major) {

        return students.stream()
                .filter(s->s.getMajor().equals(major)).toList();
    }

    @Override
    public List<Student> getHonorStudent() {
        return students.stream()
                .filter(s->s.getGpa()>=3.6).toList();
    }
}
