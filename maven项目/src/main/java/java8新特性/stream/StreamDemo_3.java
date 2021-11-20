package java8新特性.stream;

import java8新特性.方法引用.Employee;

import java.util.Arrays;
import java.util.List;

/**
 * @Author lanRan
 * @Date 2021/10/3 12:24
 * @Version 1.0
 * sorted排序
 **/
public class StreamDemo_3 {
    public static void main(String[] args) {

        //自然排序
        List<Integer> list = Arrays.asList(12, 23, 34, 54, 32, 21, 0);
        list.stream().sorted().forEach(System.out::println);

        //比较器排序
        //Employee.getEmployees().stream().sorted( (e1, e2) -> Integer.compare(e1.getAge(), e2.getAge())).forEach(System.out::println);

        //多个值比较
        Employee.getEmployees().stream().sorted((e1, e2) -> {
            //先根据年龄排序
            int ageValue = Integer.compare(e1.getAge(), e2.getAge());
            if (ageValue != 0)
                return ageValue;
            //若年龄中有相同的值，再按id排序
            else {
                return Integer.compare(e1.getId(), e2.getId());
            }

        }).forEach(System.out::println);

    }
}
