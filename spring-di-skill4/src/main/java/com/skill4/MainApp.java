package com.skill4;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        // XML Config Test
        ApplicationContext xmlContext = new ClassPathXmlApplicationContext("applicationContext.xml");
        Student s1 = (Student) xmlContext.getBean("studentXml");
        System.out.println("XML Injection: " + s1);

        // Annotation Config Test
        ApplicationContext annContext = new AnnotationConfigApplicationContext(AppConfig.class);
        Student s2 = (Student) annContext.getBean("studentAnnotation");
        System.out.println("Annotation Injection: " + s2);
    }
}