package 集合.List;

import java.util.LinkedList;
import java.util.List;
/*
链表的优点：
    由于链表上的元素在空间存储上内存地址不连续
    所以随机增删元素的时候不会有大量的元素位移，因此随机增删效率较高

链表的缺点：
    不能通过数学表达式计算被检索元素的内存地址，每一次查找都是从头节点开始遍历，
    直到找到为止。所以LinkedList集合检索的效率较低

LinkedList集合没有初始化容量，最初链表中没有任何元素，first和last引用都是null

 */
public class LinkedTest1 {
    public static void main(String[] args) {
        //LinkedList集合底层也是有下标的
        //注意：ArrayList之所以检索效率比较高，不是单纯因为下标的原因，是因为底层数组发挥的作用
        //LinkedList集合照样有下标，但是检索某个元素的时候效率比较低，因为只能从头节点开始一个个遍历
        List list = new LinkedList();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(1,123);

        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
    }
}
