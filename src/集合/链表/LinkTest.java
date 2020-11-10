package 集合.链表;

public class LinkTest {
    public static void main(String[] args) {
        Link<String> link = new Link<>();
        link.add("123");
        link.add("456");
        link.add("=============");
        link.show();
        System.out.println(link.size);
    }
}
