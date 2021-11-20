package java8新特性.构造器引用和数组引用;
import java8新特性.方法引用.Employee;

import java.util.Arrays;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * @Author lanRan
 * @Date 2021/9/25 10:25
 * @Version 1.0
 **/
public class ConstructorDemo {
    public static void main(String[] args) {
        //Supplier供给型接口
        Supplier<Employee> supplier1 = () -> new Employee();
        Supplier<Employee> supplier2 = Employee :: new;

        //Function R apply<T t>
        Function<Integer, Employee> function1 = id -> new Employee();
        Function<Integer, Employee> function2 = Employee :: new;

        Function<String, Employee> function3 = name -> new Employee();
        Function<String, Employee> function4 = Employee :: new;

        //BiFunction R apply(T t, U u) BiFunction<T, U, R>
        //BiFunction<Integer, String, Employee> biFunction = Employee::new;
        //System.out.println(biFunction.apply(1,"2").toString());

        //数组引用 Function R apply(T t) 泛型第一个参数是长度，第二个参数是返回的数组类型
        Function<Integer, String[]> func1 = length -> new String[length];
        System.out.println(Arrays.toString(func1.apply(5)));

        Function<Integer, String[]> func2 = String[] :: new;
        System.out.println(Arrays.toString(func2.apply(5)));
    }
}
