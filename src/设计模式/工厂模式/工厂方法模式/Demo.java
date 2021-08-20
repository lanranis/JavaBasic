package 设计模式.工厂模式.工厂方法模式;

/**
 * @Author lanRan
 * @Date 2021/8/12 13:32
 * @Version 1.0
 **/

//接口（抽象产品类）
interface Mouse {
    void sayHi();
}
//实现类（具体实现类）
class HpMouse implements Mouse {
    @Override
    public void sayHi(){System.out.println("HpMouse");}
}
class DellMouse implements Mouse {
    @Override
    public void sayHi(){System.out.println("DellMouse");}
}
//抽象工厂
interface Factory {
    Mouse createMouse();
}
//具体工厂
class DellMouseFactory implements Factory {
    @Override
    public Mouse createMouse() {
        return new DellMouse();
    }
}
class HpMouseFactory implements Factory {
    @Override
    public Mouse createMouse() {
        return new HpMouse();
    }
}
//演示
public class Demo {
    public static void main(String[] args){
        Factory dellMouseFactory = new DellMouseFactory();
        Mouse dellMouse = dellMouseFactory.createMouse();
        dellMouse.sayHi();

        Factory hpMouseFactory = new HpMouseFactory();
        Mouse hpMouse = hpMouseFactory.createMouse();
        hpMouse.sayHi();
    }
}