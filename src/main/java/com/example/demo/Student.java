package com.example.demo;

public class Student {

    private int id;
    private String name;

    public Student() {
    }

    public int getId() {
      System.out.println("Omkar Shelar");
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "'}";
    }
}
