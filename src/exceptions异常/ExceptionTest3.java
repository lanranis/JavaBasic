package exceptions异常;

public class ExceptionTest3 {
    public static void main(String[] args) {

        /*
            程序执行到此处发生了ArithmeticException异常，底层new了一个ArithmeticException
            异常对象，然后抛出，由于是main方法调用了 100 / 0，所以这个异常抛给了main方法，
            main方法没有处理，将这个异常自动抛给了JVM,JVM最终自动终止程序

            ArithmeticException继承RuntimeException，属于运行时异常，在编写程序阶段不需要
            对这种异常进行预先处理
         */

        System.out.println(100 / 0);

        //这里的"Hello world"没有输出，没有执行
        System.out.println("Hello world");
    }
}
