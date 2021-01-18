package com.zzw.reflect;

import java.util.ResourceBundle;

/*
java.util 包下提供了一个资源绑定器，便于获取属性配置文件中的内容
使用以下这种方式的时候，属性配置文件xxx.properties 必须放到类路径下
 */
public class ResourceBundleTest {
    public static void main(String[] args) {

        //资源绑定器，只能绑定 xxx.properties文件，并且这个文件必须在类路径下，文件扩展名也必须是properties
        // 并且在写路径的时候，路径后面的扩展名不能写
        ResourceBundle bundle = ResourceBundle.getBundle("class");
        String className = bundle.getString("User");
        System.out.println(className); //com.zzw.bean.User

        ResourceBundle bundle1 = ResourceBundle.getBundle("com/zzw/bean/db");
        String className1 = bundle1.getString("Date");
        System.out.println(className1); //java.util.Date
    }
}
