package Java进阶.String类;

import java.sql.SQLOutput;

public class StringTest2 {
    public static void main(String[] args) {
        String s1 = "hello";
        // "hello"是存储在方法区的字符串常量池当中，所以这个"hello"不会新建，因为这个对象已经存在
        String s2 = "hello";

        // == 双等号比较的是保存在变量中的内存地址
        System.out.println(s1 == s2); // true

        String x = new String("xyz");
        String y = new String("xyz");

        // == 比较的是变量中保存的地址，比较的是两个对象的内存地址
        System.out.println(x == y); // false

        //字符串对象之间的比较不能使用 "==",应该调用String重写的equals方法
        System.out.println(x.equals(y)); //true

        String k = new String("testString");

        //"testString"这个字符串后面为什么可以加"."？
        //因为"testString"是一个String字符串对象，只要是对象都能调用方法

        System.out.println("testString".equals(k)); // 建议使用这种方式，以为这种可以避免空指针异常
        System.out.println(k.equals("testString")); // 存在空指针异常
    }
}
