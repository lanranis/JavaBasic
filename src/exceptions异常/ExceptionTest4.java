package exceptions异常;

public class ExceptionTest4 {
    public static void main(String[] args) {
        /*
        因为doSome方法声明位置上有：throws ClassNotFoundException
        ClassNotFoundException是Exception的直接子类，属于编译时异常
        在调用的时候必须对这个异常进行预先处理
        如果不处理，编译器会报错：Unhandled exception: java.lang.ClassNotFoundException
         */
        //doSome();

    }


    /**
     * doSome方法在方法声明位置使用了：throws ClassNotFoundException
     * 这个代码表示doSome方法在执行过程中，有可能出现ClassNotFoundException异常
     * 这个异常叫做没有找到类异常
     * 这个异常直接父类是：Exception，所以ClassNotFoundException属于编译时异常
     * @throws ClassNotFoundException
     */
    public static void doSome()throws ClassNotFoundException{
        System.out.println("ClassNotFoundException!");
    }
}
