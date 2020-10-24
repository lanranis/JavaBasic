package 集合;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;

/*
关于集合遍历/迭代专题（重点）
 */
public class CollectionTest2 {
    public static void main(String[] args) {

        /*
        注意：以下讲解的遍历方式/迭代方式，是所以Collection通用的一种方式
        在Map集合中不能用，在所有的Collection以及子类中使用
         */

        //创建集合对象 ArrayList：是List的实现类，底层是数组结构，有序可重复
        Collection c = new ArrayList();

        //添加元素
        c.add("aaa");
        c.add("bbb");
        c.add(100);
        c.add(new Object());

        //对Collection集合进行遍历/迭代
        //第一步：调用iterator()方法，获取集合对象的迭代器对象Iterator
        Iterator iter = c.iterator();

        //第二步：通过以上获取的迭代器对象开始迭代/遍历结合
        /*
        以下两个方法是迭代器对象 Iterator中的方法：
            boolean hasNext() 如果还有元素可以迭代，则返回true
            Object next() 返回迭代的下一个元素
         */
        while(iter.hasNext()){
            //不管存进去的是什么，取出来统一都是Object，因为集合中存的就是对象的地址（引用）
            Object obj = iter.next();
            System.out.println(obj);
            //System.out.println(iter.next());
        }

        //创建集合对象 HashSet：是Set的实现类，底层是哈希表数据结构，无序不可重复
        Collection c2 = new HashSet();
        c2.add(1);
        c2.add(2);
        c2.add(3);
        c2.add(100);
        c2.add(200);
        c2.add(210);

        Iterator it = c2.iterator();
        while(it.hasNext()){
            //存进去是什么类型，取出来还是什么类型
            Object obj = it.next();
            if(obj instanceof Integer){
                System.out.println("Integer类型：" + obj);
            }
        }
    }
}
