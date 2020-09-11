package third;

public class Object02 {
    static String ss;
    public static void main(String[] args) {

        /*
           创建User对象
           u是一个局部变量
           u是一个引用
           u保存内存地址指向堆内存中的User对象
         */
        User u = new User();

        //修改User对象内部实例变量的值
        u.name = "jack"; //"jack"是一个java对象，属于String对象
        u.addr = new Address();

        //在main方法中，目前只有一个引用 "u"，所以只能通过u来访问
        System.out.println(u.name+"居住的城市是："+u.addr.city);

    }
}
