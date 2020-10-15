package exceptions异常;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
/*
1、catch后面的小括号中的类型可以是具体的异常类型，也可以是该异常类型的父类型
2、catch可以写多个，建议catch的时候，精确地一个个处理，这样有利于程序的调试
3、catch写多个的时候，从上到下，必须遵守从小到大
 */
public class ExceptionTest7 {
    public static void main(String[] args) {

    // 1
        try{
            FileInputStream fis = new FileInputStream("C:\\Users\\Uer" +"\n" +
                    "                \"Desktop\\考生健康声明卡及安全考试承诺书.docx");
        }catch(FileNotFoundException e){
            System.out.println(e);
        }

    // 2
        try{
            //创建输入流
            FileInputStream fis = new FileInputStream("C:\\Users\\Uer" +"\n" +
                    "                \"Desktop\\考生健康声明卡及安全考试承诺书.docx");
            //读文件
            fis.read();
        }catch(FileNotFoundException e){
            System.out.println("文件不存在！");
        }catch (IOException e){
            System.out.println("读文件错误！");
        }

/*  3
        编译报错：没有遵守自上而下的从小到大

        try{
            //创建输入流
            FileInputStream fis = new FileInputStream("C:\\Users\\Uer" +"\n" +
                    "                \"Desktop\\考生健康声明卡及安全考试承诺书.docx");
            //读文件
            fis.read();
        }catch (IOException e){
            System.out.println("读文件错误！");
        }catch(FileNotFoundException e){
            System.out.println("文件不存在！");
        }*/

    // 4  JDK8新特性
        try{
            //创建输入流
            FileInputStream fis = new FileInputStream("C:\\Users\\Uer" +"\n" +
                    "                \"Desktop\\考生健康声明卡及安全考试承诺书.docx");
            System.out.println(100 / 0);
        }catch (FileNotFoundException | ArithmeticException |NullPointerException e){
            System.out.println("文件不存在？数学异常？空指针异常？");
        }

    }
}
