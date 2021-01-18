package com.zzw.customAnnotation;

public class Demo {

/*  报错原因，如果一个注解当中有属性，那么必须给属性赋值（除非有默认值）
    @Custom()
    public void doSomething() {}
    */

    // isExistence 和 age 都是默认值，在这里可写可不写
    @Custom(name = "zzw",color = "green",age = 24)
    public void doAnything() {}
}
