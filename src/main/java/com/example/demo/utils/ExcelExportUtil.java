package com.example.demo.utils;

import cn.hutool.core.util.ObjectUtil;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Cell;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ExcelExportUtil {

    /**
     * 导出 Excel 文件（SXSSF 方式，适合大数据量）
     * @param outputStream 输出流
     * @param columnList   列名列表
     * @param dataList     数据列表
     * @throws IOException
     */
    public static void export(OutputStream outputStream, List<String> columnList, List<List<String>> dataList) throws IOException {
        //excel文件主体
        SXSSFWorkbook wb = null;
        try {
            // 内存的最大行数 ，防止内存溢出
            wb = new SXSSFWorkbook(1000);
            // 创建一个工作表（sheet）
            SXSSFSheet sheet1 = wb.createSheet("数据");
            //行索引
            int excelRow = 0;

            // 创建表头行，列名行
            Row titleRow = sheet1.createRow(excelRow++);
            if (columnList != null && !columnList.isEmpty()) {
                //遍历列名列表
                for (int i = 0; i < columnList.size(); i++) {
                    //创建一个单元格
                    Cell cell = titleRow.createCell(i);
                    //设置单元格的值
                    cell.setCellValue(columnList.get(i));
                }
            }

            // 填充数据
            if (dataList != null && !dataList.isEmpty()) {
                //遍历整体数据列表
                for (int i = 0; i < dataList.size(); i++) {
                    //创建一个数据行
                    Row dataRow = sheet1.createRow(excelRow++);

                    List<String> rowData = dataList.get(i);
                    //遍历单个数据
                    for (int j = 0; j < rowData.size(); j++) {
                        Cell cell = dataRow.createCell(j);
                        cell.setCellValue(rowData.get(j));
                    }
                }
            }

            wb.write(outputStream);
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        } finally {
            try {
                if (wb != null) {
                    wb.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }

            try {
                if (outputStream != null) {
                    outputStream.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * 导出 Excel 文件（反射方式，适合小数据量）
     * @param outputStream 输出流
     * @param columnList   列名列表
     * @param dataList     数据列表
     */
    public static void reflectExport(OutputStream outputStream, List<String> columnList, List dataList) throws IllegalAccessException, IOException {
        //健壮性检验
        if(ObjectUtil.isEmpty(dataList)){
            return;
        }
        //创建一个整体数据列表
        ArrayList<List<String>> allList = new ArrayList<>();
        //获取class文件
        Class<?> aClass = dataList.get(0).getClass();
        //通过class文件获取对象属性
        Field[] declaredFields = aClass.getDeclaredFields();
        //排除没有被注解标识的属性，函数式编程
        List<Field> fields = Arrays.asList(declaredFields).stream().filter(field -> field.isAnnotationPresent(Excel.class)).collect(Collectors.toList());
        //属性排序
        fields = fields.stream().sorted(Comparator.comparing(field -> field.getAnnotation(Excel.class).order())).collect(Collectors.toList());
        //通过属性获取对象的值
         for(int i=0;i < dataList.size();i++){
             ArrayList<String> list = new ArrayList<>();
             for(int j = 0;j<fields.size();j++){
                 Field declaredField = fields.get(j);
                 declaredField.setAccessible(true);
                 Object obj = declaredField.get(dataList.get(i));
                 if(obj != null){
                     list.add(obj.toString());
                 }
             }
             allList.add(list);
         }
        //调用第一版的导出方法
        export(outputStream, columnList, allList);
    }
}
