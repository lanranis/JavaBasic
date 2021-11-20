package java8新特性.stream;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;

/**
 * @Author lanRan
 * @Date 2021/10/4 13:09
 * @Version 1.0
 * Optional类
 **/
public class StreamDemo_6 {
    public static void main(String[] args) {
        Optional<Object> o = Optional.empty();
        System.out.println(o.isPresent());

        Set<String> set = new TreeSet<>();

        set.add("1");
        set.add("lucy");
        set.add("3");
        set.add("-1");
        set.add("5");
        set.add("6");

        set.forEach(System.out::println);


    }
}
