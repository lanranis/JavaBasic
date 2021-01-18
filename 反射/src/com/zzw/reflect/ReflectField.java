package com.zzw.reflect;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.text.MessageFormat;

/*
反射Student类当中的所有的Field
 */
public class ReflectField {
    public static void main(String[] args) throws ClassNotFoundException {
        // 获取Student类的 Class实例化对象
        Class sc = Class.forName("com.zzw.bean.Student");
        // 获取对象的完整类名
        System.out.println(sc.getName()); // com.zzw.bean.Student
        // 获取对象的简单类名
        System.out.println(sc.getSimpleName()); // Student

        // 获取类中所有的public修饰的Field
        Field[] fields = sc.getFields();
        System.out.println(fields.length); // 1

        Field f = fields[0];
        System.out.println(f.getName()); // name

        // 获取所有的Field
        Field[] fs = sc.getDeclaredFields();
        System.out.println(fs.length); // 5

        // 遍历
        for(Field field : fs){
            System.out.println("----------------------------");
            // 获取属性的修饰符列表
            System.out.println(field.getModifiers()); //返回的修饰符是一个数字，每个数字是修饰符的代号！
            // 将 代号 转为 字符串
            System.out.println(Modifier.toString(field.getModifiers()));

            //获取属性的类型
            Class fieldType = field.getType();
            String fName = fieldType.getName();
            System.out.println("属性类型：" + fName);

            // 获取属性的名字
            System.out.println("属性名称：" + field.getName());
        }
    }
}
