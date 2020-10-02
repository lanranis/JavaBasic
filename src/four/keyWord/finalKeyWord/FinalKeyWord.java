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
    7、final修饰的实例变量一般和static联合使用，称为常量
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

        System.out.println(Chinese.COUNTRY);
    }
}

class User {
    int id;
}

class Chinese{
    /*
    需求：每个中国人的国籍都是中国人，而且国籍不发生改变，为了防止国籍被修改，建议加final修饰
         final常量的实例变量是不可变的，这种变量一般和static联合使用，被称为"常量"
              public static final 类型 常量名 = 值;
          java规范中要求所有常量的名字全部大写，每个单词使用下划线连接
    */

    static final String COUNTRY = "中国";
    String s = "sss";
}



