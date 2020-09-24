package four.inheritance;
/*
关于java语言中的继承：
    1、继承是面向对象三大特征之一，三大特征分别是：封装、继承、多态

    2、继承"基本"作用是：代码复用。但是继承最"重要"的作用是：有了继承才有以后的"方法的覆盖"和"多态机制"

    3、继承语法格式：
        [修饰符列表] class 类名 extends 父类名{
            类体 = 属性 + 方法
        }

    4、java语言中的继承只支持单继承，一个类不能同时支持继承多个类，只能继承一个类。在C++中支持多继承

    5、关于继承中的一些术语：
        B类继承A类，其中：
            A类称为：父类、基类、超类、superclass
            B类称为：子类、派生类、subclass

    6、在java语言中子类继承父类都继承哪些数据？
        - 私有(private)不支持继承
        - 构造方法不支持继承
        - 其他数据都可以被继承

    7、虽然java语言当中支持单继承，但是一个类也可以"间接"继承其他类，例如：
        C extends B{
        }
        B extends A{
        }
        A extends T{
        }
        C直接继承B类，但是C类间接继承T、A类

    8、java语言中假设一个类没有继承任何类，该类默认继承JavaSE库中提供的java.lang.Object类
       java语言中任何一个类都有Object类的特征
 */

public class Extend {
    public static void main(String[] args) {
        //继承Object类测试
        Extend et = new Extend();
        //编译通过，说明可以调用toString方法，Extend类中有toString方法，从Object类中继承过来的
        String s  = et.toString();
        System.out.println(s);//four.extend.Extend@1b6d3586

        CreditAccount act = new CreditAccount();
        act.setActno("act-001");
        //以下两个方法是 CreditAccount 继承了 Account 中的 public 权限的数据（变量和方法）
        act.setCredit(-1000.0);
        act.setBalance(1);

        System.out.println(act.getActno()+","+act.getBalance()+","+act.getCredit());
    }
}
