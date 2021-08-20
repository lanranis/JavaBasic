package 集合.List;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/*
测试List中常用的方法：
    1、List集合存储元素特点：有序可重复
    2、List接口既然是Collection接口的子接口，那么肯定List接口有自己“特色的方法”：
        以下只列出List接口特有的常用的方法：
            void add(int index,E element)
            E get(int index)
            int indexOf(Object o)
            int lastIndexOf(object o)
            E remove(int index)
            E set(int index,E elements)
 */
public class ListTest1 {
    public static void main(String[] args) {
        //创建list类型的集合
        //List list = new LinkedList<>();
        //List list = new Vector<>();
        List list = new ArrayList<>();

        list.add("a"); //默认向集合末尾添加元素
        list.add("b");
        list.add("c");
        list.add("c");
        list.add("d");

        //1、在列表的指定位置插入指定元素（第一个参数是下标）
        //这个方法使用的不多，因为对于ArrayList集合来说效率比较低
        list.add(1,"King");

        //迭代
        Iterator it = list.iterator();
        while(it.hasNext()){
            Object elt = it.next();
            System.out.println(elt);
        }

        //因为有下标，所以List集合有自己比较特殊的遍历方式
        //通过下标遍历【List集合特有的方式，Set没有】

        //2、根据下标获取元素
        Object firstObject = list.get(1);
        System.out.println(firstObject);

        //3、获取对象第一次出现处的索引
        System.out.println(list.indexOf("King")); // 1
        //若元素不存在，则返回-1
        System.out.println(list.indexOf("KING")); // -1

        //4、获取指定对象最后一次出现处的索引
        System.out.println(list.lastIndexOf("c"));

        //5、删除指定下标的元素   
        list.remove(0);
        System.out.println(list.size()); //5

        //6、修改指定位置的元素
        list.set(2,"soft");

        //遍历集合
        System.out.println("======================");
        for (Object b : list) {
            System.out.println(b);
        }
    }
}
