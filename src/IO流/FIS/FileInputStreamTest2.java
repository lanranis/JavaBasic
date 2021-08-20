package IO流.FIS;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class FileInputStreamTest2 {
    public static void main(String[] args) {
        FileInputStream fis = null;

        try {
            //文件位于src路径下
            fis = new FileInputStream("src/file"); //文件内容：abcdef

            // 开始读，使用byte数组，一次读取多个字节，最多读取“数组.length”个字节；
            byte[] b = new byte[4]; // 准备一个4个长度的byte数组，一次最多读取4个字节；
            int read = fis.read(b); // 这个返回值返回的是字节的数量，不是字节本身

            // 第一次读取到4个字节
            System.out.println(read); // 4
            // 是String的构造方法，将字节数组全部转换为字符串
            //System.out.println(new String(b)); // abcd

            // 不应该全部都转换，应该是读取了多少个字节就转换多少个
            // 使用String的另外一个构造方法
            System.out.println(new String(b,0,read));

            read = fis.read(b);
            //第二次读取到2个字节
            System.out.println(read); // 2
            //System.out.println(new String(b)); // efcd
            System.out.println(new String(b,0,read));

            System.out.println(fis.read(b)); // -1，一个字节都没有读到就返回-1


        } catch (IOException e) {
            e.printStackTrace();
        }finally{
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
