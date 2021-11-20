package java8新特性.stream;

import java8新特性.方法引用.Employee;

import java.util.List;

/**
 * @Author lanRan
 * @Date 2021/10/3 3:49
 * @Version 1.0
 * 筛选与切片
 **/
public class StreamDemo_1 {
    public static void main(String[] args) {
        //filter(Predicate p) 接收Lambda，从流中排除某些元素
        List<Employee> list = Employee.getEmployees();
        list.stream().filter(e -> e.getId() > 30).forEach(System.out::println);

        //limit(n) 截断流
        System.out.println("截断流----------------------------");
        list.stream().limit(3).forEach(System.out::println);

        //distinct 筛选 通过流所生成元素的hashCode()和equals()去除重复元素
        System.out.println("筛选流----------------------------");
        list.stream().distinct().forEach(System.out::println);

        //skip(n) 跳过元素，返回一个扔掉前n个元素的流，若流中元素不足n个，返回一个空流
        System.out.println("跳过流----------------------------");
        list.stream().skip(4).forEach(System.out::println);
    }
}
