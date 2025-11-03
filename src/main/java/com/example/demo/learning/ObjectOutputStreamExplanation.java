package com.example.demo.learning;

import java.io.*;

/**
 * ObjectOutputStream 详细解释演示
 */
public class ObjectOutputStreamExplanation {
    
    public static void main(String[] args) {
        System.out.println("=== ObjectOutputStream 详细解释 ===");
        
        // 创建要序列化的对象
        Person person = new Person("张三", 28, "zhangsan@example.com");
        System.out.println("原始对象: " + person);
        
        // 详细解释 ObjectOutputStream 的使用
        explainObjectOutputStream(person);
        
        // 演示不同的构造方式
        demonstrateDifferentWays();
    }
    
    /**
     * 详细解释 ObjectOutputStream 的使用
     */
    public static void explainObjectOutputStream(Person person) {
        System.out.println("\n--- 详细解释 ObjectOutputStream ---");
        
        try {
            // 步骤1: 创建文件输出流
            System.out.println("步骤1: 创建 FileOutputStream");
            FileOutputStream fos = new FileOutputStream("person.dat");
            System.out.println("   - FileOutputStream 负责向文件写入原始字节数据");
            System.out.println("   - 文件 'person.dat' 会被创建（如果不存在）");
            
            // 步骤2: 创建对象输出流
            System.out.println("\n步骤2: 创建 ObjectOutputStream");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            System.out.println("   - ObjectOutputStream 负责将Java对象转换为字节流");
            System.out.println("   - 它包装了 FileOutputStream，形成装饰器模式");
            
            // 步骤3: 写入对象
            System.out.println("\n步骤3: 写入对象到文件");
            oos.writeObject(person);
            System.out.println("   - writeObject() 方法执行序列化过程");
            System.out.println("   - 对象被转换为字节流并写入文件");
            
            // 步骤4: 关闭流
            System.out.println("\n步骤4: 关闭流");
            oos.close(); // 这会自动关闭底层的 FileOutputStream
            System.out.println("   - 关闭 ObjectOutputStream 会自动关闭 FileOutputStream");
            System.out.println("   - 确保所有数据都被写入文件");
            
            System.out.println("\n✅ 序列化完成！");
            
        } catch (IOException e) {
            System.err.println("❌ 序列化失败: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * 演示不同的构造方式
     */
    public static void demonstrateDifferentWays() {
        System.out.println("\n--- 不同的 ObjectOutputStream 构造方式 ---");
        
        Person person = new Person("李四", 30, "lisi@example.com");
        
        // 方式1: 分步创建（推荐用于理解）
        System.out.println("\n方式1: 分步创建");
        try {
            FileOutputStream fos = new FileOutputStream("person1.dat");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(person);
            oos.close();
            System.out.println("✅ 方式1完成");
        } catch (IOException e) {
            System.err.println("❌ 方式1失败: " + e.getMessage());
        }
        
        // 方式2: 链式创建（常用）
        System.out.println("\n方式2: 链式创建");
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("person2.dat"));
            oos.writeObject(person);
            oos.close();
            System.out.println("✅ 方式2完成");
        } catch (IOException e) {
            System.err.println("❌ 方式2失败: " + e.getMessage());
        }
        
        // 方式3: 使用try-with-resources（推荐）
        System.out.println("\n方式3: try-with-resources（推荐）");
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("person3.dat"))) {
            oos.writeObject(person);
            System.out.println("✅ 方式3完成");
            // 自动关闭，无需手动调用 close()
        } catch (IOException e) {
            System.err.println("❌ 方式3失败: " + e.getMessage());
        }
        
        // 验证文件是否创建成功
        System.out.println("\n--- 验证文件创建 ---");
        File[] files = {new File("person1.dat"), new File("person2.dat"), new File("person3.dat")};
        for (File file : files) {
            if (file.exists()) {
                System.out.println("✅ " + file.getName() + " 存在，大小: " + file.length() + " 字节");
            } else {
                System.out.println("❌ " + file.getName() + " 不存在");
            }
        }
    }
}

// Person类已移动到独立的Person.java文件中
