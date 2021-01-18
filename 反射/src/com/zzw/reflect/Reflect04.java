package com.zzw.reflect;
/*
研究 Class.forName()发生了什么？
    重点：
        如果只希望一个类的静态代码块执行，其他代码不执行，那么就可以使用Class.forName("完整类名");
        这个方法的执行会导致 类加载; 类加载时，静态代码块执行
 */
public class Reflect04 {
    public static void main(String[] args) throws ClassNotFoundException {
        // Class.forName() 这个方法的执行会导致 类加载
        Class.forName("com.zzw.reflect.MyClass");
    }
}

class MyClass{
    //静态代码块在类加载时执行，并且只执行一次
    static{
        System.out.println("MyClass类的静态代码块执行了！");
    }

    public MyClass(){
        System.out.println("MyClass构造方法被调用！");
    }
}