package Java进阶.String类;

/*
java语言中String类重写equals()方法和toString()方法
    1、String类已经重写了equals方法，比较两个字符串不能使用"==",必须使用equals

    2、String类中已经重写了toString方法

    结论：
        java中 【基本数据类型】 比较是否相等时，使用 【"=="】 判断是否相等
        java中 【引用数据类型】 比较是否相等时，使用 【equals】 判断是否相等
 */
public class equals {
    public static void main(String[] args) {
        //大部分情况下，采用这种方式创建字符串
        String s1 = "hello";
        String s2 = "world";

        //实际上String也是一个类，不属于基本数据类型
        //既然String是一个类，那么就一定存在构造方法

        String s3 = new String("test1");
        String s4 = new String("test1");

        //比较两个字符串不能使用"==",比较的是对象的内存地址，不是内容
        System.out.println(s3 == s4); //false

        //要调用String类已经重写的equals方法，这个时候比较的就是内容
        System.out.println(s3.equals(s4)); //true


        String s = new String("郑智伟");
        //如果String没有重写toString()方法，输出结果为：Java.lang.String@十六进制地址
        System.out.println(s.toString());
    }
}