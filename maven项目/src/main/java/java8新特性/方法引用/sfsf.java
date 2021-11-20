package java8新特性.方法引用;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @Author lanRan
 * @Date 2021/9/16 15:46
 * @Version 1.0
 **/
public class sfsf {
    public static void main(String[] args) {
        List<String> l1 = new ArrayList<>();
        List<Long> l2 = new ArrayList<>();
        l1.add("1");
        l2.add(1L);
        List add = l1.stream().filter(item -> !l2.contains(Long.valueOf(item))).collect(Collectors.toList());
        System.out.println("需要添加的场地："+add);
        List reduce = l2.stream().filter(item -> !l1.contains(String.valueOf(item))).collect(Collectors.toList());
        System.out.println("需要删除的场地："+reduce);

    }
}
