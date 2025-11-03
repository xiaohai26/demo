package com.example.demo.learning;

import java.io.*;

/**
 * 文件输出流和对象输出流详细解释
 */
public class StreamExplanation {
    
    public static void main(String[] args) {
        System.out.println("=== 文件输出流 vs 对象输出流 ===");
        
        // 演示文件输出流
        demonstrateFileOutputStream();
        
        // 演示对象输出流
        demonstrateObjectOutputStream();
        
        // 对比两种流的区别
        compareStreams();
    }
    
    /**
     * 演示文件输出流 (FileOutputStream)
     */
    public static void demonstrateFileOutputStream() {
        System.out.println("\n--- 文件输出流 (FileOutputStream) ---");
        
        try {
            // 创建文件输出流
            FileOutputStream fos = new FileOutputStream("text.txt");
            
            // 只能写入字节数据
            String text = "Hello, 文件输出流!";
            byte[] bytes = text.getBytes("UTF-8"); // 将字符串转换为字节数组
            
            System.out.println("原始字符串: " + text);
            System.out.println("转换为字节数组: " + java.util.Arrays.toString(bytes));
            
            // 写入字节数据
            fos.write(bytes);
            fos.close();
            
            System.out.println("✅ 字节数据已写入 text.txt");
            
            // 读取文件验证
            FileInputStream fis = new FileInputStream("text.txt");
            byte[] readBytes = new byte[1024];
            int length = fis.read(readBytes);
            String readText = new String(readBytes, 0, length, "UTF-8");
            System.out.println("从文件读取的内容: " + readText);
            fis.close();
            
        } catch (IOException e) {
            System.err.println("❌ 文件输出流操作失败: " + e.getMessage());
        }
    }
    
    /**
     * 演示对象输出流 (ObjectOutputStream)
     */
    public static void demonstrateObjectOutputStream() {
        System.out.println("\n--- 对象输出流 (ObjectOutputStream) ---");
        
        try {
            // 创建对象输出流
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("object.dat"));
            
            // 可以直接写入Java对象
            Person person = new Person("张三", 25, "zhangsan@example.com");
            System.out.println("要序列化的对象: " + person);
            
            // 写入对象（自动序列化）
            oos.writeObject(person);
            oos.close();
            
            System.out.println("✅ 对象已序列化到 object.dat");
            
            // 反序列化验证
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream("object.dat"));
            Person restoredPerson = (Person) ois.readObject();
            System.out.println("反序列化的对象: " + restoredPerson);
            ois.close();
            
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("❌ 对象输出流操作失败: " + e.getMessage());
        }
    }
    
    /**
     * 对比两种流的区别
     */
    public static void compareStreams() {
        System.out.println("\n--- 两种流的对比 ---");
        
        System.out.println("📊 功能对比表:");
        System.out.println("┌─────────────────┬─────────────────┬─────────────────┐");
        System.out.println("│      特性       │   FileOutputStream │ ObjectOutputStream │");
        System.out.println("├─────────────────┼─────────────────┼─────────────────┤");
        System.out.println("│ 数据类型        │     字节数据      │    Java对象       │");
        System.out.println("│ 写入方法        │   write(byte[])  │  writeObject()  │");
        System.out.println("│ 文件格式        │     原始字节      │   序列化格式     │");
        System.out.println("│ 可读性          │     不可读       │     不可读       │");
        System.out.println("│ 跨平台性        │      良好        │      Java       │");
        System.out.println("│ 性能            │      很高        │      较高       │");
        System.out.println("│ 复杂度          │      简单        │      复杂       │");
        System.out.println("└─────────────────┴─────────────────┴─────────────────┘");
        
        System.out.println("\n🔍 详细说明:");
        
        System.out.println("\n1. FileOutputStream:");
        System.out.println("   - 只能处理字节数据");
        System.out.println("   - 需要手动将对象转换为字节");
        System.out.println("   - 文件内容是原始字节，不可直接阅读");
        System.out.println("   - 适合处理图片、音频、视频等二进制文件");
        
        System.out.println("\n2. ObjectOutputStream:");
        System.out.println("   - 可以直接处理Java对象");
        System.out.println("   - 自动进行序列化/反序列化");
        System.out.println("   - 文件内容是序列化格式，不可直接阅读");
        System.out.println("   - 适合保存和恢复Java对象状态");
        
        System.out.println("\n3. 关系:");
        System.out.println("   - ObjectOutputStream 内部使用 FileOutputStream");
        System.out.println("   - 这是装饰器模式的典型应用");
        System.out.println("   - ObjectOutputStream 增强了 FileOutputStream 的功能");
    }
}

// Person类已移动到独立的Person.java文件中
