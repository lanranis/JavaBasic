package 枚举enum;

/**
 * @Author lanRan
 * @Date 2021/8/12 10:09
 * @Version 1.0
 **/
public class Demo {
    enum Color {
        GREEN,
        BLUE,
        YELLOW,
        RED{
            @Override
            public String toString() {
                return "这是红色";
            }
        }
    }

    public static void main(String[] args) {
        Color c = Color.GREEN;
        System.out.println(c);
        for (Color color:Color.values()) {
            System.out.println(color.ordinal()+". "+color.toString());
        }
    }
}
