package Java进阶.StringBuffer;
/*
如果以后需要进行大量字符串拼接操作，建议使用JDK中自带的：
    java.lang.StringBuffer
    java.lang.StringBuilder

如何优化StringBuffer的性能？
    在创建StringBuffer对象的时候尽可能给定一个初始化容量
    最好减少底层数组的扩容次数，给一个大一些初始化容量
 */
public class StringBufferTest2 {
    public static void main(String[] args) {

        //创建一个初始化容量为16的byte[]数组（字符串缓冲区对象）
        StringBuffer stringBuffer  = new StringBuffer();

        //拼接字符串，拼接字符串统一调用append()方法，append方法底层在进行追加的时候，如果byte数组满了，会自动扩容
        //append是追加的意思
        stringBuffer.append("a");
        stringBuffer.append("b");
        stringBuffer.append("c");
        stringBuffer.append(2828);
        stringBuffer.append(true);

        System.out.println(stringBuffer.toString());

        //初始化容量的StringBuffer对象（字符串缓冲区对象）
        StringBuffer sb = new StringBuffer(100);
        sb.append("hello");
        sb.append("world");

        System.out.println(sb);

    }
}
