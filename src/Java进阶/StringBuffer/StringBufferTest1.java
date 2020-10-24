package Java进阶.StringBuffer;
/*
思考：在实际的开发中，如果需要进行字符串频繁地拼接，会产生什么问题？
        问题：由于字符串是不可变的，所以每一次拼接都会产生新的字符串，这样会占用大量的方法区内存，造成浪费
        String s = "abc";
        s += "hello";
        以上两段代码，会导致在方法区字符串常量池中创建3个对象：
            "abc"
            "hello"
            "abchello"
 */
public class StringBufferTest1 {
    public static void main(String[] args) {
        String s = "";
        //这样做会给java字符串常量池带来很大的压力
        for (int i = 0; i < 10; i++) {
            s += i;
            System.out.println(s);
        }
    }
}
