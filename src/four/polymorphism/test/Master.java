package four.polymorphism.test;
// 这种方式没有使用java语言中的多态机制
// 存在的缺点：Master的扩展性很差，因为只要加一个新从宠物，Master就需要添加新的方法

/*public class Master {
    public void breed(Cat c){
        c.eat();
    }
    public void breed(Dog d){
        d.eat();
    }
}*/

//降低程序的耦合度【解耦合】，提高程序的扩展力
public class Master {
    public void breed(Pet p){
        p.eat();
    }

}