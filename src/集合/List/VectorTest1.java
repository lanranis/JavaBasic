package 集合.List;

import java.util.Iterator;
import java.util.List;
import java.util.Vector;
/*
Vector:
    1、底层也是一个数组
    2、初始化容量是：10
    3、怎么扩容：扩容之后是原容量的2倍
    4、ArrayList集合的扩容特点：初始化容量是10，扩容后是原来的1.5倍
    5、Vector中所有方法都是线程同步的，都带有synchronized关键字，是线程安全的，效率比较低，使用比较少
    6、怎么将一个线程不安全的ArrayList集合转化成线程安全的呢？
        使用集合工具类：
            java.util.Collections

            java.util.collection 是集合接口
            java.util.collections 是集合工具类


 */
public class VectorTest1 {
    public static void main(String[] args) {
        List vector = new Vector();

        // 添加元素
        // 默认容量10个
        vector.add(1);
        vector.add(2);
        vector.add(3);
        vector.add(4);
        vector.add(5);
        vector.add(6);
        vector.add(7);
        vector.add(8);
        vector.add(9);
        vector.add(10);

        // 满了之后扩容，扩容之后是原来的2倍（20）
        vector.add(11);

        Iterator iter = vector.iterator();

        while(iter.hasNext()){
            System.out.println(iter.next());
        }

    }
}
