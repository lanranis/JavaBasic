package 集合;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionTest4 {
    public static void main(String[] args) {
        //创建集合对象
        Collection c = new ArrayList();

        User u1 = new User("jack");
        c.add(u1);

        User u2 = new User("jack");

        //没有重写equals之间：这个结果是false
        //System.out.println(c.contains(u2));

        //重写equals方法之后，比较的时候会比较内容
        System.out.println(c.contains(u2)); //true

        Integer x = new Integer(1000);
        c.add(x);

        Integer y = new Integer(1000);
        System.out.println(c.contains(x)); //true

    }
}

class User{
    private String name;
    public User(){}
    public User(String name){ this.name = name;}

    @Override
    public boolean equals(Object o){

        //若对象内存地址为空 或者 该对象不是User的对象，直接返回false
        if(o == null || !(o instanceof User)) return false;
        if(o == this) return true; //若两个变量的内存地址相同，没必要比较，直接返回true

        User u = (User)o;//向下转型，将子类型引用指向父类型对象

        return u.name.equals(this.name);
    }
}