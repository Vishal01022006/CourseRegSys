package com.example.CourseRegSys.controller;

import com.example.CourseRegSys.model.Course;
import com.example.CourseRegSys.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/Courses")
public class CourseController {

    @Autowired
    private CourseService c;

    @GetMapping
    public List<Course> getAllCourse() {
        return c.getAllCourse();
    }

    @PostMapping
    public String addCourse(@RequestBody Course cre) {
        c.addCourses(cre);
        return "COURSE ADDED";
    }

    @GetMapping("/{CourseId}")
    public Course getCourseById(@PathVariable int CourseId) {
        return c.getCourseById(CourseId);
    }

    @PutMapping
    public String updateCourse(@RequestBody Course cre) {
        c.updateCourse(cre);
        return "COURSE UPDATED";
    }

    @DeleteMapping("/{CourseId}")
    public String deleteCourse(@PathVariable int CourseId) {
        c.deleteCourse(CourseId);
        return "COURSE DELETED";
    }
}
