package com.jyothika.placementmanagement.controller;
import java.util.List;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.jyothika.placementmanagement.dto.StudentDTO;
import com.jyothika.placementmanagement.entity.Student;
import com.jyothika.placementmanagement.service.StudentService;

@RestController
public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping("/student")
    public Student saveStudent(@Valid @RequestBody Student student) {
        return service.saveStudent(student);
    }
    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }
    @GetMapping("/student/{id}")
    public Student getStudentById(@PathVariable int id) {
        return service.getStudentById(id);
    }
    @PutMapping("/student")
    public Student updateStudent(@RequestBody Student student) {
        return service.updateStudent(student);
    }
    @DeleteMapping("/student/{id}")
    public String deleteStudent(@PathVariable int id) {
        service.deleteStudent(id);
        return "Student deleted successfully!";
    }
    @GetMapping("/studentdto/{id}")
    public StudentDTO getStudentDTO(@PathVariable int id) {

        return service.getStudentDTO(id);

    }
   
}