package Java进阶.Integer;
/*
1、java中为8种基本数据类型又对应准备了8种包装类，属于引用数据类型，父类是Object类
2、为什么提供8中包装类？
    因为8种基本数据类型不够用，所以SUN又提供了8中包装类型

 */
public class IntegerTest1 {
    public static void main(String[] args) {
        //有没有这种需求：调用doSome()方法的时候需要传一个数字进去
        //但是数字属于基本数
        //可见doSome()方法无法接收基本数据类型的数字。所以可以传一个数字对据类型，而doSome()方法参数的类型是Object应的包装类进去
        doSome(new Integer(1));
    }

    public static void doSome(Object obj){
        System.out.println(obj);
    }
}
