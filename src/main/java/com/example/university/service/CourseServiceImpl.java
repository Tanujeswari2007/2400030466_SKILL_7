package com.example.university.service;

import com.example.university.model.Course;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class CourseServiceImpl implements CourseService {

    private final Map<Integer, Course> courseRepo = new HashMap<>();

    @Override
    public Course addCourse(Course course) {
        courseRepo.put(course.getCourseId(), course);
        return course;
    }

    @Override
    public Course updateCourse(int id, Course course) {
        if (courseRepo.containsKey(id)) {
            course.setCourseId(id);
            courseRepo.put(id, course);
            return course;
        }
        return null;
    }

    @Override
    public boolean deleteCourse(int id) {
        return courseRepo.remove(id) != null;
    }

    @Override
    public Course getCourseById(int id) {
        return courseRepo.get(id);
    }

    @Override
    public List<Course> getAllCourses() {
        return new ArrayList<>(courseRepo.values());
    }
}
