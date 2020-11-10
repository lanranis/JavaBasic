package 集合.Set;

import java.util.Set;
import java.util.TreeSet;

/*
TreeSet集合存储元素特点： 可排序集合
    1、无序不可重复，但是存储的元素可以自动按照大小顺序排序
    2、无序：存进去的顺序和取出来的顺序不同，并且没有下标
 */
public class TreeSetTest1 {
    public static void main(String[] args) {
        Set<String> set = new TreeSet();
        set.add("A");
        set.add("G");
        set.add("E");
        set.add("Z");
        set.add("F");
        set.add("Q");

        for(String s : set)
            System.out.println(s);
    }
}
