package Java进阶.String类;

/*
关于String类中的构造方法：
1、String s = new String("");
2、String s = "";
3、String s = new String(char数组);
4、String s = new String(char数组，起始下标，长度);
5、String s = new String(byte数组);
6、String s = new String(byte数组，起始下标，长度);
 */

public class StringTest3 {
    public static void main(String[] args) {
        String s1 = "hello world!";
        // s1这个变量保存的是一个内存地址，调用toString()方法应该输出一个地址
        // 但是输出一个字符串，说明String类已经重写了toString()方法
        System.out.println(s1); // 默认调用toString()方法
        System.out.println(s1.toString());

        byte[] bytes = {97,98,99};
        String s2 = new String(bytes);
        System.out.println(s2);

        // String(字节数组，数组元素下标的起始位置，长度)
        // 将bytes数组中的一部分转为字符串
        String s3 = new String(bytes,1,2);
        System.out.println(s3);

        //将char数组全部转为字符串
        char[] chars = {'我','是','中','国','人'};
        String s4 = new String(chars);
        System.out.println(s4);

        //将char数组一部分转为字符串
        String s5 = new String(chars,2,3);
        System.out.println(s5);


    }
}
