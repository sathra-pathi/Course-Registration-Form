package com.example.coursereg.service;

import com.example.coursereg.model.Course;
import com.example.coursereg.model.Courseregister;
import com.example.coursereg.repository.CourseRepository;
import com.example.coursereg.repository.Courseregiter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Courseservice {
    @Autowired
    CourseRepository courseRepository;
    @Autowired
    Courseregiter courseregiter;

    public List<Course> availablecourse() {
        return courseRepository.findAll();
    }

    public List<Courseregister> enrolledstud() {
        return courseregiter.findAll();
    }

    public void courserej(String name, String email, String coursename) {
        Courseregister courseregister=new Courseregister(name,email,coursename);
        courseregiter.save(courseregister);
    }
}
