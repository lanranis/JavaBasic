package 集合.Map.HashMap;

import java.util.HashSet;
import java.util.Set;

public class HashMapTest2 {
    public static void main(String[] args) {
        Student s1 = new Student("zhangsan");
        Student s2 = new Student("zhangsan");

        //重写equals()方法之前调用的是Object中的方法
        System.out.println(s1.equals(s2)); //false

        //重写equals方法之后是true
        System.out.println(s1.equals(s2)); //true

        //重写hashCode()方法之前调用的是Object中的方法
        System.out.println("s1的hashCode = " + s1.hashCode()); //1163157884 会通过一个哈希算法转换成数组下标
        System.out.println("s2的hashCode = " + s2.hashCode()); //1956725890

        //s1.equals(s2) 结果已经是true，表示s1和s2 是一样的，那么往HashSet集合中放的话，按道理说只能放一个（HashSet集合特点：有序不可重复）
        Set<Student> set = new HashSet<Student>();
        set.add(s1);
        set.add(s2);

        //2，根据前面学习的，相同的值按道理来说只能放进去一个值，但是结果为2，显然不符合HashSet集合存储特点
        System.out.println("set集合长度 = " + set.size());
        // 重写equals()和hashCode()方法后，结果就是正常结果 1

    }
}
