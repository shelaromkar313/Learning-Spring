package com.example.annotations;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class BeanLifecycleAnnotation {

    private String name = "AnnotatedBean";
    private String version = "2.0.0";

    public BeanLifecycleAnnotation() {
        System.out.println("1. Constructor: BeanLifecycleAnnotation object is created");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        System.out.println("2. Setter: Setting name property");
        this.name = name;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        System.out.println("2. Setter: Setting version property");
        this.version = version;
    }

    @PostConstruct
    public void init() {
        System.out.println("3. @PostConstruct: Bean is initialized");
        System.out.println("   Bean name: " + name);
        System.out.println("   Bean version: " + version);
    }

    @PreDestroy
    public void cleanup() {
        System.out.println("4. @PreDestroy: Bean is being destroyed");
    }
}
