package com.example.annotations;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class BeanLifecycleAnnotationTest {

    public static void main(String[] args) {
        System.out.println("===== Spring Annotation-Based Bean Lifecycle Demo =====\n");

        try (AnnotationConfigApplicationContext context =
                 new AnnotationConfigApplicationContext(AnnotationLifecycleConfig.class)) {

            System.out.println("\n===== Bean Retrieved from Container =====");
            BeanLifecycleAnnotation bean = context.getBean(BeanLifecycleAnnotation.class);
            System.out.println("Bean Name: " + bean.getName());
            System.out.println("Bean Version: " + bean.getVersion());
        }

        System.out.println("\n===== Lifecycle Complete =====");
    }
}
