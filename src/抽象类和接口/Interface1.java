package 抽象类和接口;

import java.util.Map;

/*接口基础语法：
    1、接口也是一种引用数据类型，编译之后也是class字节码文件
    2、重点：接口是抽象的，或者可以说接口是特殊的【抽象类】
    3、接口的语法：
        [修饰符列表] interface 接口名{}
    4、接口和接口之间支持多继承，一个接口可以支持多个接口
    5、接口中只包含两部分内容：
        1。常量
        2。抽象方法
    6、接口中所有的元素都是public修饰的（都是公开的）
    7、接口中的抽象方法定义时：public abstract 修饰符可以省略
    8、接口中的常量可以去掉 public static final
    9、接口中不能有方法体
 */
public class Interface1 {
    public static void main(String[] args) {
        System.out.println(Math.PI);
    }
}

interface A{}
interface B{}

//一个接口可以继承多个接口（支持多继承）
interface C extends A,B{}

interface MyMath{
    //常量,接口中随便写一个【变量】就是【常量】
    //public static final double PI = 3.1415926;
    double PI = 3.1415926;

    //抽象方法
    public abstract int sum (int a,int b);

    //接口中都是抽象方法，在编写代码的时候可以省略public abstract
    int sub(int a,int b);
}


