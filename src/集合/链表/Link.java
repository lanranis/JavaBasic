package 集合.链表;

public class Link<E> {
    // 头节点
    Node<E> first;
    // 尾节点
    Node<E> last;
    // 链表长度
    int size;

    // 源码就是这写的，但是源码是双向链表，这个是单向链表
    public void add(E e){
        final Node<E> l = last;
        //双向链表：final Node<E> newNode = new Node<>(l,e,null);
        final Node<E> newNode = new Node<>(e,null);
        last = newNode;
       if(l == null)
           first = newNode;
       else
           l.next = newNode;
       size ++;
    }


    public void show(){
        Node node = first;

        while(node != null){
            System.out.println(node.element);
            node = node.next;
        }
    }
}
