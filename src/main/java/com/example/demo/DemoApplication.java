package com.example.demo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class DemoApplication {

    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");

        Student student = context.getBean("studentBean", Student.class);
        System.out.println("Loaded bean from XML ApplicationContext: " + student);
        
        // Call getId() to trigger the print statement
        int id = student.getId();
        System.out.println("Student ID: " + id);

        ((ClassPathXmlApplicationContext) context).registerShutdownHook();
    }

}
