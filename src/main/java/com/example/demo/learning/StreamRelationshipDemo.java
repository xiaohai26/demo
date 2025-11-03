package com.example.demo.learning;

import java.io.*;

/**
 * ObjectOutputStream 内部使用 FileOutputStream 的详细演示
 */
public class StreamRelationshipDemo {
    
    public static void main(String[] args) {
        System.out.println("=== ObjectOutputStream 内部使用 FileOutputStream ===");
        
        // 演示1: 直接使用 FileOutputStream
        demonstrateFileOutputStream();
        
        // 演示2: ObjectOutputStream 包装 FileOutputStream
        demonstrateObjectOutputStream();
        
        // 演示3: 展示内部关系
        demonstrateInternalRelationship();
    }
    
    /**
     * 演示直接使用 FileOutputStream
     */
    public static void demonstrateFileOutputStream() {
        System.out.println("\n--- 直接使用 FileOutputStream ---");
        
        try {
            // 直接创建文件输出流
            FileOutputStream fos = new FileOutputStream("direct.dat");
            
            // 只能写入字节数据
            String text = "Hello FileOutputStream";
            byte[] bytes = text.getBytes("UTF-8");
            
            System.out.println("写入字节数据: " + java.util.Arrays.toString(bytes));
            fos.write(bytes);
            fos.close();
            
            System.out.println("✅ FileOutputStream 直接写入完成");
            
        } catch (IOException e) {
            System.err.println("❌ FileOutputStream 操作失败: " + e.getMessage());
        }
    }
    
    /**
     * 演示 ObjectOutputStream 包装 FileOutputStream
     */
    public static void demonstrateObjectOutputStream() {
        System.out.println("\n--- ObjectOutputStream 包装 FileOutputStream ---");
        
        try {
            // 方式1: 分步创建（展示内部关系）
            System.out.println("方式1: 分步创建");
            FileOutputStream fos = new FileOutputStream("wrapped.dat");
            System.out.println("  1. 创建 FileOutputStream: " + fos.getClass().getName());
            
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            System.out.println("  2. 创建 ObjectOutputStream: " + oos.getClass().getName());
            System.out.println("  3. ObjectOutputStream 内部持有 FileOutputStream 的引用");
            
            // 写入对象
            Person person = new Person("测试用户", 25, "test@example.com");
            oos.writeObject(person);
            System.out.println("  4. writeObject() 调用内部 FileOutputStream 的 write() 方法");
            
            oos.close();
            System.out.println("✅ ObjectOutputStream 包装方式完成");
            
        } catch (IOException e) {
            System.err.println("❌ ObjectOutputStream 操作失败: " + e.getMessage());
        }
    }
    
    /**
     * 演示内部关系
     */
    public static void demonstrateInternalRelationship() {
        System.out.println("\n--- 内部关系详解 ---");
        
        try {
            // 创建文件输出流
            FileOutputStream fos = new FileOutputStream("relationship.dat");
            
            // 创建对象输出流，传入文件输出流
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            
            System.out.println("📊 流的关系图:");
            System.out.println("┌─────────────────┐    ┌─────────────────┐");
            System.out.println("│ ObjectOutputStream│    │ FileOutputStream │");
            System.out.println("│                 │    │                 │");
            System.out.println("│ - 序列化对象     │───▶│ - 写入字节数据   │");
            System.out.println("│ - writeObject() │    │ - write(byte[]) │");
            System.out.println("│ - 装饰器模式     │    │ - 基础功能      │");
            System.out.println("└─────────────────┘    └─────────────────┘");
            System.out.println("         │                       │");
            System.out.println("         └───────────────────────┘");
            System.out.println("                    │");
            System.out.println("                    ▼");
            System.out.println("            ┌─────────────────┐");
            System.out.println("            │   relationship.dat │");
            System.out.println("            │   (文件)          │");
            System.out.println("            └─────────────────┘");
            
            // 写入数据
            Person person = new Person("关系演示", 30, "demo@example.com");
            oos.writeObject(person);
            
            System.out.println("\n🔄 数据流程:");
            System.out.println("1. Person对象 → ObjectOutputStream.writeObject()");
            System.out.println("2. ObjectOutputStream 将对象序列化为字节数组");
            System.out.println("3. ObjectOutputStream 调用内部 FileOutputStream.write()");
            System.out.println("4. FileOutputStream 将字节写入文件");
            
            oos.close();
            
            // 验证文件
            File file = new File("relationship.dat");
            System.out.println("\n📁 文件信息:");
            System.out.println("文件名: " + file.getName());
            System.out.println("文件大小: " + file.length() + " 字节");
            System.out.println("文件存在: " + file.exists());
            
        } catch (IOException e) {
            System.err.println("❌ 演示失败: " + e.getMessage());
        }
    }
}

/**
 * 自定义输出流，展示装饰器模式
 */
class CustomOutputStream extends OutputStream {
    private OutputStream wrappedStream;
    
    public CustomOutputStream(OutputStream wrappedStream) {
        this.wrappedStream = wrappedStream;
    }
    
    @Override
    public void write(int b) throws IOException {
        System.out.println("CustomOutputStream: 装饰器模式 - 在写入前添加日志");
        wrappedStream.write(b);
    }
    
    @Override
    public void close() throws IOException {
        System.out.println("CustomOutputStream: 关闭装饰器");
        wrappedStream.close();
    }
}
