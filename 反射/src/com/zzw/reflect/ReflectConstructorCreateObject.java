package com.zzw.reflect;

import java.lang.reflect.Constructor;

/*
这种调用的都比 反编译有用！！！
 */
public class ReflectConstructorCreateObject {
    public static void main (String[] args) throws Exception{
        Class sc = Class.forName("com.zzw.bean.Student");

        // 调用无参构造方法
        Object obj = sc.newInstance();
        System.out.println(obj);

        // 调用有参数的构造方法怎么办？
        // 第一步：先获取到这个有参构造方法
        Constructor con = sc.getConstructor(String.class,int.class,boolean.class);
        // 第二步：调用构造方法 new 对象
        Object newObj = con.newInstance("zzw",18,true);
        System.out.println(newObj);

        // 如何用这种方式调用无参构造方法
        Constructor c = sc.getConstructor();
        Object newObj2 = c.newInstance();
        System.out.println(newObj2);
    }
}
