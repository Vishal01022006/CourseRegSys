package com.example.CourseRegSys.repository;

import com.example.CourseRegSys.model.CourseReg;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface CourseRegRepository extends JpaRepository<CourseReg,Integer> {

}
