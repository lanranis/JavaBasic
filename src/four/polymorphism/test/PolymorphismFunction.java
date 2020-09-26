package four.polymorphism.test;

/*
多态在实际开发中的作用，以主人喂养宠物为例说明多态的作用：
    1、分析：
        主人【类】
        主人可以喂养宠物，主人有喂养这个动作
        宠物【类】
        宠物可以吃东西，宠物有吃东西这个动作

    2、面向对象的核心：定义好类，将类实例化为对象，给一个环境驱使，
    让各个对象之间协作区其阿里形成一个系统。

    3、多态的作用是什么？
        降低程序的耦合度，提高程序的扩张力
        父类型引用指向子类型对象

    核心：面向抽象编程，尽量不要面向具体编程

 */
//Master主人类面向的是一个抽象的Pet，不再面向具体宠物
public class PolymorphismFunction {

    public static void main(String[] args) {
        //创建主人对象
        Master zhangsan = new Master();

        //创建猫对象
        Cat tom = new Cat();
        //主人喂养猫
        zhangsan.breed(tom);
        //zhangsan.breed(new Cat());

        //创建小狗对象
        Dog dog = new Dog();
        //主人喂养小狗
        zhangsan.breed(dog);
        //zhangsan.breed(new Dog());

        zhangsan.breed(new Snake());
    }
}
