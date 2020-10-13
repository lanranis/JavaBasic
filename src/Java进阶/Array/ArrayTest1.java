package Java进阶.数组Array;
/*
Array
    1、数组是一种引用数据类型，不属于基本数据类型，数组的父类是Object
    2、数组中可以存储基本数据类型或者引用数据类型
    3、数组对象存储在堆内存中
    4、数组在内存方面存储的时候，数组中元素的内存地址是连续的（每一个元素都是挨着排列的）
    5、所有的数组都是将首个元素的内存地址作为整个数组对象的内存地址
    6、初始化数组：
        静态初始化一维数组：
            int[] array = {1,2,3};
        动态初始化一维数组：
            int[] array = new int[5]; 每个元素默认值为0
            String[] array = new String[5]; 每个元素默认值为null
 */

public class ArrayTest1 {
    public static void main(String[] args) {
        int[] array = new int[5];
        for(int item : array)
        System.out.println(item);
    }
}
