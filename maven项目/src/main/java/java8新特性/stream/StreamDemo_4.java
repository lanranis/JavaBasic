package java8新特性.stream;

import java8新特性.方法引用.Employee;

import java.util.List;
import java.util.stream.Stream;

/**
 * @Author lanRan
 * @Date 2021/10/3 14:13
 * @Version 1.0
 * 匹配与查找
 **/
public class StreamDemo_4 {
    public static void main(String[] args) {

        List<Employee> list = Employee.getEmployees();

        //allMatch() 检查是否匹配所有元素 - 所有员工年龄是否都大于18
        System.out.println(list.stream().allMatch(e -> e.getAge() > 18)); //false

        //anyMatch(Predicate p) 检查是否至少匹配一个元素 - 是否存在员工的年龄大于50
        System.out.println(list.stream().anyMatch(e -> e.getAge() > 50)); //true

        //noneMatch(Predicate p) 检查是否没有匹配的元素 - 是否存在姓雷的员工
        System.out.println(list.stream().noneMatch(e -> e.getName().startsWith("雷"))); //true

        //findFirst() 返回第一个元素
        System.out.println(list.stream().findFirst());

        //findAny() 返回当前流的任意元素
        System.out.println(list.parallelStream().findAny());

        //count() 返回当前流中的总个数
        System.out.println(list.stream().count()); //7
        // 返回age 大于25的个数
        System.out.println(list.stream().filter(employee -> employee.getAge() > 35).count()); //4

        //max(Comparator c) 返回流中最大值 - 返回高id
        System.out.println(list.stream().map(Employee::getId).max((e1, e2) -> Integer.compare(e1, e2))); //第一种方式
        System.out.println(list.stream().map(Employee::getId).max(Integer::compare)); //第二种方式

        //min(Comparator c) 返回流中最小值
        System.out.println(list.stream().min((e1, e2) -> Integer.compare(e1.getId(), e2.getId())));

        //forEach(Consumer c) 内部迭代
        list.stream().limit(3).forEach(System.out::println);
        //集合的迭代
        list.forEach(System.out::println);
    }
}
