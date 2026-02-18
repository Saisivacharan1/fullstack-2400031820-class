package com.klu.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.klu.model.Student;
import com.klu.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {

    private List<Student> stdLst = new ArrayList<>();

    // Welcome message
    @Override
    public String getWelcomemessage() {
        return "Welcome to student MVC application";
    }

    // Create student
    @Override
    public Student createStudent(Student student) {
        stdLst.add(student);
        return student;
    }

    // Read - get by ID
    @Override
    public Student getStudenmtByid(int id) {
        for (Student s : stdLst) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    // Get all students
    @Override
    public List<Student> getAllStudents() {
        return stdLst;
    }

    // Update student
    @Override
    public Student updateStudent(int id, Student student) {
        for (int i = 0; i < stdLst.size(); i++) {
            if (stdLst.get(i).getId() == id) {
                stdLst.set(i, student);
                return student;
            }
        }
        return null;
    }

    // Delete student
    @Override
    public String deleteStudent(int id) {
        for (Student s : stdLst) {
            if (s.getId() == id) {
                stdLst.remove(s);
                return "Student deleted successfully";
            }
        }
        return "Student not found";
    }

    // Search student
    @Override
    public List<Student> searchStudent(String name, String course) {
        List<Student> result = new ArrayList<>();
        for (Student s : stdLst) {
            if ((name == null || s.getName().equalsIgnoreCase(name)) &&
                (course == null || s.getCourse().equalsIgnoreCase(course))) {
                result.add(s);
            }
        }
        return result;
    }
}
