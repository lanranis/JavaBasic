package four.keyWord.superKeyWord;

/*super是一个关键字，全部小写

    this:
        1、this能出现在实例方法中和构造方法中
        2、this的语法是："this.","this()"
        3、this不能使用在静态方法中
        4、this. 大部分情况下是可以省略的
        5、this. 什么时候不能省略？在区分局部变量和实例变量的时候不能省略
        6、this() 只能出现在构造方法的第一行，通过当前构造方法调用"本类"
          中其他构造方法，目的是：代码复用

    super：
        1、super能出现在实例方法中和构造方法中
        2、super的语法是："this.","this()"
        3、super不能使用在静态方法中
        4、super. 大部分情况下是可以省略的
        5、super. 什么时候不能省略？
            子类隐藏了父类中的特征（属性和方法），这时候如果想在子类中访问父类的特征，这个时候super.不能省略
        6、super() 只能出现在构造方法的第一行，通过当前构造方法调用"父类"
          中的构造方法，目的是：代码复用

    super():
        表示通过子类的构造方法调用父类的构造方法
        模拟现实世界中的场景：要想有儿子，必须有父亲

    重要结论：
        当一个构造方法第一行：
            既没有this(),又没有super()的话，默认会有一个super();
            表示通过当前子类的无参构造方法调用父类的无参构造方法
            所以必须保证父类的无参构造方法是存在的

    this() 和 super()不能共存，他们都是只能出现在构造方法的第一行

    父类的构造方法一定是会执行的

    在Java语言中不管是new什么对象，最后基类Object类的无参构造方法一定会执行

    注意：在构造方法执行过程中一连串调用了父类的构造方法，
         父类的构造方法又继续向下调用它的父类的构造方法，但是实际上对象只创建了一个

    思考："super(实参)"到底干什么用？
        初始化当前对象的父类型特征（属性和方法），并不是创建新对象，实际上对象只创建了一个

    super关键字代表什么？
        super关键字代表的就是"当前对象"的那部分父类型特征

    java是怎么区分子类和父类的同名属性？
        this.name：表示当前对象的name属性
        super.name：表示当前对象父类型特征中的name属性

 */
public class SuperKeyWord {
    public void doAnything(){
        //输出"引用"的时候,会自动调用引用的toString()方法
        System.out.println(this);//four.keyWord.superKeyWord.SuperKeyWord@1b6d3586
        //System.out.println(this.toString());

        /*通过这个测试得出结论：
            super 不是引用，super也不是保存内存地址，super也不指向任何对象
            super 只是代表当前对象内部的那一块父类型的特征
         */
        //编译错误：需要‘.’
        //System.out.println(super);
    }

    public static void main(String[] args) {
       Vip v = new Vip("张三");
       v.shopping();

       SuperKeyWord s = new SuperKeyWord();
       s.doAnything();
    }
}

class Vip extends Customer{
    //假设子类也有和父类的样的同名属性，那么就会隐藏父类的属性，这时候需要使用super来调用父类型特征的属性
    String name = "李四";
    public Vip(){}
    public Vip(String name){
        super(name);
    }
    public void shopping(){
        //this表示当前对象，因为继承了父类的变量name的数据，所以子类也可以访问到
        System.out.println(this.name+"正在购物"); //李四正在购物

        //super表示的是当前对象的父类型特征，super是this指向的那个对象中的一块空间
        System.out.println(super.name+"正在购物"); //张三正在购物

        System.out.println(name+"正在购物"); //李四正在购物
    }
}

class Customer {

    String name;
    public Customer(){}
    public Customer(String name){
        this.name = name;
    }
}


