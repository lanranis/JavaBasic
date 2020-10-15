package exceptions异常;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/*
关于try...catch中的finally字句：
    1、在finally字句中的代码是最后执行的，并且一定会执行的，即使try语句中出现了异常
        finally字句必须和try...catch 一起出现，不能单独编写
    2、finally语句通常使用在哪些情况下？
        通常在finally语句块中完成资源的关闭，因为finally中的代码比较有保障

 */
public class ExceptionTest9 {
    public static void main(String[] args) {

        FileInputStream fis = null;
        try {
            fis = new FileInputStream("C:\\Users\\User\\Desktop\\考生健康声明卡及安全考试承诺书.docx");

            String s = null;
            //这里会出现空指针异常
            s.toString();

        }catch (FileNotFoundException e){
            e.printStackTrace();
        }finally {
            //流使用完需要关闭,因为流是占用资源的
            if(fis != null){ //避免空指针异常关闭
                try {
                    fis.close();
                    System.out.println("流已关闭");
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
