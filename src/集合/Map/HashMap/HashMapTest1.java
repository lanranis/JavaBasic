package 集合.Map.HashMap;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/*
HashMap集合：
    1、HashMap集合底层是哈希表/散列表的数据结构
    2、哈希表是一个数组和单项链表的结合体
    3、HashMap底层的源码：
        public class HashMap{

            // HashMap底层实际上就是一个一维数组
            Node<K,V>[] table;

            // 静态的内部类HashMap.Node
            static class Node<K,V> Implements Map.Entry<K,V>{
            // 哈希值（哈希值是key的hashCode()方法执行的结果,hash值通过hash算法，可以转换存储成数组的下标
                final int hash;
                final K key; //存储到Map集合中的那个key
                V value; //存储到Map集合中的那个value
                Node<K,V> next; //下一个节点的内存地址
            }
        }
        哈希/散列表：一维数组，这个数组中每一个元素都是一个单向链表。（数组和链表的结合体）

    4、最主要掌握的是：
        map.put(key)
        v = map.get(k)

 */
public class HashMapTest1 {
    public static void main(String[] args) {
        //测试HashMap集合key元素的特点
        //Integer 是key，它的 hashCode() 和equals() 方法都重写了；
        Map<Integer,String> map = new HashMap<>();
        map.put(11, "1");
        map.put(32, "2");
        map.put(53, "3");
        map.put(13, "4"); // key重复，value自动覆盖；

        //遍历Map
        Set<Map.Entry<Integer,String>> set = map.entrySet();
        for (Map.Entry<Integer,String> entry:
             set) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
    }
}
