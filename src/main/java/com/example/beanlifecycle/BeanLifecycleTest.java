package com.example.beanlifecycle;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class BeanLifecycleTest {
    
    public static void main(String[] args) {
        System.out.println("===== Spring Bean Lifecycle Demo =====\n");
        
        // Load the XML configuration and create the application context
        ClassPathXmlApplicationContext context = 
            new ClassPathXmlApplicationContext("bean-lifecycle.xml");
        
        System.out.println("\n===== Bean Retrieved from Container =====");
        // Get the bean from the container
        Beanlifecycle bean = (Beanlifecycle) context.getBean("beanLifecycle");
        System.out.println("Bean Name: " + bean.getName());
        System.out.println("Bean Version: " + bean.getVersion());
        
        System.out.println("\n===== Closing Context =====");
        // Close the context - this triggers the destroy method
        context.close();
        
        System.out.println("\n===== Lifecycle Complete =====");
    }
}
