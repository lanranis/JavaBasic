package java8新特性.方法引用;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/**
 * @Author lanRan
 * @Date 2021/9/25 10:28
 * @Version 1.0
 **/
public class Employee {
    private String name = "zzw";
    private Integer id;
    private Integer age;

    public String getName(){
        return this.name;
    }
    public Integer getId(){ return this.id; }
    public Integer getAge(){ return this.age; }

    public Employee() {}
    public Employee(String name) { this.name = name; }
    public Employee(Integer id) {this.id = id;}
    public Employee(Integer id, String name, Integer age) {this.id = id;this.name = name;this.age = age;}

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", id=" + id +
                ", age=" + age +
                '}';
    }

    public static List<Employee> getEmployees(){
        List<Employee> list = new ArrayList<>();
        list.add(new Employee(1,"马化腾",35));
        list.add(new Employee(23,"马云",45));
        list.add(new Employee(64,"刘强东",45));
        list.add(new Employee(34,"刘强东",45));
        list.add(new Employee(45,"李彦宏",35));
        list.add(new Employee(16,"张一鸣",55));
        list.add(new Employee(56,"吴京",15));

        return list;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return Objects.equals(name, employee.name) &&
                Objects.equals(id, employee.id) &&
                Objects.equals(age, employee.age);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, id, age);
    }

}
