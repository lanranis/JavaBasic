package java8新特性.stream;

import java8新特性.方法引用.Employee;

import java.util.List;

/**
 * @Author lanRan
 * @Date 2021/10/14 9:52
 * @Version 1.0
 **/
public class Demo1 {
    public static void main(String[] args) {
        List<Employee> employees = Employee.getEmployees();
        System.out.println(employees.size());
        employees.removeIf(l -> l.getAge() != null);
        System.out.println(employees.size());
    }
}
