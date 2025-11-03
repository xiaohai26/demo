package com.example.demo.utils;

public class Student {

    private String id;
    @Excel(order = 2)
    private String name;
    @Excel(order = 1)
    private String age;


    public Student() {
    }
    public Student(String name, String age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }
}
