package com.jdbc.service.impl;

import com.jdbc.dto.StudentDTO;
import com.jdbc.repository.StudentRepository;
import com.jdbc.repository.impl.StudentRepositoryimpl;
import com.jdbc.service.StudentService;
import com.jdbc.service.StudentService;

import java.time.LocalDate;
import java.util.List;

public class Studentserviceimpl implements StudentService {

    private StudentRepository repository = new StudentRepositoryimpl();

    @Override
    public void addStudent(StudentDTO student) {
        repository.addStudent(student);
    }

    @Override
    public StudentDTO getStudentById(int id) {
        return repository.getStudentById(id);
    }

    @Override
    public void updateCourse(int id, int courseId, String courseName) {
        repository.updateCourse(id, courseId, courseName);
    }

    @Override
    public void deleteStudent(int id) {
        repository.deleteStudent(id);
    }

    @Override
    public List<StudentDTO> getAllStudents() {
        return repository.getAllStudents();
    }

    @Override
    public StudentDTO getStudentByEmailAndDate(String email, LocalDate date) {
        return repository.getStudentByEmailAndDate(email, date);
    }
}