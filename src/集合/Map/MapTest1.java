package 集合.Map;

import java.util.*;

/*
java.util.Map接口中常用的方法；
    1、Map和Collection没有继承关系

    2、Map集合以key和value的方式存储数据：键值对
        key和value都是引用数据类型
        可以和value都是存储对象的内存地址
        key起主导地位，value是key的一个附属品

    3、Map接口中常用的方法：
        int size() 返回Map集合中元素的个数
        void clear() 清空Map集合
        boolean isEmpty() 判断Map集合中元素个数是否为0
        boolean containKey(Object key) 判断Map中是否包含某个key
        boolean containValue(Object value) 判断Map中是否包含某个value
        V get(Object key)    通过key获取value
        V put(K key,V value) 向Map集合中添加键值对
        V remove(Object key) 通过key删除键值对

        Collection<V> values() 获取Map集合中所有的value，返回一个Collection
        Set<K> keySet()  获取Map集合所有的key
        Set<Map.Entry<K,V>> entrySet()
       将Map集合转成Set集合
       假设现在有一个Map集合，如下所示：
            map集合对象
            key     value
            ----------------
            1       zhangsan
            2       lisi
            3       wangwu
            4       zhaoliu

            Set set = map。entrySet();
            set集合对象
            1=zhangsan
            2=lisi
            3=wangwu
            4=zhaoliu

 */
public class MapTest1 {
    public static void main(String[] args) {

        //1、创建Map集合对象
        Map<Integer,String> map = new HashMap<>();
        map.put(1,"zhangsan"); //1在这里进行了自动装箱
        map.put(2,"lisi");
        map.put(3,"wangwu");
        map.put(4,"赵六");

        //2、通过key获取value
        String value = map.get(1);
        System.out.println(value);

        //3、获取键值对的数量
        System.out.println("键值对的数量" + map.size());

        //4、通过key删除键值对
        map.remove(3);

        System.out.println("删除后键值对的数量" + map.size());

        //5、判断是否包含某个key  contains方法底层调用的都是equals进行比对，所以自定义的类型需要重写equals方法
        System.out.println("判断是否包含某个key-1:" + map.containsKey(1));

        //6、判断是否包含某个value
        System.out.println("判断是否包含某个value-lisi:" + map.containsValue("lisi"));

        //7、清空map集合
        //map.clear();
        System.out.println("清空后键值对的数量" + map.size());

        //8、获取所有的value
        Collection<String> c = map.values();

        for (String str : c) {
            System.out.println(str);
        }

        //类名是： MapTest1.InnerClass
        MyClass.InnerClass.m1();

        //创建内部类对象
        MyClass.InnerClass m = new MyClass.InnerClass();
        m.m2();

        //该Set集合中存储的对象是：MapTest1.InnerClass类型
        Set<MyClass.InnerClass> set1 = new HashSet<>();
        Set<String> set2 = new HashSet<>();

        Set<MyMap.MyEntry<Integer,String>> set3 = new HashSet<>();
    }
}

class MyClass{
    //声明一个静态内部类
    public static class InnerClass{

        //静态方法
        public static void m1(){
            System.out.println("静态内部类的m1静态方法");
        }

        //实例方法
        public void m2(){ System.out.println("静态内部类的m2实例方法"); }
    }
}

class MyMap{ public static class MyEntry<E,V>{} }
