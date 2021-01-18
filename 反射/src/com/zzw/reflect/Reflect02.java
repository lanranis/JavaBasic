package com.zzw.reflect;

import com.zzw.bean.User;
/*
获取到Class能干什么？
    通过 Class的newInstance()方法来实例化对象
    注意：newInstance() 方法内部实际上调用了无参构造方法，必须保证无参构造存在才可以

 */
public class Reflect02 {
    public static void main(String[] args) throws ClassNotFoundException, IllegalAccessException, InstantiationException {

        // 不使用反射机制创建对象
        User u = new User();
        System.out.println(u);

        //通过反射机制，获取Class，通过Class来实例化对象
        Class c = Class.forName("com.zzw.bean.User");

        //newInstance() 这个方法会调用User这个类的无参构造方法，完成对象的创建
        //重点：newInstance() 调用的是无参构造，必须保证无参构造是存在的
        Object obj = c.newInstance();
        System.out.println(obj); //com.zzw.bean.User@1b6d3586
    }
}
