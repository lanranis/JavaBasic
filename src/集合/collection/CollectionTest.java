package 集合.collection;

import java.util.*;

/**
 * java.util.Collection 集合接口
 * java.util.Collections 集合工具类，方便集合的操作
 */
public class CollectionTest {
    public static void main(String[] args) {

        // ArrayList集合不是线程安全的
        List<String> list = new ArrayList<>();
        list.add("cba");
        list.add("bbc");
        list.add("abc");

        //1、变成线程安全的
        Collections.synchronizedList(list);

        //2、排序
        Collections.sort(list);
        for(String s : list)
            System.out.println(s);

        //2.1、对list集合中元素排序，需要保证list集合中的元素实现了Comparable接口
        List<Mountain> l = new ArrayList<>();
        l.add(new Mountain(20));
        l.add(new Mountain(15));

        Collections.sort(l);
        for (Mountain m : l){
            System.out.println(m);
        }

        //2.2、对Set集合怎么排序
        Set<String> set = new HashSet<>();
        set.add("king2");
        set.add("king1");
        // 将Set集合转成List集合，再进行排序
        List<String> myList = new ArrayList<>(set);
        Collections.sort(myList);
        for (String s : myList){
            System.out.println(s);
        }
        //2.2、传入list集合时同时传入一个Comparator对象
        // Collections.sort(list集合, Comparator对象);
    }
}

class Mountain implements Comparable<Mountain>{
    int age;
    public Mountain(int age){ this.age = age; }

    @Override
    public int compareTo(Mountain o) {
        return this.age - o.age;
    }

    public String toString(){
        return "Mountain{age="+age+'}';
    }
}