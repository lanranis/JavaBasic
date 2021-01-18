package com.zzw.customAnnotation1;

import java.lang.annotation.Annotation;

public class ReflectAnnotationDemo {
    public static void main(String[] args) throws Exception{
        // 获取要反射的类
        Class annotation = Class.forName("com.zzw.customAnnotation1.AnnotationDemo");

        // 判断类上面是否有 @CustomAnnotation 注解
        System.out.println(annotation.isAnnotationPresent(CustomAnnotation.class)); // true
        if(annotation.isAnnotationPresent(CustomAnnotation.class)){
            // 获取该注解对象
            CustomAnnotation a = (CustomAnnotation)annotation.getAnnotation(CustomAnnotation.class);
            System.out.println("类上的注解对象：" + a);
            // 若标注在类上的注解的value赋值了，那么获取到的就是类上标注的，否则是默认值 迪迦奥特曼
            String value = a.value();
            System.out.println(value);
        }


        Class stringClass = Class.forName("java.lang.String");
        System.out.println(stringClass.isAnnotationPresent(CustomAnnotation.class)); // false
    }
}
