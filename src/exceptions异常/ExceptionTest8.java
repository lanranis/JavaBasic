package exceptions异常;
/*
异常对象有两个非常重要的方法：
    获取异常简单的描述信息：
        String msg = exception.getMessage();

    打印异常追踪的堆栈信息：
        exception.printStackTrace();
 */
public class ExceptionTest8 {
    public static void main(String[] args) {
        NullPointerException e = new NullPointerException("空指针异常");

        //获取简单的描述信息，这个信息实际上就是构造方法上面String参数
        System.out.println(e.getMessage());

        /*
        打印异常堆栈信息:
        java.lang.NullPointerException: 空指针异常
        	at exceptions异常.ExceptionTest8.main(ExceptionTest8.java:12)

        java后台打印异常堆栈信息的时候，采用了异步线程的方式打印
       */
        e.printStackTrace();
    }
}
