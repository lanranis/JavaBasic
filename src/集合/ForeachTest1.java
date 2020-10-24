package 集合;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/*
JDK5.0之后推出了一个新特性：叫做增强for循环，foreach
 */
public class ForeachTest1 {
    public static void main(String[] args) {
        int[] arr = {1,2,34,5};
        
        //遍历数组
        //for (元素类型 变量名 : 数组或集合) { System.out.println(变量名); }

        for (int data : arr) {
            //data就是数组中的每个元素，缺点：没有下标
            System.out.println(data);
        }

        Collection<String> strList = new ArrayList<>();
        strList.add("hello");
        strList.add("world");
        strList.add("eeeee");

        //使用迭代器遍历
        Iterator<String> it = strList.iterator();
        while (it.hasNext()){
            System.out.println(it.next());
        }

        //使用foreach，因为泛型使用的是String类型，所以是String s
        for(String s : strList){
            System.out.println(s);
        }
    }
}
