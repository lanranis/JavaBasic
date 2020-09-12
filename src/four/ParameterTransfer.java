package four;

/**
 * 结论：
 *     1、方法调用的时候，涉及到参数传递问题，传递的时候，java只遵循一种语法机制，
 *        就是将变量中保存的"值"传递过去。
 *     2、这个值有时候是一个字面量，有时候是一个java对象的内存地址
 */
public class ParameterTransfer {
    public static void main(String[] args) {
        User u = new User(20);
        //传递变量，传递的是一个值
        add1(u.age);
        System.out.println("main1 ->"+u.age);//20

        //传递u给add方法时，实际上传递的是u变量中保存的值，这个值是java对象的内存地址
        add2(u);
        System.out.println("main2 ->"+u.age);//21
    }
    public static void add1(int i){
        i++;
        System.out.println("add1 ->"+i);//21
    }
    public static void add2(User u){
        u.age++;
        System.out.println("add2 ->"+u.age);//21
    }
}

class User{
    int age;
    public User(int i){
        age = i;
    }
}