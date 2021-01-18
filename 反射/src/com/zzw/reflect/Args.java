package com.zzw.reflect;
/*
语法：类型... （注意：一定是三个点）
    1. 可变长度参数 要求的参数个数时：0~N个
    2. 可变长度参数 在参数列表中必须在最后一个位置上，而且可变长度参数只能有一个
    3. 可变长度参数 可以看做一个数组来看待
 */
public class Args {
    public static void main(String[] args) {
        m1();
        m1(1,2,3);

        m2(1);
        m2(4,"zheng","zhi","wei");

        m3("a","b","c","de");

        m3(new String[]{"a","b","c"});
    }

    public static void m1(int... args){
        System.out.println("m1方法执行了！");
    }

    public static void m2(int a, String... args){
        System.out.println("m2方法执行了！");
    }

    public static void m3(String... args){
        // args 有length长度，说明args是一个数组
        // 可以将可变长度参数 看做一个数组来看

        for (String arg : args) {
            System.out.println(arg);
        }
    }
}
