package com.example.CourseRegSys.controller;

import com.example.CourseRegSys.model.CourseReg;
import com.example.CourseRegSys.service.CourseRegService;
import com.example.CourseRegSys.model.CourseReg;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CourseRegController {
    @Autowired
    CourseRegService crService;
    @GetMapping("/registry")
    public List<CourseReg> getCoursereg(){
        return crService.getCoursereg();
    }

    @PostMapping("/registry")
    public String addcourseRegistry(@RequestBody CourseReg ctur){
        crService.addCoursereg(ctur);
        return "added";
    }
}