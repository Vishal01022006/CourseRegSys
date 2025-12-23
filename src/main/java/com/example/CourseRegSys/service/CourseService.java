package com.example.CourseRegSys.service;

import com.example.CourseRegSys.model.Course;
import com.example.CourseRegSys.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    @Autowired

    CourseRepository cr;

    public List<Course> getAllCourse(){
        return cr.findAll();
    }

    public void addCourses(Course cre){
        cr.save(cre);
    }

    public Course getCourseById(int CourseId){
        return cr.findById(CourseId).orElse(new Course());
    }

    public void updateCourse(Course cre){
        cr.save(cre);
    }

    public void deleteCourse(int CourseId){
        cr.deleteById(CourseId);
    }

    public void deleteAllCourse(int CourseId){
        cr.deleteById(CourseId);
    }
}
