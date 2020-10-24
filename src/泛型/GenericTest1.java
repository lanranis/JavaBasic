package 泛型;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/*
1、JDK5.0之后推出的新特性：泛型
2、泛型这种语法机制，只在程序编译阶段起作用，只是给编译器参考的。（运行阶段泛型没用！）
3、使用了泛型有什么好处？
    第一：集合中存储的元素类型统一了
    第二：从集合中取出的元素是泛型的类型，不需要进行大量的”向下转型“！
4、使用了泛型有什么缺点？
    导致集合中存储的元素缺乏多样性
    大多数业务中，集合中元素的类型还是统一的，所以这种泛型特性被大家认可
 */
public class GenericTest1 {
    public static void main(String[] args) {
        //不使用泛型机制，分析程序存在缺点
/*      List myList = new ArrayList();
        Cat c = new Cat();
        Bird b = new Bird();

        myList.add(c);
        myList.add(b);

        //遍历集合，取出每个Animal，让它move
        Iterator it = myList.iterator();
        while(it.hasNext()){
            //没有这个语法，通过迭代器取出来的就是Object
            //Animal a = it.next();

            Object obj = it.next();

            //obj 中没有move方法，无法调用，需要向下转型！
            if(obj instanceof Animal){
                Animal a = (Animal)obj;
                a.move();
            }
        }*/

        //使用JDK5之后的泛型机制
        //使用泛型 List<Animal>之后，表示List集合汇总只允许存储Animal类型的数据
        //泛型用来指定集合中存储的数据类型
        List<Animal> myList = new ArrayList<>();

        //指定List集合中只能存储Animal，表示List集合值允许存储Animal类型的数据
        //这样用了泛型之后，集合中元素的数据类型就更加统一了
        //myList.add("abc");

        Cat c = new Cat();
        Bird b = new Bird();
        myList.add(c);
        myList.add(b);

        //这个表示迭代器是Animal类型
        Iterator<Animal> it = myList.iterator();
        while(it.hasNext()){
            //使用泛型之后，每一次迭代返回的数据都是Animal类型
            Animal a = it.next();
            //这里不需要进行强制类型转换了，直接调用
            a.move();

            //调用子类特有的方法还是需要向下转型的
            //Animal a = it.next();
            if(a instanceof Cat){
                Cat c1 = (Cat)a;
                c1.catchMouse();
            }

            if(a instanceof Bird){
                Bird b1 = (Bird)a;
                b1.fly();
            }
        }


    }
}

class Animal{
    public void move(){
        System.out.println("动物在移动！");
    }
}

class Cat extends Animal{
    public void catchMouse(){
        System.out.println("猫抓老鼠！");
    }
}

class Bird extends Animal{
    public void fly(){
        System.out.println("鸟儿在飞翔！");
    }
}