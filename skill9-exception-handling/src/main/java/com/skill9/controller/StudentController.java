package com.skill9.controller;
import com.skill9.exception.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
public class StudentController {
    @GetMapping("/{id}")
    public String getStudent(@PathVariable String id) {
        try {
            int val = Integer.parseInt(id);
            if(val != 101) throw new StudentNotFoundException("Student ID " + val + " not found!");
            return "Student Found: Rohit Siva Kumar";
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Format error: Enter a numeric ID.");
        }
    }
}