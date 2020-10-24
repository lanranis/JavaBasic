package 集合;

import java.util.ArrayList;
import java.util.Collection;

/*
关于java.util.Collection接口中常用的方法
    1、Collection中能存放什么元素？
        (1)没有使用泛型之前，Collection中可以存储Object的所有子类型
        (2)使用了泛型之后，Collection中只能存储某个具体的类型
        (3)Collection中什么都能存，只要是Object的子类型就行
        (4)集合中不能直接存储基本数据类型，也不能存储java对象，只是java对象的内存地址

    2、Collection中的常用方法
        boolean add（Object e） 往集合中添加元素
        int size() 获取集合元素个数
        void clear() 清空集合
        boolean isEmpty() 判断集合是否为空
        boolean remove(Object o) 删除集合中的某个元素
        boolean contain(Object o) 判断当前集合是否包含元素（对象）o，包含返回true
        Object[] toArray() 将集合转换为数组【作为了解】
 */
public class CollectionTest1 {
    public static void main(String[] args) {
        //多态：父类型引用指向子类型对象
        Collection c = new ArrayList();

        //Collection接口中常用的方法
        //自动装箱(JAVA5新特性)，实际上是放进了一个对象的内存地址，Integer i = new Integer(1200);
        c.add(1200);
        c.add(3.14);//自动装箱
        c.add(true);//自动装箱
        c.add(new Object());

        //获取集合中的元素个数
        System.out.println("集合中元素个数：" + c.size());

        //清空集合
        c.clear();
        System.out.println("集合中元素个数：" + c.size());

        c.add("hello");
        c.add("world");
        c.add("浩克");
        c.add("绿巨人");

        //判断是否包含绿巨人
        System.out.println("集合中是否包含“绿巨人”：" + c.contains("绿巨人")); //true
        System.out.println("集合中是否包含“绿巨人浩克”：" + c.contains("绿巨人浩克")); //false

        //删除集合中元素
        c.remove("hello");
        System.out.println("集合中元素个数：" + c.size());

        //判断集合是否为空
        System.out.println("集合是否为空：" + c.isEmpty()); //false
        c.clear();
        System.out.println("集合是否为空：" + c.isEmpty()); //true

        c.add("hello");
        c.add("world");
        c.add("浩克");
        c.add("绿巨人");

        //转换成数组
        Object[] objs = c.toArray();
        for (Object o : objs) {
            System.out.println(o);
        }
    }
}
