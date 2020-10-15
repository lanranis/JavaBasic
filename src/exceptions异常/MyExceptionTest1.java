package exceptions异常;

public class MyExceptionTest1 {
    public static void main(String[] args) {
        //创建异常对象
        MyException e = new MyException("用户自定义异常类测试！");

        //获取异常简单描述信息
        System.out.println(e.getMessage());

        //打印异常堆栈信息
        e.printStackTrace();
    }
}
