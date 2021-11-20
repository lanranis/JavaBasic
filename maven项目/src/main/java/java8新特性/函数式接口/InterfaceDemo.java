package java8新特性.函数式接口;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

/**
 * @Author lanRan
 * @Date 2021/9/7 22:33
 * @Version 1.0
 **/
public class InterfaceDemo {
    public static void main(String[] args) {
        consumerInterfaceDemo(2000d,
                                money -> System.out.println("工作快半个月了，拿到了"+money+"元") );

        List<String> list = Arrays.asList("北京","天津","南京","东京","普京");
        List<String> l = filterString(list, str -> str.contains("京"));
        System.out.println(l.toString());
    }
    /**
     * 消费型接口 Consumer
     */
    public static void consumerInterfaceDemo(Double money, Consumer<Double> con) {
        con.accept(money);
    }

    //根据Predicate中给给定的规则，过滤集合中的字符串，此规则由Predicate中的方法给定
    public static List<String> filterString(List<String> list, Predicate<String> pre) {
        System.out.println(list.toString());
        List<String> filterList = new ArrayList<>();
        for (String s: list) {
            if(pre.test(s)){
                filterList.add(s);
            }
        }
        return filterList;
    }


}
