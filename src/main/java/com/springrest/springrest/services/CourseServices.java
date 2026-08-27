package com.springrest.springrest.services;

import com.springrest.springrest.getcourses.Course;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class CourseServices  implements services{
    List<Course> list;

    public CourseServices() {
        list=new ArrayList<>();
        list.add(new Course(24555,"kissu","this is my name"));
        list.add(new Course(4588,"chikku","this is my fav name "));
        list.add(new Course(7899,"heheh","this is the sound I make when I laugh"));
        list.add(new Course(45,"byeeee","this one we say when we want to leave with a smile"));

    }

    @Override
    public List<Course> getCourses() {
        return list;
    }
}
