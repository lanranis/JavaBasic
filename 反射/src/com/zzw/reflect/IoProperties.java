package com.zzw.reflect;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class IoProperties {
    public static void main(String[] args) throws IOException {

        //以流的形式直接返回
        InputStream in = Thread.currentThread().getContextClassLoader().getResourceAsStream("class.properties");

        Properties pro = new Properties();
        pro.load(in);

        System.out.println(pro.getProperty("User")); //com.zzw.bean.User
    }
}
