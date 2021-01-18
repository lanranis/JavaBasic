package com.zzw.reflect;

import java.io.FileInputStream;
import java.io.FileReader;
import java.util.Properties;

/*
验证反射机制的灵活性
    在不改变java源代码的基础上，可以做到不同的对象的实例化（符合OCP开闭原则：对扩展开放，对修改关闭）
 */
public class Reflect03 {
    public static void main(String[] args) throws Exception{
        // 通过IO流读取obj.txt 文件
        //FileReader reader = new FileReader("obj.properties");
        FileInputStream reader = new FileInputStream("反射/obj.properties");

        // 创建属性类对象Map
        Properties pro = new Properties(); // key value 都是 String

        //加载
        pro.load(reader);
        //关闭流
        reader.close();

        // 通过key获取value
        String name = pro.getProperty("User");
        System.out.println(name); //com.zzw.bean.User

        // 通过反射机制实例化对象
        Class c = Class.forName(name);
        Object obj = c.newInstance();
        System.out.println(obj);
    }
}
