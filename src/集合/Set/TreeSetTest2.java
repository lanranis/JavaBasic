package 集合.Set;

import java.util.TreeSet;

/**
 * 以下程序对于Person来说，无法排序；因为没有指定Person对象之间的比较规则；
 * 程序执行出现以下异常：
 * java.lang.ClassCastException:集合.Set.Person cannot be cast to java.lang.Comparable
 */
public class TreeSetTest2 {
    public static void main(String[] args) {
        Person p1 = new Person(12);
        Person p2 = new Person(34);
        Person p3 = new Person(23);

        TreeSet<Person> ts = new TreeSet<>();
        ts.add(p1);
        ts.add(p2);
        ts.add(p3);

        for(Person p : ts){
            System.out.println(p);
        }
    }
}

// 放在TreeSet集合中的元素必须实现java.lang.Comparable接口，并重写compareTo()方法，可以不重写equals()方法；
class Person implements Comparable<Person>{
    int age;
    public Person(int age){ this.age = age; }

    @Override
    public String toString() {
        return "Person{age=" + age +'}';
    }

    /**
     * 在这个方法中编写比较逻辑或者说比较方法，就是按照什么规则进行比较；
     * k.compareTo(t.key);
     * 拿着参数k和集合中的每一个key进行比较，返回值可能是 >0 =0 <0
     * 比较规则最终还是根据程序指定的：例如按照年龄排序（升序或者降序）；
     */
    @Override
    public int compareTo(Person p) { //p1.compareTo(p2)
        //this 是 p1 , p 是 p2 , p1 和 p2 比较就是 this 和 p 比较
        return this.age - p.age;
    }
}