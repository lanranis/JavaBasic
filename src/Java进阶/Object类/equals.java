package Java进阶.Object类;

import java.util.Objects;

/*
关于Object类中的equals方法
    1、equals方法的源码
        public boolean equals(Object obj){
            return (this == obj);
        }
        equal判断两个对象是否相等

    2、需要研究一下Object类的默认equals方法是否够用？
        不够用。 因为Object类中的equals()方法默认是使用 "=="的方式进行
               比较两个对象的内存地址，所以不能用来比较对象

    3、判断两个java对象是否相等，不能使用"==",因为"=="比较的是两个对象的地址


 */
public class equals {
    public static void main(String[] args) {
        int a = 1;
        int b = 1;
        // 基础数据类型，直接比较的是变量中存储的值是否相等
        System.out.println(a == b);

        // 如果作用于引用数据类型，则比较的是所指向的对象的地址（即是否指向同一个对象）
        Time t1 = new Time(2020,10,4); // t1 = 0x1234
        Time t2 = new Time(2020,10,4); // t2 = 0x2541

        // 使用"=="比较两个对象，比较的是两个变量所指向对象的地址是否相等
        System.out.println("使用 \"==\" 比较："+(t1 == t2)); // false

        // 使用equals()方法比较两个变量，则比较的是两个对象是否相等
        // 但是，Object类中的equals()方法默认是使用 "=="的方式进行比较，所以是不能用原生的equals()方法拿来判断对象
        System.out.println("重写equals方法比较："+t1.equals(t2)); //true 原生equals()方法编译结果：false
        System.out.println(t1.equals(null));
    }


}
class Time{
    int year;
    int month;
    int day;

    public Time(){}

    public Time(int year, int month, int day) {
        this.year = year;
        this.month = month;
        this.day = day;
    }

    // 在这里重写后的equals()方法
    // 如何重写？相同的返回值类型，相同的方法名，相同的形参列表
    @Override
    public boolean equals(Object obj){

        // 当年月日相等时，表示两个对象相等，返回true

        // 两个变量保存的内存地址相同，没有必要比较，直接返回true
        if(obj == this)
            return true;

        // 为什么要将obj强制转换为Time类型？因为Object中没有year，month，day三个变量
        // 调用的方法或者访问的属性是子类型中特有的，在父类中当中不存在，必须进行向下转型。
        // ！！！ 在这里判断 obj这个引用指向的对象是不是Time类型

        if(obj != null && obj instanceof Time) {
            Time t = (Time) obj;
            if (this.year == t.year && this.month == t.month && this.day == t.day) {
                return true;
            }
        }
        return false;
    }

/*    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Time)) return false;
        Time time = (Time) o;
        return year == time.year &&
                month == time.month &&
                day == time.day;
    }*/

}