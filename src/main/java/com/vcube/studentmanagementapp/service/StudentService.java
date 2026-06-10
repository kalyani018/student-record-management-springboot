package com.vcube.studentmanagementapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.studentmanagementapp.model.Students;
import com.vcube.studentmanagementapp.repository.StudentRepo;

@Service
public class StudentService {
    @Autowired
    private StudentRepo studentRepo;

    // Add Student
    public Students addStudent(Students student) {

        if(studentRepo.existsByEmail(student.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        return studentRepo.save(student);
    }

    // Get All Students
    public List<Students> getAllStudents() {
        return studentRepo.findAll();
    }

    // Get Student By ID
    public Students getStudentById(Integer id) {
        return studentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    // Update Student
    public Students updateStudent(Integer id, Students student) {

        Students existingStudent = studentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        existingStudent.setName(student.getName());
        existingStudent.setEmail(student.getEmail());
        existingStudent.setCourse(student.getCourse());
        existingStudent.setPhone(student.getPhone());

        return studentRepo.save(existingStudent);
    }

    // Delete Student
    public String deleteStudent(Integer id) {

        Students student = studentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        studentRepo.delete(student);

        return "Student deleted successfully";
    }
    
    public List<Students> addMultipleStudents(List<Students> students) {
        return studentRepo.saveAll(students);
    }

}


