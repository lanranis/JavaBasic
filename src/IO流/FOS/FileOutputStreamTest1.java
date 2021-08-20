package IO流.FOS;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileOutputStreamTest1 {
    public static void main(String[] args) {
        FileOutputStream fos = null;

        try {
            // myFile文件不存在的时候会自动新建！
            //fos = new FileOutputStream("src/myFile");
            // 加一个参数 true,表示以追加的方式在文件末尾写入，不会清空原文件内容
            fos = new FileOutputStream("src/myFile",true);
            byte bytes[] = {97,98,99,100,101};
            // 将byte数组全部写出,这种方式谨慎使用，这种方式会先将源文件清空，然后重新写入
            fos.write(bytes);
            // 将byte数组部分写出
            fos.write(bytes,0,3);

            String s = "我是一个中国人";
            //将字符串转为byte数组
            byte bs[] = s.getBytes();
            fos.write(bs);

            // 写完之后一定要刷新
            fos.flush();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (fos != null) {
                try {
                    fos.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

    }
}
