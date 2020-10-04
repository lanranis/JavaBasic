package _3.抽象类和接口;

/*接口基础语法：
    1、类和类之间叫做继承，类和接口之间叫做实现（仍可以将实现看做继承）
    2、继承使用extends关键字完成,实现使用implements关键字完成
    3、当一个非抽象类实现接口时，必须将接口中所有的抽象方法实现（重写/覆盖）
    4、接口之间可以实现多继承（extends），类和接口之间也可以实现多继承（implements）

    重点：一个类同时可以实现多个接口，这种机制弥补了java中类和类只支持单继承
         现实世界存在多继承，java中的多继承弥补了单继承带来的缺陷

    之前有一个结论：
        无论是向上转型还是向下转型，两种类型之间必须要有继承关系，没有继承关系编译器会报错（这句话不适用于接口方面）
        最终实际上还是和之前一样，需要加 instanceof运算符进行判断，向下转型养成良好习惯
 */
public class Interface2 {
    public static void main(String[] args) {
        //父类型引用指向子类型对象
        Math m = new MathImpl();
        //调用接口中的方法（面向接口编程）
        System.out.println(m.sum(1, 2));
        System.out.println(m.sub(1, 2));

        //多态,都是父类型引用指向子类型对象
        D d = new G();
        E e = new G();
        F f = new G();
        //d.m2(); 编译报错，d中没有m2方法

        H h = new J();
        /*
        接口和接口之间在进行强制类型转换的时候，没有继承关系，也可以强转（编译没问题）
        但是一定要注意，运行时可能会出现ClassCastException异常
        Exception in thread "main" java.lang.ClassCastException: four.抽象类和接口.J cannot be cast to four.抽象类和接口.I
        */
        if (h instanceof I) { I i = (I) h; }
    }
}

//特殊的抽象类，完全抽象的，叫做接口
interface Math{
    double PI = 3.1415926;
    int sum(int a,int b);
    int sub(int a,int b);
}

//编写一个非抽象类，实现接口使用implements关键字完成
class MathImpl implements Math{
    @Override
    public int sum(int a, int b) {
        return a + b;
    }
    @Override
    public int sub(int a, int b) {
        return a - b;
    }
}

interface D{void m1();}
interface E{void m2();}
interface F{void m3();}

//类实现多个接口，其实类似于多继承
class G implements D,E,F{
    public void m1(){}
    public void m2(){}
    public void m3(){}
}

interface H{}
interface I{}
class J implements H{}