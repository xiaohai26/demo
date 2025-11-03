package com.example.demo.utils;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * Java Stream流完整示例
 * Stream是Java 8引入的函数式编程API，用于处理集合数据
 */
public class StreamDemo {
    
    public static void main(String[] args) {
        System.out.println("=== Java Stream流演示 ===\n");
        
        // ===== 1. 创建Stream =====
        System.out.println("1. 创建Stream的各种方式：");
        
        // 从集合创建
        List<String> list = Arrays.asList("apple", "banana", "orange", "grape", "watermelon");
        Stream<String> listStream = list.stream();
        System.out.println("从集合创建Stream：" + listStream.collect(Collectors.toList()));
        
        // 从数组创建
        String[] array = {"one", "two", "three", "four"};
        Stream<String> arrayStream = Arrays.stream(array);
        System.out.println("从数组创建Stream：" + arrayStream.collect(Collectors.toList()));
        
        // 使用Stream.of创建
        Stream<String> ofStream = Stream.of("a", "b", "c", "d");
        System.out.println("使用Stream.of创建：" + ofStream.collect(Collectors.toList()));
        
        // 创建无限流（需要limit来限制）
        Stream<Integer> infiniteStream = Stream.iterate(0, n -> n + 2); // 从0开始，每次加2
        List<Integer> evenNumbers = infiniteStream.limit(5).collect(Collectors.toList());
        System.out.println("创建无限流：" + evenNumbers);
        
        // 创建空Stream
        Stream<String> emptyStream = Stream.empty();
        System.out.println("创建空Stream：" + emptyStream.collect(Collectors.toList()));
        
        // ===== 2. 中间操作 =====
        System.out.println("\n2. Stream中间操作：");
        
        // filter - 过滤元素
        List<String> filteredList = list.stream()
                                      .filter(s -> s.length() > 5)
                                      .collect(Collectors.toList());
        System.out.println("过滤长度大于5的字符串：" + filteredList);
        
        // map - 转换元素
        List<Integer> lengths = list.stream()
                                  .map(String::length)
                                  .collect(Collectors.toList());
        System.out.println("获取每个字符串的长度：" + lengths);
        
        // flatMap - 扁平化处理
        List<List<String>> nestedList = Arrays.asList(
            Arrays.asList("a", "b"),
            Arrays.asList("c", "d"),
            Arrays.asList("e", "f")
        );
        List<String> flatList = nestedList.stream()
                                        .flatMap(Collection::stream)
                                        .collect(Collectors.toList());
        System.out.println("扁平化嵌套列表：" + flatList);
        
        // distinct - 去重
        List<Integer> numbersWithDuplicates = Arrays.asList(1, 2, 3, 2, 4, 1, 5);
        List<Integer> distinctNumbers = numbersWithDuplicates.stream()
                                                           .distinct()
                                                           .collect(Collectors.toList());
        System.out.println("去重后：" + distinctNumbers);
        
        // sorted - 排序
        List<String> sortedList = list.stream()
                                    .sorted()
                                    .collect(Collectors.toList());
        System.out.println("自然排序：" + sortedList);
        
        // 自定义排序
        List<String> customSortedList = list.stream()
                                          .sorted((s1, s2) -> s2.length() - s1.length()) // 按长度降序
                                          .collect(Collectors.toList());
        System.out.println("按长度降序排序：" + customSortedList);
        
        // limit - 限制数量
        List<String> limitedList = list.stream()
                                     .limit(3)
                                     .collect(Collectors.toList());
        System.out.println("限制前3个元素：" + limitedList);
        
        // skip - 跳过元素
        List<String> skippedList = list.stream()
                                     .skip(2)
                                     .collect(Collectors.toList());
        System.out.println("跳过前2个元素：" + skippedList);
        
        // peek - 调试（无副作用）
        System.out.print("使用peek调试：");
        list.stream()
            .peek(s -> System.out.print(s + " | "))
            .count(); // 触发终止操作
        System.out.println();
        
        // ===== 3. 终止操作 =====
        System.out.println("\n3. Stream终止操作：");
        
        // forEach - 遍历
        System.out.print("forEach遍历：");
        list.stream().forEach(s -> System.out.print(s + " "));
        System.out.println();
        
        // collect - 收集结果
        List<String> collectedList = list.stream().collect(Collectors.toList());
        Set<String> collectedSet = list.stream().collect(Collectors.toSet());
        Map<String, Integer> collectedMap = list.stream()
                                              .collect(Collectors.toMap(
                                                  s -> s, 
                                                  String::length, 
                                                  (v1, v2) -> v1)); // 处理重复键
        System.out.println("收集到List：" + collectedList);
        System.out.println("收集到Set：" + collectedSet);
        System.out.println("收集到Map：" + collectedMap);
        
        // toArray - 转换为数组
        Object[] arrayResult = list.stream().toArray();
        System.out.println("转换为数组：" + Arrays.toString(arrayResult));
        
        // reduce - 归约操作
        Optional<String> reduced = list.stream()
                                     .reduce((s1, s2) -> s1 + ", " + s2);
        reduced.ifPresent(s -> System.out.println("字符串拼接：" + s));
        
        // min/max - 最小值/最大值
        Optional<String> min = list.stream().min(String::compareTo);
        Optional<String> max = list.stream().max(String::compareTo);
        min.ifPresent(s -> System.out.println("最小值：" + s));
        max.ifPresent(s -> System.out.println("最大值：" + s));
        
        // count - 计数
        long count = list.stream().filter(s -> s.contains("a")).count();
        System.out.println("包含'a'的字符串数量：" + count);
        
        // anyMatch/allMatch/noneMatch - 匹配操作
        boolean anyMatch = list.stream().anyMatch(s -> s.length() > 10);
        boolean allMatch = list.stream().allMatch(s -> s.length() > 3);
        boolean noneMatch = list.stream().noneMatch(s -> s.contains("z"));
        System.out.println("任一字符串长度>10：" + anyMatch);
        System.out.println("所有字符串长度>3：" + allMatch);
        System.out.println("没有字符串包含'z'：" + noneMatch);
        
        // findFirst/findAny - 查找元素
        Optional<String> first = list.stream().findFirst();
        Optional<String> any = list.stream().findAny();
        first.ifPresent(s -> System.out.println("第一个元素：" + s));
        any.ifPresent(s -> System.out.println("任一元素：" + any.get()));
        
        // ===== 4. 数值流 =====
        System.out.println("\n4. 数值流操作：");
        
        // IntStream
        IntStream intStream = IntStream.range(1, 10); // 1-9
        int sum = intStream.sum();
        System.out.println("1到9的和：" + sum);
        
        // 平均值
        double average = IntStream.of(10, 20, 30, 40, 50).average().orElse(0);
        System.out.println("平均值：" + average);
        
        // 统计信息
        IntSummaryStatistics stats = IntStream.of(1, 2, 3, 4, 5).summaryStatistics();
        System.out.println("数值流统计：" + 
                          "最小值=" + stats.getMin() + ", " +
                          "最大值=" + stats.getMax() + ", " +
                          "平均值=" + stats.getAverage() + ", " +
                          "总和=" + stats.getSum() + ", " +
                          "数量=" + stats.getCount());
        
        // ===== 5. 高级用法 =====
        System.out.println("\n5. Stream高级用法：");
        
        // 并行流
        long parallelCount = list.parallelStream()
                               .filter(s -> s.length() > 4)
                               .count();
        System.out.println("并行流处理结果：" + parallelCount);
        
        // groupingBy - 分组
        Map<Integer, List<String>> groupByLength = list.stream()
                                                     .collect(Collectors.groupingBy(String::length));
        System.out.println("按长度分组：" + groupByLength);
        
        // partitioningBy - 分区（只有两个分组：true和false）
        Map<Boolean, List<String>> partitioned = list.stream()
                                                   .collect(Collectors.partitioningBy(s -> s.startsWith("a")));
        System.out.println("按是否以'a'开头分区：" + partitioned);
        
        // joining - 字符串连接
        String joined = list.stream()
                          .collect(Collectors.joining(", ", "[", "]"));
        System.out.println("字符串连接：" + joined);
        
        // mapping - 映射收集
        Map<Integer, List<Integer>> mappingExample = list.stream()
                                                      .collect(Collectors.groupingBy(
                                                          String::length, // 分组依据
                                                          Collectors.mapping(
                                                              s -> s.toUpperCase().hashCode(), // 映射函数
                                                              Collectors.toList() // 内部收集器
                                                          )
                                                      ));
        System.out.println("映射收集示例：" + mappingExample);
        
        // ===== 6. 实际应用场景 =====
        System.out.println("\n6. 实际应用场景：");
        
        // 创建示例用户列表
        List<User> users = Arrays.asList(
            new User("张三", 25, "北京"),
            new User("李四", 30, "上海"),
            new User("王五", 28, "北京"),
            new User("赵六", 35, "广州"),
            new User("孙七", 25, "北京")
        );
        
        // 场景1：查找北京的用户
        List<String> beijingUsers = users.stream()
                                       .filter(user -> "北京".equals(user.getCity()))
                                       .map(User::getName)
                                       .collect(Collectors.toList());
        System.out.println("北京的用户：" + beijingUsers);
        
        // 场景2：按城市分组统计用户数量
        Map<String, Long> usersByCity = users.stream()
                                           .collect(Collectors.groupingBy(
                                               User::getCity, 
                                               Collectors.counting()
                                           ));
        System.out.println("各城市用户数量：" + usersByCity);
        
        // 场景3：获取年龄最大的用户
        Optional<User> oldestUser = users.stream()
                                        .max(Comparator.comparingInt(User::getAge));
        oldestUser.ifPresent(user -> System.out.println("年龄最大的用户：" + user.getName() + "，" + user.getAge() + "岁"));
        
        // 场景4：计算所有用户的平均年龄
        double avgAge = users.stream()
                           .mapToInt(User::getAge)
                           .average()
                           .orElse(0);
        System.out.println("用户平均年龄：" + avgAge);
        
        // 场景5：查找年龄大于28岁且不在北京的用户
        List<User> filteredUsers = users.stream()
                                      .filter(user -> user.getAge() > 28 && !"北京".equals(user.getCity()))
                                      .collect(Collectors.toList());
        System.out.println("年龄>28且不在北京的用户：" + 
                          filteredUsers.stream()
                                      .map(user -> user.getName() + "(" + user.getCity() + ")")
                                      .collect(Collectors.joining(", ")));
        
        System.out.println("\n=== Stream流演示完成 ===");
    }
    
    // 内部类：用于演示实际应用场景
    static class User {
        private String name;
        private int age;
        private String city;
        
        public User(String name, int age, String city) {
            this.name = name;
            this.age = age;
            this.city = city;
        }
        
        public String getName() {
            return name;
        }
        
        public int getAge() {
            return age;
        }
        
        public String getCity() {
            return city;
        }
        
        @Override
        public String toString() {
            return "User{" +
                   "name='" + name + '\'' +
                   ", age=" + age +
                   ", city='" + city + '\'' +
                   '}';
        }
    }
}