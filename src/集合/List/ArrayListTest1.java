package 集合.List;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/*
ArrayList集合：
    1、较低的版本：默认初始化容量为10的空列表
    （JDK13:底层先创建了一个长度为0的数组，当添加第一个元素的时候，初始化容量为10）
    2、集合底层是一个Object[]数组
    3、构造方法：
        无参构造方法：不指定容量：public ArrayList()
        有参构造方法：指定初始化容量：public ArrayList(int initialCapacity)

    4、ArrayList集合的扩容：原容量的1.5倍
      int newCapacity = ArraySupport.newLength(oldCapacity,minCapacity - oldCapacity,oldCapacity >> 1);
      >> 位运算：向右位移一位，原容量/2，就是扩容为原来的1.5倍

      优化：因为数组扩容效率低，建议使用ArrayList集合的时候，
           预估计元素的个数，初始化数组的容量

    5、数组优点：
        检索效率较高
    6、数组缺点：
        随机增删元素效率比较低
    7、向数组末尾添加元素，效率很高，不受影响
    8、面试常问的问题：
        集合中哪个集合用的最多？
            ArrayList集合
            因为一般的业务需求都是往数组末尾直接添加元素，效率比较高
            另外：检索某个元素的操作比较多
 */
public class ArrayListTest1 {
    public static void main(String[] args) {

        // 调用无参构造方法，默认初始化容量是10  public ArrayList()
        List list1 = new ArrayList();
        //集合中的size()方法是获取当前集合中元素的个数，不是获取集合的容量
        System.out.println(list1.size());


        // 调用有参构造函数，指定初始化容量  public ArrayList(int initialCapacity)
        List list2 = new ArrayList(20);
        System.out.println(list2.size());


        Collection c = new ArrayList();
        c.add(1);
        c.add(2);
        c.add(3);

        // 通过这个构造方法就可以将HashSet集合转成list集合
        List list3 = new ArrayList(c);
        System.out.println("==========================");
        for (int i = 0; i < list3.size(); i++) {
            System.out.println(list3.get(i));
        }
    }
}
