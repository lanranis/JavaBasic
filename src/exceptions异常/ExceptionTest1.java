package exceptions异常;
/*
1、什么是异常，java一同异常处理机制有什么用？
    以下程序发生了不正常的现象，而这种不正常的情况叫做：异常
    java语言提供了异常处理方式，java把异常信息打印输出到控制台上，供程序员参考
    程序员根据异常信息对程序进行修改，让程序更加健壮

2、以下程序控制台会出现：
    Exception in thread "main" java.lang.ArithmeticException: / by zero
	    at exceptions异常.ExceptionTest1.main(ExceptionTest1.java:16)

	这个信息被我们称为：异常信息。这个信息由JVM 打印
 */
public class ExceptionTest1 {
    public static void main(String[] args) {

        int a = 10;
        int b = 0;

        //实际上JVM在执行到此处的时候，会创建异常对象：new ArithmeticException("/by zero")
        //并且JVM将new的异常对象抛出，打印输出信息到控制台
        int c = a / b;
        System.out.println(a + "/" + b + "=" + c);

        //观察到异常信息后，对程序进行修改，更加健壮
    }
}
