package IO流.FIS;

import java.io.FileInputStream;
import java.io.IOException;

/**
 * FileInputStream中常用方法：
 * int available()：返回流当中剩余的没有读到的字节数量
 * long skip(long n)：跳过几个字节不读
 */
public class FileInputStreamTest4 {
    public static void main(String[] args) {
        FileInputStream fis = null;

        try {
            fis = new FileInputStream("src\\file1");

            // available()方法可以用来读取文件字节总数量，当文件比较小时，可以用来一次性读取文件内容
            // 读取1个字节
            //int readCount = fis.read();
            // 还剩下多少个字节没有读 5
            ///System.out.println("剩下多少个字节没有读："+fis.available());

            fis.skip(1); //跳过一个字节不读，所以读取结果就是bcdef

            byte bytes[] = new byte[fis.available()];
            int readCount = fis.read(bytes);
            System.out.println(new String(bytes));

        } catch (IOException e) {
            e.printStackTrace();
        }finally {
            if (fis != null) {
                try {
                    fis.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
