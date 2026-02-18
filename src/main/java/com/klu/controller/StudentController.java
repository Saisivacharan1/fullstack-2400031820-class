package com.klu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.model.Student;
import com.klu.service.StudentService;

@RestController
@RequestMapping("/api")
public class StudentController {

    @Autowired
    private StudentService service;

    // Welcome message
    @GetMapping("/greet")
    public String getWelcomemessage() {
        return service.getWelcomemessage();
    }

    // Create student
    @PostMapping("student/add")
    public Student addStudent(@RequestBody Student student) {
        return service.createStudent(student);
    }

    // Get student by id
    @GetMapping("student/{id}")
    public Student getStudentById(@PathVariable int id) {
        return service.getStudenmtByid(id);
    }

    // Get all students
    @GetMapping("students")
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }

    // Update student
    @PutMapping("student/update/{id}")
    public Student updateStudent(@PathVariable int id,
                                 @RequestBody Student student) {
        return service.updateStudent(id, student);
    }

    // Delete student
    @DeleteMapping("student/delete/{id}")
    public String deleteStudent(@PathVariable int id) {
        return service.deleteStudent(id);
    }
    

    // Search student
    @GetMapping("student/search")
    public List<Student> searchStudent(@RequestParam(required = false) String name,
                                       @RequestParam(required = false) String course) {
        return service.searchStudent(name, course);
        
    }
}
