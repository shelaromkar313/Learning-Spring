package com.example.beanlifecycle;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class Beanlifecycle implements InitializingBean, DisposableBean {
    private String name;
    private String version;
    
    public Beanlifecycle() {
        System.out.println("1. Constructor: Beanlifecycle object is created");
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
    
    @Override
    public void afterPropertiesSet() {
        System.out.println("3. afterPropertiesSet(): Bean initialization callback");
        System.out.println("   Bean name: " + name);
        System.out.println("   Bean version: " + version);
    }
    
    @Override
    public void destroy() {
        System.out.println("4. destroy(): Bean destruction callback");
    }
}
