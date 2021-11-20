package java8新特性.stream;

import java8新特性.方法引用.Employee;

import java.util.Arrays;
import java.util.List;

/**
 * @Author lanRan
 * @Date 2021/10/3 20:11
 * @Version 1.0
 * reduce 归约
 **/
public class StreamDemo_5 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,4,5,6,7,12,1);
        //reduce(T identity, BinaryOperator b)  identity：初始值
        //BinaryOperator<T> extends BiFunction<T,T,T> 两个形参和一个返回值
        System.out.println(list.stream().reduce(0, Integer::sum)); //36

        //reduce(BinaryOperator b) 计算所有员工的年龄总和
        List<Employee> employeeList = Employee.getEmployees();
        System.out.println(employeeList.stream().map(Employee::getAge).reduce(Integer::sum)); //Optional[275]
        System.out.println(employeeList.stream().map(Employee::getAge).reduce((a1, a2) -> a1 + a2)); //Optional[275]
    }
}
