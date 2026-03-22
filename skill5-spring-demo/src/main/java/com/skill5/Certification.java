package com.skill5;
import org.springframework.stereotype.Component;

@Component
public class Certification {
    private int id = 501;
    private String name = "Java Certification";
    private String dateOfCompletion = "14-03-2026";

    @Override
    public String toString() {
        return "Certification [ID=" + id + ", Name=" + name + ", Date=" + dateOfCompletion + "]";
    }
}