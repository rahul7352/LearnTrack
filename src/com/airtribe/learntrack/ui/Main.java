package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.entity.*;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.*;
import com.airtribe.learntrack.util.InputValidator;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    private static StudentService studentService = new StudentService();
    private static CourseService courseService = new CourseService();
    private static EnrollmentService enrollmentService = new EnrollmentService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean exit = false;

        while (!exit) {
            printMenu();
            int choice = readInt("Enter choice: ");

            switch (choice) {
                case MenuOptions.ADD_STUDENT -> addStudent();
                case MenuOptions.VIEW_STUDENTS -> listStudents();
                case MenuOptions.SEARCH_STUDENT -> searchStudent();
                case MenuOptions.DEACTIVATE_STUDENT -> deactivateStudent();
                case MenuOptions.ADD_COURSE -> addCourse();
                case MenuOptions.VIEW_COURSES -> listCourses();
                case MenuOptions.ACTIVATE_OR_DEACTIVATE_COURSE -> activateOrDeactivateCourse();
                case MenuOptions.ENROLL_STUDENT -> enrollStudent();
                case MenuOptions.VIEW_ENROLLMENTS -> viewEnrollmentsForStudent();
                case MenuOptions.UPDATE_ENROLLMENT -> updateEnrollmentStatus();
                case MenuOptions.EXIT -> exit = true;
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
        System.out.println("Exiting application...");
    }

    private static void printMenu() {
        System.out.println("\n=== LearnTrack Menu ===");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Deactivate Student");
        System.out.println("5. Add Course");
        System.out.println("6. View All Courses");
        System.out.println("7. Activate/Deactivate Course");
        System.out.println("8. Enroll Student in Course");
        System.out.println("9. View Enrollments for Student");
        System.out.println("10. Update Enrollment Status");
        System.out.println("0. Exit");
    }

    // === Student Management ===
    private static void addStudent() {
        try {
            String firstName = InputValidator.validateNonEmpty(readString("First Name: "), "First Name");
            String lastName = InputValidator.validateNonEmpty(readString("Last Name: "), "Last Name");
            String email = InputValidator.validateEmail(readString("Email: "));
            String batch = InputValidator.validateNonEmpty(readString("Batch: "), "Batch");
            boolean active = true;

            Student student = studentService.addStudent(firstName, lastName, email, batch, active);
            System.out.println("Student added with ID: " + student.getId());
        } catch (InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void listStudents() {
        for (Student s : studentService.listStudents()) {
            System.out.println(s.getDisplayName() + " | Email: " + s.getEmail() + " | Active: " + s.isActive());
        }
    }

    private static void searchStudent() {
        int id = readInt("Enter Student ID: ");
        if (id == -1) return;

        try {
            Student s = studentService.findStudentById(id);
            System.out.println("Found: " + s.getDisplayName() + " | Email: " + s.getEmail());
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deactivateStudent() {
        int id = readInt("Enter Student ID: ");
        if (id == -1) return;

        try {
            studentService.deactivateStudent(id);
            System.out.println("Student deactivated (active = false).");
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // === Course Management ===
    private static void addCourse() {
        try {
            String name = InputValidator.validateNonEmpty(readString("Course Name: "), "Course Name");
            String desc = InputValidator.validateNonEmpty(readString("Description: "), "Description");
            int duration = InputValidator.validatePositiveInt(readInt("Duration (weeks): "), "Duration");
            boolean active = true;

            Course course = courseService.addCourse(name, desc, duration, active);
            System.out.println("Course added with ID: " + course.getId());
        } catch (InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void listCourses() {
        for (Course c : courseService.listCourses()) {
            System.out.println(c.getCourseName() + " | Duration: " + c.getDurationInWeeks() + " | Active: " + c.isActive());
        }
    }

    private static void activateOrDeactivateCourse() {
        int id = readInt("Enter Course ID: ");
        if (id == -1) return;

        try {
            courseService.toggleCourseStatus(id);
            System.out.println("Course status updated.");
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // === Enrollment Management ===
    private static void enrollStudent() {
        int studentId = readInt("Enter Student ID: ");
        int courseId = readInt("Enter Course ID: ");
        if (studentId == -1 || courseId == -1) return;

        Enrollment e = enrollmentService.enrollStudent(studentId, courseId, LocalDate.now());
        System.out.println("Enrollment created with ID: " + e.getId());
    }

    private static void viewEnrollmentsForStudent() {
        int studentId = readInt("Enter Student ID: ");
        if (studentId == -1) return;

        for (Enrollment e : enrollmentService.getEnrollmentsByStudent(studentId)) {
            System.out.println("Enrollment ID: " + e.getId() + " | Course ID: " + e.getCourseId() + " | Status: " + e.getStatus());
        }
    }

    private static void updateEnrollmentStatus() {
        int enrollmentId = readInt("Enter Enrollment ID: ");
        if (enrollmentId == -1) return;

        String statusInput = readString("Enter new status (ACTIVE/COMPLETED/CANCELLED): ");
        try {
            String validatedStatus = InputValidator.validateStatus(statusInput);
            enrollmentService.updateEnrollmentStatus(enrollmentId, EnrollmentStatus.valueOf(validatedStatus));
            System.out.println("Enrollment status updated.");
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // === Helper Methods ===
    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number entered. Please try again.");
            return -1;
        }
    }
}