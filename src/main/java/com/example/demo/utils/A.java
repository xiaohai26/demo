package com.example.demo.utils;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.function.*;

/**
 * 匿名内部类和Lambda表达式综合示例
 */
public class A {
    
    public static void main(String[] args) {
        System.out.println("=== Lambda表达式演示 ===\n");
        
        // 1. 使用Lambda表达式实现Runnable接口
        // 传统方式：
        Runnable runnable = new Runnable(){
            @Override
            public void run() {
                System.out.println("传统匿名内部类实现Runnable");
            }
        };
        runnable.run();
        //lambda实现
        Runnable runnable1 = ()-> System.out.println("Lambda表达式实现Runnable");
        runnable1.run();
        
        // 2. 使用Lambda表达式实现函数式接口（只有一个抽象方法的接口）
        // 自定义函数式接口示例
        Calculator add = (a, b) -> a + b;
        Calculator multiply = (a, b) -> a * b;
        System.out.println("2 + 3 = " + add.calculate(2, 3));
        System.out.println("2 * 3 = " + multiply.calculate(2, 3));
        
        // 3. Java内置函数式接口示例
        // Predicate<T>: 接收一个输入参数，返回一个布尔值结果
        Predicate<Integer> isEven = n -> n % 2 == 0;
        System.out.println("4是偶数吗？" + isEven.test(4));
        System.out.println("5是偶数吗？" + isEven.test(5));
        
        // Function<T, R>: 接收一个输入参数，返回一个结果
        Function<String, Integer> lengthFunction = s -> s.length();
        System.out.println("\"Hello\"的长度是：" + lengthFunction.apply("Hello"));
        
        // Consumer<T>: 接收一个输入参数，无返回值
        Consumer<String> printer = s -> System.out.println("打印：" + s);
        printer.accept("Lambda表达式真方便！");
        
        // Supplier<T>: 无参数，返回一个结果
        Supplier<String> randomGreeting = () -> {
            String[] greetings = {"你好", "Hello", "Hola", "Bonjour"};
            int index = (int) (Math.random() * greetings.length);
            return greetings[index];
        };
        System.out.println("随机问候：" + randomGreeting.get());
        
        // 4. Lambda表达式与集合操作
        List<String> names = Arrays.asList("张三", "李四", "王五", "赵六");
        
        // 遍历集合
        System.out.println("所有名字：");
        names.forEach(name -> System.out.println(name));
        
        // 过滤集合
        System.out.println("名字长度大于2的：");
        names.stream()
             .filter(name -> name.length() > 2)
             .forEach(name -> System.out.println(name));
        
        // 映射集合
        System.out.println("名字长度：");
        names.stream()
             .map(name -> name + " - " + name.length() + "个字符")
             .forEach(nameInfo -> System.out.println(nameInfo));
        
        // 5. Lambda表达式的类型推断
        // Java编译器可以根据上下文推断参数类型
        BiFunction<Integer, Integer, Integer> subtract = (a, b) -> a - b; // 显式类型
        BiFunction<Integer, Integer, Integer> divide = (Integer a, Integer b) -> a / b; // 隐式类型
        
        System.out.println("10 - 5 = " + subtract.apply(10, 5));
        System.out.println("10 / 2 = " + divide.apply(10, 2));
        
        // ============================================
        System.out.println("\n\n=== 匿名内部类演示 ===\n");
        
        // ===== 方式1：使用接口创建匿名内部类 =====
        System.out.println("1. 使用 Shape 接口：");
        Shape circle = new Shape(){
            @Override
            public void draw() {
                System.out.println("画一个圆");
            }
        };
        circle.draw();
        
        // ===== 方式2：使用类创建匿名内部类 =====
        System.out.println("\n2. 使用 Animal 类（需要外部类实例）：");
        // ⚠️ 为什么需要外部类实例？
        // Animal 是普通内部类，它"属于"外部类A
        // 必须先有一个A的实例，才能创建Animal
        
        // ❌ 错误写法（会编译失败）：
        // Animal cat = new Animal() { ... };
        
        // ✅ 正确写法：
        A outer = new A();  // 先创建外部类实例
        Animal cat = outer.new Animal() {  // 使用 outer.new 创建内部类实例
            @Override
            public void makeSound() {
                System.out.println("猫在叫：喵喵~");
            }
            
            @Override
            public void eat() {
                super.eat();
                System.out.println("猫还喜欢吃鱼");
            }
        };
        cat.makeSound();
        cat.eat();
        
        // ===== 方式3：使用静态内部类（最简单）=====
        System.out.println("\n3. 使用静态内部类 Food：");
        Food apple = new Food("苹果") {
            @Override
            public void describe() {
                System.out.println("这是一个" + name + "，很甜");
            }
        };
        apple.describe();
        
        // 对比：不重写方法
        System.out.println("\n对比：不重写方法");
        Food defaultFood = new Food("香蕉");
        defaultFood.describe();
        
        // ===== 对比演示：普通内部类 vs 静态内部类 =====
        System.out.println("\n=== 对比演示 ===");
        System.out.println("静态内部类 Food 可以直接创建：");
        Food bread = new Food("面包");  // ✅ 无需外部类实例
        
        System.out.println("\n普通内部类 Animal 必须通过外部类创建：");
        A demo = new A();
        // 下面的写法是错误的：
        // Animal dog = new demo.Animal();  // ❌ 语法错误
        Animal dog = demo.new Animal();    // ✅ 正确
        dog.makeSound();
    }
    
    // 自定义函数式接口（使用@FunctionalInterface注解标识）
    @FunctionalInterface
    interface Calculator {
        int calculate(int a, int b);
    }
    
    // 静态内部类 - 可以直接使用
    static class Food {
        String name;
        
        public Food(String name) {
            this.name = name;
        }
        
        public void describe() {
            System.out.println("这是" + name);
        }
    }

    // 普通内部类 - 需要外部类实例
    class Animal {
        private Date birthday;
        public void makeSound() {
            System.out.println("动物发出声音");
        }
        
        public void eat() {
            System.out.println("动物在吃东西");
        }
    }
    
    // 接口
    interface Shape {

        default void sayHello() {
            System.out.println("Hello, I am a shape!");
        }

        void draw();
    }
}
