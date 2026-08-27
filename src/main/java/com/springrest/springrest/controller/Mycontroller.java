package com.springrest.springrest.controller;


import com.springrest.springrest.getcourses.Course;
import com.springrest.springrest.services.services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class Mycontroller {
    @Autowired
    private services Services;
    @GetMapping("/home")
      public String home(){
        return "this is  home page";
    }
    @GetMapping("/courses")
    public List<Course> getCourses(){
        return this.Services.getCourses();
    }

}
