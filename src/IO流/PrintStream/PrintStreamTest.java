package IO流.PrintStream;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;

//java.io.PrintStream：标准的字节输出流，默认输出到控制台；
public class PrintStreamTest {
    public static void main(String[] args) throws FileNotFoundException {
        // 联合起来写
        System.out.println("hello world");

        // 分开写
        PrintStream ps = System.out;
        ps.println("hello zhangsan");
        ps.println("hello lisi");
        ps.println("hello wangwu");

        // 标准输出流不需要手动close()关闭

        //这些都是System类使用过的方法和属性
/*        System.gc();
        System.currentTimeMillis();
        System.exit(0);
        System.arraycopy();
        PrintStream ps2 = System.out;*/

        // 可以改变输出方向吗？可以的
        // 标准输出流不再指向控制台，而是指向log文件
        PrintStream printStream = new PrintStream(new FileOutputStream("log"));
        // 修改输出方向，将输出方向修改到log文件
        System.setOut(printStream);
        // 输出内容到log文件
        System.out.println("hello world1");
        System.out.println("hello world2");
        System.out.println("hello world3");

    }
}
