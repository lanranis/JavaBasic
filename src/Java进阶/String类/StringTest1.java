package Java进阶.String类;
/*
关于Java JDK中内置的一个类：java.lang.String
    1、String表示字符串类型，属于引用数据类型，不属于基本数据类型

    2、在java中随便使用双引号括起来的都是String对象。例如："abc","hello world",这两个字符串

    3、java中规定，双引号括起来的字符串，【是不可变的】，也就是说“abc”自出生到最终死亡，不可变，
       不能变成其他字符串，例如“abcd”，或者“ab”

    4、在JDK当中双引号括起来的字符串，例如："abc","hello world"都是直接存储在【方法区的字符串常量池】当中
      为什么把字符串存储在一个“字符串常量池”当中呢？
        - 因为字符串在实际的开发中使用得很频繁，为了执行效率，所以把字符串翻到了方法区的字符串常量池当中

    5、
 */
public class StringTest1 {
    public static void main(String[] args) {
        // 这两行代码表示在【字符串常量池】当中创建了3个String对象
        String s1 = "abcdef"; //栈中的局部变量（引用变量）s1 直接指向了字符串常量池当中的"abcdef"这个对象
        //在内存中又创建了一个新的"xy"对象，然后将两个字符串进行拼接，创建出一个新的对象，所以是创建了3个String对象
        String s2 = "abcdef" + "xy";

        // 分析：这是使用new的方式创建的字符串对象，这个代码中的"xy"是从哪里来的？
        // 方式双引号括起来的都在字符串常量池中有一份
        // new对象的时候一定在堆内存中开辟空间
        // s3指向了在堆内存中创建的String对象，String对象中又保存了在字符串常量池当中"xy"对象的地址
        String s3 = new String("xy");
    }
}
