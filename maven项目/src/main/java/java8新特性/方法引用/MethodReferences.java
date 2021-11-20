package java8新特性.方法引用;

import java.io.PrintStream;
import java.util.Comparator;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Function;

/**
 * @Author lanRan
 * @Date 2021/9/8 0:24
 * @Version 1.0
 **/
public class MethodReferences<T> {
    public static void main(String[] args) {
        demo1();
        demo2();
        demo3();
    }

    /**
     * 情况一：对象 :: 实例方法
     * Consumer中的void accept(T t)
     * PrintStream中的void println(T t)
     */
    public static void demo1() {
        Consumer<String> con = str -> System.out.println(str);
        con.accept("Consumer实例");
        System.out.println("----------------------------");

        PrintStream ps = System.out;
        Consumer<String> con1 = ps :: println;
        con1.accept("使用println方法");

        System.out.println("----------------------------");
        MethodReferences mr = new MethodReferences();
        Consumer<String> con2 = mr :: confirm;
        con2.accept("使用自定义的方法");
    }

    //自己理解验证
    void confirm(T t){
        System.out.println(t);
    }

    /**
     * 情况二： 类 :: 静态方法
     * Comparator中的int compare(T t1, T t2)
     * Integer 中的int compare(T t1, T t2)
     * -------------------------------------
     * Function<T, R>中的 R apply(T t)
     * Math中的Long round(Double d)
     */
    public static void demo2() {
        Comparator<Integer> comparator1 = (t1,t2) -> Integer.compare(t1, t2);
        System.out.println(comparator1.compare(5,5));

        Comparator<Integer> comparator2 = Integer::compare;//因为形参列表和接口中的列表是一样的
        System.out.println(comparator2.compare(1, 2));
        System.out.println("-----------------------------");

        Function<Double, Long> func1 = d -> Math.round(d);
        System.out.println("func1: "+func1.apply(222.025));
        Function<Double, Long> func2 = Math :: round;
        System.out.println("func2: "+func2.apply(234.333));
    }
    /**
     * 情况三： 类 :: 实例方法（有难度）
     * Comparator中的int compare(T t1, t2)
     * String 中的int t1.compareTo(t2)
     * -------------------------------------
     * BiPredicate中的boolean test(T t1, t2)
     * String中的boolean t1.equals(t2)
     */
    public static void demo3() {
        Comparator<String> com1 = (s1,s2) -> s1.compareTo(s2);
        System.out.println(com1.compare("abc", "abd"));

        System.out.println("-----------------------------");
        Comparator<String> com2 = String :: compareTo;
        System.out.println(com2.compare("bbb", "ccc"));

        System.out.println("-----------------------------");

        /**
         * BiPredicate中的boolean test(T t1, t2)
         * String中的boolean t1.equals(t2)
         */
        BiPredicate<String,String> bp1 = (s1, s2) -> s1.equals(s2);
        System.out.println(bp1.test("abc","abc"));

        BiPredicate<String,String> bp2 = String :: equals;
        System.out.println(bp2.test("abc","abc"));

        /**
         * Function 中的R apply(T t)
         * Employee 中的String getName();
         */
        Function<Employee, String> f = e -> e.getName();
        System.out.println(f.apply(new Employee("zzw")));

        System.out.println("-----------------------------");

        Function<Employee, String> fun = Employee::getName;
        fun.apply(new Employee("zzz"));
    }
}


