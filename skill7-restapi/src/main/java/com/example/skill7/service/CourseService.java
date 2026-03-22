package com.example.skill7.service;
import java.util.*;
import org.springframework.stereotype.Service;
import com.example.skill7.model.Course;
@Service
public class CourseService {
    List<Course> courses = new ArrayList<>();
    public Course addCourse(Course c){
        courses.add(c);
        return c;
    }
    public List<Course> getCourses(){
        return courses;
    }
    public Course getCourse(int id){
        for(Course c:courses){
            if(c.getCourseId()==id)
                return c;
        }
        return null;
    }
    public Course updateCourse(int id, Course course){
        for(Course c:courses){
            if(c.getCourseId()==id){
                c.setTitle(course.getTitle());
                c.setDuration(course.getDuration());
                c.setFee(course.getFee());
                return c;
            }
        }
        return null;
    }
    public boolean deleteCourse(int id){
        return courses.removeIf(c -> c.getCourseId()==id);
    }
    public List<Course> searchByTitle(String title){
        List<Course> result=new ArrayList<>();
        for(Course c:courses){
            if(c.getTitle().toLowerCase().contains(title.toLowerCase()))
                result.add(c);
        }
        return result;
    }
}