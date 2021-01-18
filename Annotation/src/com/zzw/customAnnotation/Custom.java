package com.zzw.customAnnotation;

public @interface Custom {

    /*
    我们通常 在注解中可以定义属性，以下是自定义的name等属性
    看着像一个方法，实际上是一个属性
     */

    String name();

    /**
     * 颜色
     */
    String color();

    /**
     * 年龄
     * default 表示指定默认值，在注解使用时可以省略不写
     */
    int age() default 25;

    /**
     * 表示是是否存在
     * default 表示默认值，注解使用时可省略
     */
    boolean isExistence() default true;
}
