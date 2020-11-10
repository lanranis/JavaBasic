package Java进阶.匿名内部类;
/*
匿名内部类：
    1、什么是内部类？
        内部类：在类的内部又重新定义了一个类。被称为内部类

    2、内部类的分类
        静态内部类：类似于静态变量
        实例内部类：类似于实例变量
        局部内部类；类似于局部变量

    3、使用内部编写代码，可读性很差，能不用尽量不用

    4、匿名内部类：局部内部类的一种，因为这个类没有名字而得名

    5、学习内部类主要是在阅读别人代码的时候能够理解，并不代表一定要这样写。
        因为匿名类有两个缺点：
            1.太复杂，太乱，可读性差
            2.没有名字，不能重复使用
        只要记住这种写法就可以了
 */
public class InnerClass {

    //该类在类的内部，所以称为内部类
    //由于前面有static，称为"静态内部类"
    static class Inner1{}

    //没有static称为"实例内部类"
    class Inner2{}

    public void doSome(){
        //该类在方法的内部，称为"局部内部类"
        class Inner3{}
    }

    public void doOther(){
        //doSome()方法中的局部内部类Inner3，在doOther()中不能使用
    }

    public static void main(String[] args) {
        Math m = new Math();

        //合并（这样的写法表示这个是有类名的，类名是:ComputerImpl）
        //m.mySum(new ComputeImpl(),100,200);

        // 使用匿名内部类，表示这个ComputerImpl这个类没有名字了
        // 表面上好像接口可以创建对象，实际上并不是接口可以创建对象
        // 后面的 {} 代表了对接口的实现
        // 不建议使用匿名内部类，因为一个类没有名字无法重复使用，代码乱，可读性差
        // 其实是 new [匿名] implements Compute
        m.mySum(new Compute() {
            @Override
            public int sum(int a, int b) {
                return a + b;
            }
        },100,200);
    }
}

interface Compute{
    int sum(int a,int b);
}

class ComputeImpl implements Compute{
    public int sum(int a,int b){
        return a + b;
    }
}

class Math{
    public void mySum(Compute c,int a,int b){
        int retValue = c.sum(a,b);
        System.out.println(a + "+" + b + "=" + retValue);
    }
}
