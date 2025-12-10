package com.example.coursereg.controller;

import com.example.coursereg.model.Course;
import com.example.coursereg.model.Courseregister;
import com.example.coursereg.service.Courseservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500/")
public class Coursecontroller {
    @Autowired
    Courseservice courseservice;
    @GetMapping("/courses")
    public List<Course> getcourse(){
        return courseservice.availablecourse();
    }
    @GetMapping("courses/enrolled")
    public List<Courseregister>enrolledstud(){
        return courseservice.enrolledstud();
    }
    @PostMapping("/courses/register")
    public String courserej(@RequestParam("name")String name,
                            @RequestParam("email")String email,
                            @RequestParam("coursename")String coursename){
            courseservice.courserej(name,email,coursename);
            return "course registerd..! for "+coursename;
    }
}
