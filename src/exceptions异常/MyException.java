package exceptions异常;
/*
1、SUN提供的JDK内置的异常肯定是不够用的，在实际开发中，有很多业务，
   这些业务出现异常之后，JDK中都是没有和业务挂钩的，那么异常类可以自定义吗？
        可以

2、java中怎么自定义异常？
    两个步骤：
        一：编写一个类继承Exception或RuntimeException
        二：提供两个构造方法，一个无参数的，一个带有String参数的


 */
public class MyException extends Exception{
    public MyException(){super();}
    public MyException(String s){super(s);}
}
