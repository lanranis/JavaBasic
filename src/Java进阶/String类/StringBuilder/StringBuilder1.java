package Java进阶.String类.StringBuilder;

/*
java.lang.StringBuilder
StringBuffer和StringBuffer的区别？
    StringBuffer中的方法都有：synchronized关键字修饰。表示StringBuffer在多线程环境下运行时安全的
    StringBuilder中的方法都没有：synchronized关键字修饰，表示StringBuilder在多线程环境下运行是不安全的

    StringBuffer是线程安全的
    StringBuilder是非线程安全的

 */
public class StringBuilder1 {
    public static void main(String[] args) {
        //使用StringBuilder也可以进行字符串的拼接
        StringBuilder sb = new StringBuilder();
        sb.append(100);
        sb.append(true);
        sb.append("hello");
        sb.append("world");
        System.out.println(sb);
    }
}
