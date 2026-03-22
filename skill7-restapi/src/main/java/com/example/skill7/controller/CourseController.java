package com.example.skill7.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.example.skill7.model.Course;
import com.example.skill7.service.CourseService;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    CourseService service;

    @PostMapping
    public ResponseEntity<?> addCourse(@RequestBody Course course){

        service.addCourse(course);
        return new ResponseEntity<>("Course Added Successfully", HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Course>> getCourses(){

        return new ResponseEntity<>(service.getCourses(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCourse(@PathVariable int id){

        Course c = service.getCourse(id);

        if(c!=null)
            return new ResponseEntity<>(c,HttpStatus.OK);

        return new ResponseEntity<>("Course Not Found",HttpStatus.NOT_FOUND);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable int id,@RequestBody Course course){

        Course updated = service.updateCourse(id,course);

        if(updated!=null)
            return new ResponseEntity<>("Course Updated",HttpStatus.OK);

        return new ResponseEntity<>("Course Not Found",HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable int id){

        boolean deleted = service.deleteCourse(id);

        if(deleted)
            return new ResponseEntity<>("Course Deleted",HttpStatus.OK);

        return new ResponseEntity<>("Course Not Found",HttpStatus.NOT_FOUND);
    }

    @GetMapping("/search/{title}")
    public ResponseEntity<?> searchCourse(@PathVariable String title){

        List<Course> list = service.searchByTitle(title);

        if(list.isEmpty())
            return new ResponseEntity<>("No Course Found",HttpStatus.NOT_FOUND);

        return new ResponseEntity<>(list,HttpStatus.OK);
    }
}