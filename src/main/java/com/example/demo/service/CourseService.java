package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Course;

@Service
public class CourseService {

    private List<Course> courses = new ArrayList<>();

    // Add Course
    public Course addCourse(Course course) {
        courses.add(course);
        return course;
    }

    // Get All Courses
    public List<Course> getAllCourses() {
        return courses;
    }

    // Update Course
    public Course updateCourse(int id, Course course) {

        for (Course c : courses) {
            if (c.getCourseId() == id) {

                c.setTitle(course.getTitle());
                c.setDuration(course.getDuration());
                c.setFee(course.getFee());

                return c;
            }
        }

        return null;
    }

    // Delete Course
    public boolean deleteCourse(int id) {

        for (Course c : courses) {
            if (c.getCourseId() == id) {
                courses.remove(c);
                return true;
            }
        }

        return false;
    }

    // Search Course
    public List<Course> searchCourse(String title) {

        List<Course> result = new ArrayList<>();

        for (Course c : courses) {

            if (c.getTitle().toLowerCase().contains(title.toLowerCase())) {
                result.add(c);
            }

        }

        return result;
    }
}