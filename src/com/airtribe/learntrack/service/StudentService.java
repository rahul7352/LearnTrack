package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.List;

public class StudentService {
    private StudentRepository studentRepository = new StudentRepository();

    public Student addStudent(String firstName, String lastName, String email, String batch, boolean active) {
        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName, lastName, email, batch, active);
        studentRepository.save(student);
        return student;
    }

    public List<Student> listStudents() {
        return studentRepository.findAll();
    }

    public Student findStudentById(int id) throws EntityNotFoundException {
        Student s = studentRepository.findById(id);
        if (s == null) throw new EntityNotFoundException("Student not found with ID: " + id);
        return s;
    }

    public void deactivateStudent(int id) throws EntityNotFoundException {
        Student s = findStudentById(id);
        s.setActive(false);
    }
}
