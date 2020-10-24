package 集合;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/*
关于集合中的remove：
    重点：当集合的结构发生改变时，迭代器必须重新获取，如果使用还是之前的迭代器，会发生异常

    重点：在迭代结合元素的过程中，不能调用集合对象的remove方法删除元素：
        c.remove();迭代过程中不能这样，会出现异常

    重点：在迭代元素的过程当中，一定要使用迭代器Iterator的remove方法删除元素，不要使用
        集合自带的remove方法删除元素

 */
public class CollectionTest5 {
    public static void main(String[] args) {
        Collection c = new ArrayList();

        //注意：此时获取的迭代器，指向的是集合中没有元素状态下的迭代器
        //一定要注意：集合结构只要发生改变，迭代器必须重新获取
        //当集合结构发生了改变，迭代器没有重新获取，调用next()方法时：
        //java.util.ConcurrentModificationException

       // Iterator it = c.iterator();

        c.add(1);
        c.add(2);
        c.add(3);

        //获取迭代器
        Iterator it = c.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }

        Collection c2 = new ArrayList();
        c2.add("a");
        c2.add("b");
        c2.add("c");

        Iterator it2 = c2.iterator();
        while (it2.hasNext()) {
            Object o = it2.next();
            //删除元素之后，集合的结构发生了变化，应该重新获取迭代器
            //但是下一次循环中没有重写获取迭代器，所以会出现异常
            //直接通过集合删除元素，没有通知迭代器，导致迭代器的快照和原集合状态不同
            //c2.remove(o);

            //使用迭代器来删除
            it2.remove();

        }
        System.out.println(c2.size());
    }
}
