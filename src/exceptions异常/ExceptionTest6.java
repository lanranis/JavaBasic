package exceptions异常;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
/*
注意：只要异常没有捕捉，采用上报的方式，此方法的后续代码不会执行
另外：try语句中的某一行出现异常，该行后面的代码不会执行
 */

public class ExceptionTest6 {
    public static void main(String[] args) {
        System.out.println("main begin");
        try {
            m1();
            //以上代码出异常，直接进入catch语句块执行,sout语句不执行
            System.out.println("hello world");
        } catch (FileNotFoundException e) {
            //这个分支可以使用e引用，e引用保存的内存地址是那个new出来的异常对象的内存地址
            //在catch分支中处理异常
            System.out.println("文件不存在，可能路径错误！");
        }
        //catch分支把异常抓住之后，这里的代码会继续执行
        System.out.println("main over");
    }

    private static void m1() throws FileNotFoundException{
        System.out.println("m1 begin");
        m2();
        //以上代码出异常，这里是无法执行的
        System.out.println("m1 over");
    }


    /*
    抛FileNotFoundException的父对象IOException是可以的，
    因为IOException包括FileNotFoundException
     */
    private static void m2() throws FileNotFoundException{
        System.out.println("m2 begin");
        m3();
        //以上代码出异常，这里是无法执行的
        System.out.println("m2 over");
    }

    //throws后面可以抛出多个异常，用逗号隔开
    //private static void m3() throws FileNotFoundException ,ClassNotFoundException{
    private static void m3() throws FileNotFoundException {
        /*
        编译器报错的原因：
            第一：这里调用了一个构造方法：FileInputStream(String name)
            第二：这个构造方法的声明位置上有：throws FileNotFoundException
            第三：通过类的继承结构看到：FileNotFoundException父类是IOException
                 IOException的父类是Exception
                 所以FileNotFoundException是编译时异常

        错误原因：编译时异常要求程序员编写程序阶段必须对它进行处理，不处理编译器就会报错

        一个方法体当中的代码出现异常之后，如果上报，此方法结束
         */
        new FileOutputStream("C:\\Users\\Uer\\" +
                "Desktop\\考生健康声明卡及安全考试承诺书.docx");
    }
}
