package IO流.FIS;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/**
 * java.io.InputStream：
 *      1.字节输入流，万能的，任何类型的文件都可以采用这种流来读取
 *      2.字节的方式，完成输入的操作，完成读的操作）（硬盘 ---> 内存）
 *
 */
public class FileInputStreamTest {
    public static void main(String[] args) {
        // 创建文件直接输入流
        FileInputStream fis = null;
        try {
            // 以下第一个\表示转义字符
            //fis = new FileInputStream("F:\\file.txt");

            // 这种方式和上一种的方式获取路径的方式是一样的
            fis = new FileInputStream("F:/file.txt");

            // 开始读
            int readData = 0;
            // 读到文件末尾时，再次读取读不到任何数据，此时会返回-1
            while((readData = fis.read())!= -1){ //这个方法的返回值是读取到字节本身
                System.out.println(readData);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }finally{
            // 关闭流的前提是：流不是空
            if (fis == null) {
                try {
                    fis.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
