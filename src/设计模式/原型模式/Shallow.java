package 设计模式.原型模式;

/**
 * @Author lanRan
 * @Date 2021/8/19 16:34
 * @Version 1.0
 **/
public class Shallow implements Cloneable{
    public String name;
    public Apple apple;
    public Shallow(String name,Apple apple){this.name = name;this.apple = apple;}

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public static void main(String[] args) throws CloneNotSupportedException {
        Apple a = new Apple(4399, "iPhone12");
        Shallow s = new Shallow("zzw",a);
        Shallow s1 = (Shallow)s.clone();
        System.out.println("克隆对象引用变量和原来对象引用变量比较：");
        System.out.println(s.apple == s1.apple);
    }
}
class Apple{
    int price;
    String name;

    public Apple(int price, String name) {
        this.price = price;
        this.name = name;
    }
}
