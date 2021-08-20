package IO流.File;

import java.io.File;
import java.io.IOException;

public class FileTest {
    public static void main(String[] args) {

        File f = new File("D:\\file");

        // 判断是否存在
        System.out.println(f.exists());

        // 如果 D:/file 不存在，则以文件的形式创建出来
/*        if(!f.exists()) {
            // 以文件的形式创建
            try {
                f.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }*/

        // 如果不存在 D:/file 不存在，则以目录的形式创建出来
/*        if(!f.exists()){
            // 以目录的形式新建
            f.mkdir();
        }*/

        // 创建多重目录
/*        File ff = new File("D:/a/b/c/d/e/f/g");
        if(!ff.exists()){
            ff.mkdir();
        }*/

    }
}
