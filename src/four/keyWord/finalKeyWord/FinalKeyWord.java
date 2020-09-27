package four.keyWord.finalKeyWord;

/*
关于java语言中final关键字：
    1、final表示最终的，不可变的
    2、final修饰的类无法被继承
    3、final修饰的方法无法被覆盖
    4、final修饰的变量一旦赋值，就不重新赋值
    5、final修饰的实例变量必须手动赋值，不能采用系统默认值
    6、final修饰的引用，一旦指向某个对象后，就不能再指向其他对象，那么被指向的对象无法被垃圾回收器回收
      final修饰的引用虽然指向某个对象之后不能再指向其他对象，但是所指的对象内部的内存是可以被修改的
 */
public class FinalKeyWord {
    //实例变量有默认值，且final修饰的变量一旦赋值不能重新赋值
    //java语言规定实例变量使用final修饰后，必须手动赋值，不能采用系统默认值
    //final int age; 编译错误

    //第一种解决方案
    final int age = 1;

    //第二种解决方案
    final int num;
    public FinalKeyWord(){
        this.num = 1;
    }


    public static void main(String[] args) {
        String s = "asfeafea".replaceAll("a","f");
        System.out.println(s);

        //创建用户对象
        User u = new User();
        //执行到此处表示上面的对象已经变成了垃圾数据，等待垃圾回收器回收
        u = new User();

        final User user = new User();
        //user = new User(); //final修饰的引用，一旦指向某个对象后，不能再指向其他对象

        //final 修饰的引用虽然指向某个对象之后不能再指向其他对象，但是所指向的对象的内存是可以被修改的
        user.id = 50;
    }
}
