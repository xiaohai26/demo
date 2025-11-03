package com.example.demo.utils;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException, IllegalAccessException {

        //准备数据
        Student student1 = new Student("张三111222", "18");
        Student student2 = new Student("李四222111", "19");

        //创建输出流
        FileOutputStream fileoutputStream = new FileOutputStream("src/main/java/com/example/demo/学生信息表.xlsx");

        //创建列名列表
        ArrayList<String> columList = new ArrayList<>();
        columList.add("学生年龄");
        columList.add("学生姓名");

        List<Student> dataList = new ArrayList<>();
        dataList.add(student1);
        dataList.add(student2);

        //导出数据
        ExcelExportUtil.reflectExport(fileoutputStream, columList, dataList);

        System.out.println("导出成功");
    }
}
