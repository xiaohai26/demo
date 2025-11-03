package com.example.demo.utils;


import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

//在运行时生效
@Retention(RetentionPolicy.RUNTIME)
//在目标注解，标识属性
@Target(ElementType.FIELD)
public @interface Excel {
    int order();
}
