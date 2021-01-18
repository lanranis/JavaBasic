package _1.method;

/** 1、方法代码片段存在哪里？
 *     方法片段属于.class字节码文件的一部分，字节码文件在类加载时，将其放到了方法区当中
 *     所以JVM的三块主要的内存空间中方法区内存最先有数据，存放代码片段
 *
 *  2、方法执行的时候执行过程中内存在那里分配？
 *     代码片段虽然在方法区内存中只有一份，但是可以被重复调用
 *     每调用一次的时候，都会在栈内存中分配
 *
 *     方法在调用的时候，会给该方法分配内存空间，会在栈中发生压栈动作
 *     方法在执行结束时，会将分配给该方法的内存空间释放，此时发生出栈动作
 *     - 压栈：给方法分配内存
 *     - 出栈：释放该方法的内存空间
 *
 *  3、局部变量在运行时，在栈中分配内存给局部变量进行存储
 *
 */
public class Method {

    static int i = 0; // 静态变量，存放在方法区中，只要一份
    public static void main(String[] args) {
        int j = 0;
        method(j);
        System.out.println(i+","+j);
    }
    public static void method(int j){
        System.out.println(i+++","+j++);

        /*System.out.println(i++); 等同于下面的方法
        public void plus(int x = i++){
        System.out.println(x);
        }
         */
    }
}
