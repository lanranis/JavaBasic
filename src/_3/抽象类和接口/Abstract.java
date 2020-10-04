package _3.抽象类和接口;

/*
类到对象是实例化，对象到类是抽象

抽象类：
    1、什么是抽象类？
        类和类之间具有共同的特征，将这些共同特征提取出来，形成的就是抽象类
        类本身是不存在的，所以抽象类无法创建对象（无法实例化）

    2、抽象类属于什么类型？
        抽象类也属于引用数据类型

    3、抽象类怎么定义？
        语法：
            [修饰符列表] abstract class 类名{
                类体;
            }

    4、抽象类无法实例化，无法创建对象，所以抽象类是用来被子类继承的

    5、final和abstract不能同时使用，这两个关键字是对立的
        原因：
            如果一个非抽象类是一个抽象类的子类，那么它必须重写父类中的抽象方法，给出方法体，
            若用final关键字修饰方法，那么在子类就必须重写父类中的抽象方法，此时就会产生错误

    6、抽象类的子类也可以是抽象类

    7、抽象类虽然无法实例化，但是抽象类有构造方法，这个构造方法供子类使用

    8、抽象类关联到一个概念：抽象方法，什么是抽象方法？
       抽象方法表示没有实现的方法，没有方法体的方法（只允许声明，不允许实现），例如：
            public abstract void doSome();
            抽象方法的特点是：
                1、没有方法体，以分号结尾
                2、修饰符是abstract关键字

    9、抽象类中可以包括：非抽象方法和抽象方法，抽象方法必须出现在抽象类中

    10、如果一个abstract类是另一个abstract类的子类，它可以重写父类的abstract方法，也可以继承这个abstract方法

    重要结论：一个非抽象的类继承抽象类，必须将抽象类中的抽象方法实现。


 */
public class Abstract {
    public static void main(String[] args) {
        //错误：Account是抽象类，无法实例化
        //Account act = new Account();
        CreditAccount ca = new CreditAccount();
        ca.move();
    }
}

//银行账户类
abstract class Account{
    public abstract void move();
}

//子类继承抽象类，子类可以实例化对象
class CreditAccount extends Account{
    //将父类中继承过来的抽象方法进行覆盖/重写，就是把抽象的方法实现了
    public void move(){
        System.out.println("子类方法");
    }
}


