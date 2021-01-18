package com.zzw.bean;
//反射属性Field
public class Student {

    // Field翻译为字段，其实就是属性/成员
    // 4个Field，分别采用了不同的控制访问权限修饰符
    public String name; // 是一个Field对象，通过这个Field对象来获得 public、String、name
    private int no;
    protected int age;
    boolean sex;
    private static final Double Math_PI = 3.1415926;
}
