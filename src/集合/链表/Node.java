package 集合.链表;

public class Node<E> {
    E element; // 存储的数据
    Node<E> next; // 下一个对象的地址

    Node(){}
    Node(E element,Node<E> next){
        this.element = element;
        this.next = next;
    }

}
