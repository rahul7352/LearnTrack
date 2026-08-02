## Project Summary

LearnTrack is a console-based Java application designed to demonstrate core Object-Oriented Programming (OOP) principles and clean coding practices in a practical, menu-driven system. The project simulates a simple learning management platform where users can manage Students, Courses, and Enrollments entirely in memory using ArrayLists.

Key highlights:
- **Encapsulation**: Private fields with public getters/setters across all entities.
- **Inheritance & Polymorphism**: `Student` and `Trainer` extend `Person`, overriding methods like `getDisplayName()`.
- **Static Utilities**: `IdGenerator` ensures unique IDs for Students, Courses, and Enrollments.
- **Exception Handling**: Custom exceptions (`EntityNotFoundException`, `InvalidInputException`) provide clear, user-friendly error messages.
- **Layered Architecture**: Entities, repositories, services, and UI are separated for maintainability.
- **Menu-Driven UI**: `Main.java` offers a simple console interface for adding, viewing, searching, and updating records.

This project balances academic requirements with real-world design patterns, making it both a learning exercise and a foundation for more advanced applications.

## How to Compile and Run
1. Navigate to the project root folder.
2. Compile:
   ```bash
   javac -d bin src/com/airtribe/learntrack/**/*.java
3. Run:
   ```bash
   java -cp bin com.airtribe.learntrack.ui.Main
   ```

## Project Structure
1. entity/ → Core data models

2. repository/ → In-memory storage

3. service/ → Business logic

4. ui/Main.java → Menu-driven console UI

5. exception/ → Custom exceptions

6. util/ → Helpers (IdGenerator, InputValidator)

7. constants/ → Menu options, app constants

8. enums/ → Fixed states (EnrollmentStatus, CourseStatus)

9. docs/ → Documentation notes

## Class Diagram
```
class Person {
- int id
- String firstName
- String lastName
- String email
+ String getDisplayName()
}

```
```
 class Student {
     - String batch
     - boolean active
     + getDisplayName()
 }
 ```
```
class Course {
     - int id
     - String courseName
     - String description
     - int durationInWeeks
     - boolean active
}
```
```
class Enrollment {
  - int id
  - int studentId
  - int courseId
  - LocalDate enrollmentDate
  - EnrollmentStatus status
}
```
```
Person <|-- Student
Student "1" --> "many" Enrollment
Course "1" --> "many" Enrollment
```
```
class StudentRepository
class CourseRepository
class EnrollmentRepository
```
```
class StudentService
class CourseService
class EnrollmentService
```
```
StudentService --> StudentRepository
CourseService --> CourseRepository
EnrollmentService --> EnrollmentRepository
```
