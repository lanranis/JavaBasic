package four.keyWord.thisKeyWord;

/**关于java语言中this关键字：
 *      1、this是一个关键字，翻译为：这个
 *      2、this是一个引用，是一个变量，this变量保存了内存地址指向了自身，this存储在JVM堆内存java对象内部
 *      3、创建任意个对象，每一个对象都有this，也就是每个this都是不同的
 *      4、this可以出现在“实例方法”当中，this指向当前正在执行这个动作的对象（this表示当前对象）
 *      5、static在多数情况下可以省略不写
 *      6、this不能使用在带有static的方法当中
 *      7、带有static的方法不能访问实例变量和实例方法，因为实例变量和实力方法需要对象的存在
 *      8、this什么时候不能省略？
 *          用来区分实例变量和局部变量的时候，this不能省略
 */

public class ThisKeyword {
    //没有static关键字的方法被称为“实例方法”，实例方法的访问：“引用.方法名”
    //没有static关键字的变量被称为“实例变量”，实例变量的访问：“引用.变量名”

    public static void main(String[] args) {
        //调用doSome方法（修饰符列表上有static）
        //采用“类名.”的方式访问，显然这个方法在执行的时候不需要对象的参与
        Customer.doSome();
    }
}

class Customer{
    //姓名【堆内存的对象内部中存储，所以访问时必须先创建对象，通过引用的方式访问】
    String name;

    //以下方法为实例方法，因为每个客户在购物时，最终的结果时不同的，所以这个动作完成时必须有对象的参与
    public void shopping(){
        System.out.println(name);
    }

    //带有static
    public static void doSome(){
        /*
        在执行过程中没有“当前对象”，因为带有static的方法是通过类名的方式访问的
        或者说上下文没有“当前对象”，自然也不存在this（this表示的是当前正在执行这个动作的对象）

        以下程序为什么编译报错？
        doSome方法调用不是对象去调用，而是通过类名调用，执行过程中没有“当前对象”
        name是一个“实例变量”，以下代码的含义是：访问当前对象的name，没有当前对象，自然也不能访问当前对象的name
         */
        //System.out.println(name);
    }

    //静态方法调用实例变量
    public static void doOther(){
        Customer c = new Customer();
        System.out.println(c.name);
    }
}

/**
 * 9、this可以用在哪里？
 *      1.可以在实例方法中使用，代表当前对象【语法格式：this.】
 *      2.可以在构造方法中使用，通过当前构造方法调用其他构造方法【语法格式：this(实参)】
 *
 * 重点：this()这种语法只能出现在构造方法第一行
 */
class Date{
    private int year;
    private int month;
    private int day;

    //构造函数
    public Date(int year, int month, int day) {
        this.year = year;
        this.month = month;
        this.day = day;
    }
    /**
     * 需求：当程序员调用以下无参数的构造方法时，默认创建日期 1970-10-1
     */
    public Date(){
        /*
        this.year = 1970;
        this.month = 10;
        this.day = 1;
         */
        //以上代码可以通过调用另一个构造方法来完成
        //但前提是不能创建新的对象，以下代码表示创建了一个新的对象
        //new Date(1970,10,1);

        //需要使用以下的语法来完成构造方法的调用
        //这种方式不会创建新的java对象，但同时又可以调用其他构造方法
        this(1970,10,1);
    }
}
