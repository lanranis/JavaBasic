package 集合.Map;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/*
Map集合的遍历【非常重要】
        Collection<V> values() 获取Map集合中所有的value，返回一个Collection
        Set<K> keySet()  获取Map集合所有的key
        Set<Map.Entry<K,V>> entrySet()
 */
public class MapTest2 {
    public static void main(String[] args) {
        //第一种方式：获取所有的key，通过遍历key来遍历value
        Map<Integer,String> map = new HashMap<>();

        map.put(1,"zhangsan"); //1在这里进行了自动装箱
        map.put(2,"lisi");
        map.put(3,"wangwu");
        map.put(4,"赵六");

        //遍历Map集合，获取所有的key，所有的key是一个Set集合
        Set<Integer> keys = map.keySet();
        //遍历key，通过key获取value
        //迭代器和foreach都可以
        Iterator<Integer> it = keys.iterator();
        while (it.hasNext()) {
            Integer key = it.next();
            String value = map.get(key);
            System.out.println(key + "=" + value);
        }

        //第二种方式 Set<Map.Entry<K,V>> entrySet()
        //将Map集合全部转化成Set集合
        //Set集合中元素的类型是Map.Entry
        Set<Map.Entry<Integer,String>> set = map.entrySet();

        //遍历Set集合，每一次取出一个Node
        //迭代器
        Iterator<Map.Entry<Integer,String>> it2 = set.iterator();
        while(it2.hasNext()){
            Map.Entry<Integer,String> node = it2.next();
            Integer key = node.getKey();
            String value = node.getValue();
            System.out.println(key + "=" + value);
        }

        //foreach
        for (Map.Entry<Integer, String> node : set){
            System.out.println(node.getKey() + "---->" +node.getValue());
        }
    }
}
