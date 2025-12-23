package com.example.CourseRegSys.service;

import com.example.CourseRegSys.model.CourseReg;
import com.example.CourseRegSys.repository.CourseRegRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseRegService {
    @Autowired
    CourseRegRepository crr;
    public List<CourseReg> getCoursereg(){
        return crr.findAll();
    }

    public void addCoursereg(CourseReg ctur){
        crr.save(ctur);
    }

}