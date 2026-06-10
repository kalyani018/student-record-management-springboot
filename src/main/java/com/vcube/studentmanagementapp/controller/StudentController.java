package com.vcube.studentmanagementapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.vcube.studentmanagementapp.model.Students;
import com.vcube.studentmanagementapp.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/students")
@Validated
public class StudentController {
	

	@Autowired
    private StudentService studentService;

    // Add Student
    @PostMapping("/add")
    public Students addStudent(@Valid @RequestBody Students student) {
        return studentService.addStudent(student);
    }

    // Get All Students
    @GetMapping("/all")
    public List<Students> getAllStudents() {
        return studentService.getAllStudents();
    }

    // Get Student By ID
    @GetMapping("/{id}")
    public Students getStudentById(@PathVariable Integer id) {
        return studentService.getStudentById(id);
    }

    // Update Student
    @PutMapping("/update/{id}")
    public Students updateStudent(@PathVariable Integer id, @Valid @RequestBody Students student) {
        return studentService.updateStudent(id, student);
    }

    // Delete Student
    @DeleteMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Integer id) {
        return studentService.deleteStudent(id);
    }

    @PostMapping("/addAll")
    public List<Students> addMultipleStudents(@RequestBody List<Students> students) {
        return studentService.addMultipleStudents(students);
    }
}

