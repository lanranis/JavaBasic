package 集合.Set;

import java.util.TreeSet;

public class TreeSetTest3 {
    public static void main(String[] args) {
        TreeSet<Vip> vips = new TreeSet<>();
        vips.add(new Vip(20,"zhangsan"));
        vips.add(new Vip(20,"zhangsi"));
        vips.add(new Vip(21,"wanwu"));
        vips.add(new Vip(17,"wanliu"));
        for(Vip v : vips)
            System.out.println(v);
        }
}

class Vip implements Comparable<Vip>{

    int age;
    String name;

    public Vip (int age, String name){
        this.age = age;
        this.name = name;
    }

    @Override
    public String toString(){ return "Vip{age="+age+",name="+name+"}"; }

    /**
     *compareTo()方法的 返回值很重要：
     * 返回0表示相同，value会覆盖；
     * 返回>0，会继续在右子树上找。【10-9=1,1>0的说明左边这个数字比较大，所以在右子树上找】
     * 返回<0，会继续在左子树上找。
     */
    @Override
    public int compareTo(Vip v) {
        if(this.age == v.age){
            //年龄相同时按照名字排序
            //姓名是String类型，可以直接比，调用compareTo来完成
            return this.name.compareTo(v.name);
        }
        else return this.age - v.age;
    }
}
