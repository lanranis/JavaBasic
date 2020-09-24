package four.polymorphism;

import four.inheritance.override.Animal;
import four.inheritance.override.Cat;

/*
关于java中多态语法机制：
    1、Animal、Cat、Bird三个类之间的关系：
        Cat继承Animal
        Bird继承Animal
        Cat和Animal之间没有任何继承关系

    2、面向对象三大特征：
        封装、继承、多态

    3、关于多态中涉及到的几个概念：
        向上转型（upcasting）
            子类型 --> 父类型
            被称为：自动类型转换（严格意义不是这个说法）

        向下转型（downcasting）
            父类型 --> 子类型
            被称为：强制类型转换（需添加强制转换符）

    注意：无论是向上转型还是向下转型，两种类型之间必须要有继承关系
         没有继承关系，编译无法通过
 */
public class Polymorphism {
    public static void main(String[] args) {
        //使用多态语法机制：
        /*
        1、Animal和Cat之间存在继承关系，Animal是父类，Cat是子类
        2、Cat is a Animal
        3、new Cat() 创建的对象是Cat,a2这个引用的数据类型是Animal，可见它们进行了类型转换
        4、子类型转换成父类型，称为向上转型
        5、java中允许这种语法：父类型引用指向子类型对象
         */
        Animal a2 = new Cat();

        /*
         1、java程序分为编译阶段和运行阶段

         2、先分析编译阶段，再分析运行阶段，编译无法通过，也就无法运行

         3、编译阶段 编译器 检查a2这个引用的数据类型是Animal，由于Animal.class
         字节码当中有move方法，所以编译通过，这个过程称为静态绑定，编译阶段绑定。
         只有静态绑定成功之后才有后续的运行

         4、在java运行阶段，JVM堆内存中真实创建的对象是Cat对象，那么以下程序在运行阶段
         一定会调用Cat对象的move()方法，此时发生了程序的动态绑定,运行阶段绑定

         5、无论Cat类有没有重写move方法，运行阶段一定调用的是Cat对象的move方法，因为底层
         真实对象就是Cat对象

         6、父类型引用指向子类型对象的这种机制导致程序存在编译阶段绑定和运行阶段绑定两种不同的心态
         这种机制称为多态语法机制
         */
        a2.move();
        /*
        分析以下程序为什么不能调用？
            因为编译阶段编译器检测到a2的类型是Animal类型，从Animal.class字节码文件中查找catchMouse()
            方法，最终没有找到该方法，导致静态绑定失败，没有绑定成功，也就是说编译失败。
         */
        //a2.catchMouse();
    }
}
