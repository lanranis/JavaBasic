package 设计模式.原型模式;

/**
 * @Author lanRan
 * @Date 2021/8/18 19:29
 * @Version 1.0
 **/
public class Prototype{
    Prototype() {
        System.out.println("具体原型类【创建】成功");
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        System.out.println("具体原型类【复制】成功");
        return super.clone(); //运行在这里的时候抛出异常
    }

    public static void main(String[] args) throws CloneNotSupportedException {
        Prototype p1 = new Prototype();
        Prototype p2 = (Prototype) p1.clone();
        System.out.println("p1 == p2? ==> " + (p1 == p2));
    }
}
