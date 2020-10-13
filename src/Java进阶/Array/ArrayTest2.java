package Java进阶.数组Array;

import java.sql.SQLOutput;
import java.util.Arrays;

/*
1、遍历数组：
    for(声明循环变量：数组的名字)
         for(int i : a){
         System.out.printf(i);
         }

    这里的“声明循环变量”必须是变量声明，不可以使用已经声明过的变量
    例如: int i = 0;
         for(i : a){
         System.out.printf(i);
         }

2、复制数组：
    (1)arraycopy方法：System类调用
        public static void arraycopy(sourceArray,int index1,copyArray,int index2,int length)

        将数组sourceArray中索引值从index1,到index1+length-1的元素中的数据复制到数组copyArray中，
        接收数据的copyArray数组从地index2元素开始存放这些数据

        缺陷：若接收数据的数组不能存放下待复制的数据，会产生异常

    (2)copyOf方法：Arrays类调用
        public static int copyOf(int[] original,int newLength)
        该方法可以把参数original指定的数组中从索引0开始的newLength个元素复制到一个新数组中，并返回这个新数组


    (3)copyOfRange()方法：Arrays类调用
        public static int copyOfRange(int[] original,int from,int to)
        该方法可以把参数original指定的数组中从索引from至to-1的元素复制到一个新数组中

3、toString()方法遍历数组
    Arrays类调用: public static String toString(int[] a)
        Arrays.toString(a)

 */
public class ArrayTest2 {
    public static void main(String[] args) {
        // arraycopy方法复制数组
        char[] ch1 = {'b','c'};
        char[] ch2 = {'d','e','f','g'};
        char[] ch3 = {'a','h','i'};

        // 若数组ch1的长度大于ch2的长度，则会发生ArrayOutOfBoundException异常
        System.arraycopy(ch1,0,ch2,0,ch1.length);
        System.arraycopy(ch1,0,ch3,1,ch1.length);

        System.out.println("数组ch1中的元素："+Arrays.toString(ch1));
        System.out.println("数组ch2中的元素："+Arrays.toString(ch2));
        System.out.println("数组ch3中的元素："+Arrays.toString(ch3));

        // 遍历数组
        for (char ch:ch2) {
            System.out.print(ch);
        }

        //copyOf方法遍历数组
        char[] ch4 = {'a','b','c','d','e','f','g'};
        char[] a,b;
        a = Arrays.copyOf(ch4,ch4.length);
        b = Arrays.copyOf(ch4,ch4.length-2);
        System.out.println("数组a中的元素："+Arrays.toString(a));
        System.out.println("数组b中的元素："+Arrays.toString(b));

        //copyOfRange方法遍历数组
        char[] ch5 = {'a','b','c','d','e','f','g'};
        char[] c;
        c = Arrays.copyOfRange(ch4,2,5);
        System.out.println(Arrays.toString(c));

    }
}
