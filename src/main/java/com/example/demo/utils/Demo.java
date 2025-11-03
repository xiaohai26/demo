package com.example.demo.utils;

public class Demo {

    public static void main(String[] args) {
        System.out.println("=== Anonymous Inner Class Demo ===");

        // Demo 1: Using interface
        System.out.println("\n1. Using interface:");
        Animal cat = new Animal() {
            private String name = "Xiao Bai";
            private int age = 3;

            @Override
            public void makeSound() {
                System.out.println(name + " says: Meow!");
            }

            @Override
            public void show() {
                System.out.println("This is a " + age + " year old cat named " + name);
            }
        };

        cat.makeSound();
        cat.show();

        // Demo 2: Using Runnable interface
        System.out.println("\n2. Using Runnable interface:");
        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("Anonymous thread is running...");
            }
        });
        thread.start();

        // Demo 3: Using Comparator interface
        System.out.println("\n3. Using Comparator interface:");
        java.util.List<String> names = java.util.Arrays.asList("Zhang", "Li", "Wang");

        java.util.Collections.sort(names, new java.util.Comparator<String>() {
            @Override
            public int compare(String s1, String s2) {
                return s1.compareTo(s2);
            }
        });

        System.out.println("Sorted names: " + names);

        // Demo 4: Using Object class
        System.out.println("\n4. Using Object class:");
        Object person = new Object() {
            private String name = "Anonymous User";

            @Override
            public String toString() {
                return "Anonymous object: " + name;
            }
        };

        System.out.println(person);
    }
}

// Define interface
interface Animal {
    void makeSound();
    void show();
}