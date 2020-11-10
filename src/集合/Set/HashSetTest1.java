package 集合.Set;

import java.util.HashSet;
import java.util.Set;

/*
HashSet集合：
    无序不可重复
 */
public class HashSetTest1 {
    public static void main(String[] args) {
        Set<String> strs = new HashSet<>();

        strs.add("h1");
        strs.add("h2");
        strs.add("h3");
        strs.add("h3");
        strs.add("h3");
        strs.add("h4");

        //遍历
        for(String s : strs)
            System.out.println(s);
    }
}
