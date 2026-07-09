package com.jyothika.placementmanagement.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.jyothika.placementmanagement.dto.StudentDTO;

import com.jyothika.placementmanagement.entity.Student;
import com.jyothika.placementmanagement.repository.StudentRepository;
import com.jyothika.placementmanagement.exception.StudentNotFoundException;
@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    public Student saveStudent(Student student) {
        return repository.save(student);
        
        }
    public List<Student> getAllStudents() {
        return repository.findAll();
    }
    public Student getStudentById(int id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student not found with id : " + id));

    }
    public Student updateStudent(Student student) {
        return repository.save(student);
    }
    public void deleteStudent(int id) {
        repository.deleteById(id);
    }
    public StudentDTO getStudentDTO(int id) {

        Student student = repository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found with id : " + id));

        return new StudentDTO(student.getName(), student.getCourse());
    }
}