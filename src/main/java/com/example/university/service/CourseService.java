package com.example.university.service;

import com.example.university.model.Course;
import java.util.List;

public interface CourseService {
    Course addCourse(Course course);
    Course updateCourse(int id, Course course);
    boolean deleteCourse(int id);
    Course getCourseById(int id);
    List<Course> getAllCourses();
}
