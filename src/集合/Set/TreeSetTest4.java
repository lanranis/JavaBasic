package 集合.Set;

import java.util.Comparator;
import java.util.TreeMap;
import java.util.TreeSet;

public class TreeSetTest4 {
    public static void main(String[] args) {
        // 这种方式调用默认构造方法，参数必须实现Comparable接口和重写compareTo方法
        //TreeSet<WuGui> wuguis = new TreeSet<>();

        // 这种方式是传递一个比较器
        //TreeSet<WuGui> wuGuis = new TreeSet<>(new WuGuiComparator());

        // 使用匿名内部类实现Comparator接口  new 【类名 implements】 Comparator(){}
        TreeSet<WuGui> wuGuis = new TreeSet<>(new Comparator<WuGui>(){
            @Override
            public int compare(WuGui o1, WuGui o2) {
                return o1.age - o2.age;
            }
        });

        wuGuis.add(new WuGui(1000));
        wuGuis.add(new WuGui(200));
        wuGuis.add(new WuGui(500));
        wuGuis.add(new WuGui(1600));

        for(WuGui w : wuGuis)
            System.out.println(w);
    }
}

class WuGui {
    int age;
    public WuGui(int age){ this.age = age; }

    @Override
    public String toString() { return "WuGui{ age=" + age +'}'; }
}

// 实现java.lang.Comparator比较器接口（Comparable是java.lang包下的，Comparator是java.util包下的）
class WuGuiComparator implements Comparator<WuGui>{

    @Override
    public int compare(WuGui o1, WuGui o2) {
        //指定比较规则，按照年龄排序
        return o1.age - o2.age;
    }
}