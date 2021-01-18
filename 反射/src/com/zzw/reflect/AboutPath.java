package com.zzw.reflect;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.net.URISyntaxException;

/*
研究一下文件路径的问题
    怎么获取一个文件的绝对路径，以下的这种方式是通用的，前提是文件需要在类路径下
 */
public class AboutPath {
    public static void main(String[] args) throws FileNotFoundException, URISyntaxException {
        /*
        这种方式的缺点：移植性差，在IDEA中默认的当前路径是Basic的根
        这个代码假设离开了IDEA，换到了其他位置，可能当前路径就不是Basic的根了，这是这个路径就无效了
         */
        //FileReader reader = new FileReader("反射/obj.properties");
        /*
        介绍一种比较通用的路径，即使代码换了位置或环境，这样编写仍是通用的
        注意：使用以下方法的前提是：这个文件必须在类路径下
        什么是类路径下？在src下的都是类路径下 【记住记住】
        src是类的根路径
         */

        /*
        解释：
            Thread.currentThread() 当前线程对象
            getContextClassLoader() 是线程对象的方法，可以获取到当前线程的类加载器对象（启动类加载器、应用类加载器、扩展类加载器）
            getResource() 【获取资源】是类加载器对象的方法，当前线程的类加载器默认从类的根路径下加载资源
         */
        String path = Thread.currentThread().getContextClassLoader().getResource("class.properties").getPath();
        // 空指针异常报错 Exception in thread "main" java.lang.NullPointerException 应该是不能有中文名字，是的，不能有！！

        System.out.println(path);// /G:/holidayStudy/Java/Basic/out/production/reflect/class.properties

        // 获取db.properties文件的绝对路径（从类的根路径下作为起点开始）
        //这样写是不行的，会找不到配置文件
        // String path2 = Thread.currentThread().getContextClassLoader().getResource("db.properties").getPath();

        String path2 = Thread.currentThread().getContextClassLoader().getResource("com/zzw/bean/db.properties").getPath();
        System.out.println(path2); // /G:/holidayStudy/Java/Basic/out/production/reflect/com/zzw/bean/db.properties
    }
}
