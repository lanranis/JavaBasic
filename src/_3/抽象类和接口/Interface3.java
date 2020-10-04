package _3.抽象类和接口;

/*
    继承和接口同时出现
 */
public class Interface3 {
    public static void main(String[] args) {
        Flyable cat = new Cat();
        cat.fly();

        Flyable pig = new Pig();
        pig.fly();
    }
}

class Animal{
}

//可飞翔的接口，能插拔的是接口
//接口通常模拟的是行为动作
interface Flyable{ void fly();}

//动物类子类：猫类
class Cat extends Animal implements Flyable{
    public void fly(){
        System.out.println("I am a flyable cat");
    }
}

//蛇类，不相让蛇飞，可以不实现Flyable接口
//没有这个接口表示没有翅膀，没有插翅膀，没有飞行能力
class Snake extends Animal{
}

//猪类，想要有飞行能力就要插上这个接口
class Pig extends Animal implements Flyable{
    public void fly(){
        System.out.println("I am a flyable pig");
    }
}