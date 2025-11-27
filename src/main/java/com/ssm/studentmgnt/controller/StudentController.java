package com.ssm.studentmgnt.controller;

import com.ssm.studentmgnt.dto.StudentDto;
import com.ssm.studentmgnt.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController

public class StudentController {

    @Autowired
    StudentService studentService;

    @PostMapping("/app")
    public void addStudent(@RequestBody StudentDto studentDto) {
        studentService.addStudent(studentDto);
    }

    @GetMapping("/get/{id}")
    public StudentDto getStudent(@PathVariable String id) {
        return studentService.getStudent(id);
    }

    @PutMapping("/update/{id}")
    public void updateStudent(@PathVariable String id, @RequestBody StudentDto studentDto) {
        studentService.updateStudent(id, studentDto);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteStudent(@PathVariable String id) {
        studentService.deleteStudent(id);
    }
}

