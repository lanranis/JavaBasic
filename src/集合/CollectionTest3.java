package 集合;

import java.util.ArrayList;
import java.util.Collection;

/*
深入Collection集合的contains方法：
    boolean contains(Object o)
        判断集合是否包含某个对象o
        包含返回true，不包含返回false

    contains方法是用来判断集合中是否包含某个元素的方法，
    那么它在底层是怎么判断集合中是否包含某个元素呢？
        ！！ 调用了【equals】方法进行比对 ！！
        equals方法返回 true，就表示包含这个元素
 */
public class CollectionTest3 {
    public static void main(String[] args) {
        Collection c = new ArrayList();

        //向集合中存储元素
        String s1 = new String("abc");
        c.add(s1);

        String s2 = new String("def");
        c.add(s2);

        //集合中的元素个数
        System.out.println("元素的个数是：" + c.size());

        //新建的对象String
        String x = new String("abc");

        //c集合中是否包含x？
        System.out.println(c.contains(x)); //true

    }
}

