package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.List;

public class CourseService {
    private CourseRepository courseRepository = new CourseRepository();

    public Course addCourse(String name, String description, int duration, boolean active) {
        int id = IdGenerator.getNextCourseId();
        Course course = new Course(id, name, description, duration, active);
        courseRepository.save(course);
        return course;
    }

    public List<Course> listCourses() {
        return courseRepository.findAll();
    }

    public Course findCourseById(int id) throws EntityNotFoundException {
        Course c = courseRepository.findById(id);
        if (c == null) throw new EntityNotFoundException("Course not found with ID: " + id);
        return c;
    }

    public void toggleCourseStatus(int id) throws EntityNotFoundException {
        Course c = findCourseById(id);
        c.setActive(!c.isActive());
    }
}
