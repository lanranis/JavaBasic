package java8新特性.stream;

import java8新特性.方法引用.Employee;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

/**
 * @Author lanRan
 * @Date 2021/10/3 4:15
 * @Version 1.0
 * map映射
 **/
public class StreamDemo_2 {
    public static void main(String[] args) {
        //map(Function f)
        // 接收一个函数作为参数，将元素转为其他形式或提取信息，该函数会被应用到每个元素上，变将其映射成一个新的元素
        List<String> list = Arrays.asList("aa", "bb", "cc", "dd");
        list.stream().map(str -> str.toUpperCase()).forEach(System.out::print);//AABBCCDD

        //练习1：获取员工名字为2 姓名
        Employee.getEmployees().stream().map(Employee::getName).filter(str -> str.length() ==2).forEach(System.out::println); //马云 吴京


        list.stream().map(StreamDemo_2::fromStringToStream);

        //flatMap(Function f) 接收一个函数作为参数，将流中的每个值都换成另外一个流，然后把所有的流连接成一个流
        //解释 map 和 flatMap 的区别
        List l1 = new ArrayList<>();
        l1.add(1);
        l1.add(2);
        l1.add(3);

        List l2 = new ArrayList<>();
        l2.add(3);
        l2.add(4);
        l2.add(6);
        //当直接使用【add()】方法添加l2中的元素到l1集合中
        //l1.add(l2); // 添加结果：[1, 2, 3, [3, 4, 6]]
        //当使用【addAll()】方法添加l2中的元素到l1集合中
        l1.addAll(l2); // 添加结果：[1, 2, 3, 3, 4, 6]
        System.out.println(l1);

        //两者区别
        Stream<Stream<Character>> characterStream = list.stream().map(StreamDemo_2::fromStringToStream);
        characterStream.forEach(s -> {
            s.forEach(System.out::print);
        }); //aabbccdd
        System.out.println();
        Stream<Character> characterStream1 = list.stream().flatMap(StreamDemo_2::fromStringToStream);
        characterStream1.forEach(System.out::print); //aabbccdd

    }

    //将字符串中的多个字符构成的集合转换成对应的Stream的实例
    public static Stream<Character> fromStringToStream(String str) {
        ArrayList<Character> list = new ArrayList<>();
        for (Character c : str.toCharArray()
        ) {
            list.add(c);
        }
        return list.stream();
    }
}
