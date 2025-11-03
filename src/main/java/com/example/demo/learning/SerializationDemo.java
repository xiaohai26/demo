package com.example.demo.learning;

import java.io.*;

/**
 * Java序列化和反序列化演示
 * 
 * 演示内容：
 * 1. 对象序列化到文件
 * 2. 从文件反序列化对象
 * 3. 序列化注意事项
 */
public class SerializationDemo {
    
    public static void main(String[] args) {
        System.out.println("=== Java序列化和反序列化演示 ===");
        
        // 创建Person对象
        Person personToSave = new Person("David", 25, "david@example.com");
        System.out.println("原始对象: " + personToSave);
        
        // 序列化对象到文件
        serializeObjectToFile(personToSave, "person.dat");
        
        // 从文件反序列化对象
        Person restoredPerson = deserializeObjectFromFile("person.dat");
        if (restoredPerson != null) {
            System.out.println("反序列化后的对象: " + restoredPerson);
            restoredPerson.sayHello(); // 输出: Hello, David
        }
        
        // 演示序列化注意事项
        demonstrateSerializationNotes();
    }
    
    /**
     * 序列化对象到文件
     */
    public static void serializeObjectToFile(Object obj, String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(obj);
            System.out.println("✅ 对象已成功序列化到文件: " + filename);
        } catch (IOException e) {
            System.err.println("❌ 序列化失败: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * 从文件反序列化对象
     */
    public static Person deserializeObjectFromFile(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            Person restoredPerson = (Person) ois.readObject(); // 创建新对象
            System.out.println("✅ 对象已成功从文件反序列化: " + filename);
            return restoredPerson;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("❌ 反序列化失败: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * 从文件反序列化对象（通用版本）
     */
    public static Object deserializeObjectFromFileGeneric(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            Object restoredObject = ois.readObject(); // 创建新对象
            System.out.println("✅ 对象已成功从文件反序列化: " + filename);
            return restoredObject;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("❌ 反序列化失败: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    /**
     * 演示序列化注意事项
     */
    public static void demonstrateSerializationNotes() {
        System.out.println("\n=== 序列化注意事项 ===");
        
        // 1. 静态字段不会被序列化
        System.out.println("1. 静态字段不会被序列化");
        
        // 2. transient字段不会被序列化
        System.out.println("2. transient字段不会被序列化");
        
        // 3. 父类需要实现Serializable
        System.out.println("3. 父类需要实现Serializable接口");
        
        // 4. serialVersionUID的作用
        System.out.println("4. serialVersionUID用于版本控制");
        
        // 演示transient字段
        PersonWithTransient person = new PersonWithTransient("Alice", 30, "alice@example.com");
        System.out.println("原始对象: " + person);
        
        // 序列化
        serializeObjectToFile(person, "person_transient.dat");
        
        // 反序列化
        Object restoredObj = deserializeObjectFromFileGeneric("person_transient.dat");
        if (restoredObj instanceof PersonWithTransient) {
            PersonWithTransient restored = (PersonWithTransient) restoredObj;
            System.out.println("反序列化后: " + restored);
            System.out.println("注意: password字段为null，因为它是transient的");
        }
    }
}

// Person类已移动到独立的Person.java文件中

/**
 * 演示transient字段的Person类
 */
class PersonWithTransient implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String name;
    private int age;
    private transient String password; // transient字段不会被序列化
    
    public PersonWithTransient(String name, int age, String password) {
        this.name = name;
        this.age = age;
        this.password = password;
    }
    
    @Override
    public String toString() {
        return "PersonWithTransient{name='" + name + "', age=" + age + ", password='" + password + "'}";
    }
}

/**
 * 演示序列化版本控制的类
 */
class VersionedPerson implements Serializable {
    // 版本1
    private static final long serialVersionUID = 1L;
    
    private String name;
    private int age;
    
    public VersionedPerson(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    @Override
    public String toString() {
        return "VersionedPerson{name='" + name + "', age=" + age + "}";
    }
}
