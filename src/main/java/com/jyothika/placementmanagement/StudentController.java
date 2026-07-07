package com.jyothika.placementmanagement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping("/student")
    public Student saveStudent(@RequestBody Student student) {
        return service.saveStudent(student);
    }
}