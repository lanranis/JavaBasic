package com.zzw.reflect;

import java.lang.reflect.Method;
/*
重点：必须掌握，通过反射机制怎么调用一个对象的方法？
    反射机制，让代码具有通用性，可变化的内容都是写到配置文件中，将来修改配置文件之后，
    创建的对象不一样了，调用的方法也不同了，但是java代码不需要做任何改动。
 */
public class ReflectMethodGetMethod {
    public static void main(String[] args) throws Exception {
        Class userServiceClass = Class.forName("com.zzw.bean.UserService");

        Object obj = userServiceClass.newInstance();

        Method loginMethod1 = userServiceClass.getMethod("login",String.class,String.class);

        // 重载方法的获取
        Method loginMethod2 = userServiceClass.getMethod("login",int.class);

        // 调用方法
        // 反射机制中最重要的一个方法 invoke
        Object retValue = loginMethod1.invoke(obj,"admin","123");
        System.out.println(retValue);
    }
}
