package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.util.IdGenerator;

import java.time.LocalDate;
import java.util.List;

public class EnrollmentService {
    private EnrollmentRepository enrollmentRepository = new EnrollmentRepository();

    public Enrollment enrollStudent(int studentId, int courseId, LocalDate date) {
        int id = IdGenerator.getNextEnrollmentId();
        Enrollment e = new Enrollment(id, studentId, courseId, date, EnrollmentStatus.ACTIVE);
        enrollmentRepository.save(e);
        return e;
    }

    public List<Enrollment> getEnrollmentsByStudent(int studentId) {
        return enrollmentRepository.findByStudentId(studentId);
    }

    public void updateEnrollmentStatus(int enrollmentId, EnrollmentStatus newStatus) throws EntityNotFoundException {
        Enrollment e = enrollmentRepository.findById(enrollmentId);
        if (e == null) throw new EntityNotFoundException("Enrollment not found with ID: " + enrollmentId);
        e.setStatus(newStatus);
    }

    public List<Enrollment> listEnrollments() {
        return enrollmentRepository.findAll();
    }
}
