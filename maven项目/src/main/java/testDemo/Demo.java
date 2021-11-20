package testDemo;

import lombok.Data;

import java.time.Instant;
import java.time.LocalDate;
import java.util.*;

/**
 * @Author lanRan
 * @Date 2021/10/18 17:50
 * @Version 1.0
 **/
public class Demo {
    public static void main(String[] args) {
        // 获取今年的天数
        int daysOfThisYear = LocalDate.now().lengthOfYear();
        System.out.println(daysOfThisYear);

        // 获取指定某年的天数
        System.out.println(LocalDate.of(2021, 9, 1).lengthOfMonth());

        System.out.println(System.nanoTime());

        System.out.println(Instant.now());

        System.out.println(Calendar.JANUARY);
        System.out.println(Calendar.FEBRUARY);


//        List<Pair<String, Double>> list = new ArrayList<>(3);
//        list.add(new Pair<>("version", 6.19));
//
//        Collections.addAll(, )

        List<String> l = new ArrayList<>();
        //l.add("1");
        //l.add("1");
        //String[] strings = l.toArray(new String[0]);
        //String[] objects = (String[]) l.toArray();

//        List<String> l2 = null;
//        l2.addAll(l);

        Integer[] i = new Integer[]{1,2};
        //List<Integer> integers = Arrays.asList(i);
        //integers.add(3);
        //System.out.println(i.toString());

        if ("1" instanceof String) {
            System.out.println("!!!!");
        }

        //泛型和非泛型之间可以相互赋值
        List<String> generics = null;
        List notGenerics = new ArrayList(10);
        notGenerics.add("123");
        notGenerics.add(new Object());
        notGenerics.add(new Integer(1));
        generics = notGenerics;
        notGenerics.forEach(p -> {
            if (p instanceof String) {
                System.out.println(p);
            }
        });
    }


    @Data
    static class Pair<T> {
        String key;
        Double value;


    }
}
