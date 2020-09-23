package four.constructor;

import com.sun.scenario.effect.impl.sw.sse.SSEBlend_SRC_OUTPeer;
import com.sun.xml.internal.ws.api.model.wsdl.WSDLOutput;

/**
 * 1、构造方法的作用：
 *      1、创建对象
 *      2、创建对象的同时，初始化实例变量的内存空间【给实例变量赋值】
 *
 *2、成员变量之实例变量，属于对象级别的变量，这种变量必须先有对象才有实例变量
 * 3、实例变量在没有手动赋值时，系统默认赋值，那么这个系统默认赋值是在什么时候完成的？
 *      -是在类加载的时候吗？
 *          不是，因为类加载时只只加载了代码片段，还没来得及创建对象，
 *          所以此时实例变量并没有初始化
 *      -实际上，实例变量的内存空间是在构造方法执行过程中完成开辟的和进行初始化的
 *      -系统在默认赋值的时候，也是在构造方法执行过程中完成的
 */
public class Constructor2 {
    //多行操作 Alt + caps lock + 左键
    public static void main(String[] args) {
        System.out.println("郑智伟好帅啊");
        System.out.println("郑智伟好帅啊");
        System.out.println("郑智伟好帅啊");
    }
}
