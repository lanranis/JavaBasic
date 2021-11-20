package java8新特性.stream;

import java8新特性.方法引用.Employee;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * @Author lanRan
 * @Date 2021/9/25 17:23
 * @Version 1.0
 **/
public class Demo {
    public static void main(String[] args) {
        //创建Stream方式1：通过集合
        List<Employee> employees = Employee.getEmployees();
        //default Stream<E> stream() 返回一个顺序流
        Stream<Employee> stream = employees.stream();
        //default Stream<E> parallelStream() 返回一个并行流
        Stream<Employee> parallelStream = employees.parallelStream();

        //创建Stream方式2：通过数组
        int[] arr = {1,2,4,5,6,77};
        IntStream intStream = Arrays.stream(arr);
        Employee[] employee = {new Employee(1,"景勃",12), new Employee(2, "林景勃",23)};
        Stream<Employee> stream1 = Arrays.stream(employee);
        
        //创建Stream方式3：通过Stream的of()
        Stream<Integer> integerStream = Stream.of(1, 2, 3, 4, 5);

        Stream<? extends Serializable> stream2 = Stream.of(1, "2", 3.1);

        //创建无限流
        //迭代：遍历前10个偶数
        Stream.iterate(0, t -> t + 2).limit(10).forEach( System.out::println );
        //生成
        Stream.generate(Math::random).limit(10).forEach(System.out::println);


    }
}
