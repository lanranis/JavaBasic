package Java进阶.Integer;
/*
好消息好消息！：
    在JDK1.5之后引入一种新特性，支持自动拆箱和装箱
    自动装箱：基本数据类型自动转换为包装类
    自动拆箱：包装类自动转换为基本数据类型

    有了自动拆箱之后，Number类中的方法就用不着了

 */
public class IntegerTest4 {
    public static void main(String[] args) {
    // 1
        //自动装箱
        //基本数据类型 --自动转换--> Integer包装类型
        Integer x = 100;

        //自动拆箱
        //包装类型 --自动转换--> 基本数据类型
        int y = x;

    // 2
        //a是一个引用，是一个变量
        Integer a = 1000; //等同于：Integer a = new Integer(1000);
        //分析为什么没有报错？
        //+要求是基本数据类型的数字，a是包装类，不属于基本数据类型，这里会进行自动拆箱，将a转换成基本数据类型
        System.out.println(a + 1);

        // == 运算符不会触发自动拆箱机制，只有运算符（+ - * /）等运算符才会

    // 3
        Integer b = 128;
        Integer c = 128;
        System.out.println(b == c); //false

        /*
        java中为了提高程序的执行效率，将【-128 ~ 127】之间的所有256个包装对象全部提前创建好，放到了一个
        方法区的"整数型常量池"当中，目的是只要用这个区间的数据不需要在new了，直接从整数型常量池当中取出来

        原理：x变量中保存的对象的内存地址和y变量中保存的内存地址是一样的
         */

        Integer m = 127;
        Integer n = 127;
        System.out.println(m == n);//true
    }
}
