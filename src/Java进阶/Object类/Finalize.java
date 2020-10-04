package Java进阶.Object类;

/* 已经过时的API
关于Object类中的finalize()方法 （了解即可）
    1、在Object类中的源代码：
        protected void finalize() throws Throwable{}
        GC：负责调用finalize()方法

    2、finalize()方法只有一个方法体，没有代码，是protected修饰的

    3、这个方法不需要程序员手动调用，JVM的垃圾回收器负责调用这个方法

    4、finalize()方法的执行时机：
        当一个java对象即将被垃圾回收器回收的时候，垃圾回收器负责调用finalize()方法

    5、finalize()方法实际上是SUN公司为程序员准备的一个时机，垃圾销毁时机。
        如果希望在对象销毁时机执行一段代码的时候，这段代码要写到finalize()方法中

    6、静态代码块的作用是什么？
        static{
            方法体;
        }
        静态代码块在类加载的时候执行，并且只执行一次，这是类加载时机

        finalize()方法同样也是一个时机，是垃圾回收时机

    7、
 */
public class Finalize {
    public static void main(String[] args) {
        Person p = new Person();
        p = null;
    }
}

class Person{

    //重写finalize()方法
    //Person类型的对象被垃圾回收器回收的时候，垃圾回收器负责调用p.finalize();
    @Override
    protected void finalize() throws Throwable {
        System.out.println("即将被销毁！");
    }
}
