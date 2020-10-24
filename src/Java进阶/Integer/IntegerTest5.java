package Java进阶.Integer;
/*
总结之前所学的经典异常：
    空指针异常：NullPointerException
    类型转换异常：ClassCastException
    数组下标越界异常：ArrayIndexOutOfBoundsException
    数字格式化异常：NumberFormatException

 */
public class IntegerTest5 {
    public static void main(String[] args) {
    // 1
        //自动装箱
        Integer x1 = new Integer(12); //旧
        Integer x2 = 12;

        //自动拆箱
        int y1 = x1.intValue(); //旧
        int y2 = x2;

    // 2
        //编译的时候没问题，一切符合java语法，运行时会不会出现异常？
        //不是一个数字可以包装成Integer吗？不能，运行时出现异常
        //Integer a = new Integer("中文");

    // 3
        //重点方法： static int parseInt(String s)
        //静态方法，传参String，返回int  String --> int
        //网页上文本框中输入的100实际上是字符串"100"字符串，后台数据库中要求储存100数字，此时java程序需要将"100"准换成100数字
        int retValue1 = Integer.parseInt("100");
        System.out.println(retValue1);

        //照葫芦画瓢
        double retValue2 = Double.parseDouble("3.14");
        System.out.println(retValue2);

        float retValue3 = Float.parseFloat("1.0");
        System.out.println(retValue3);

    // 4
        //static Integer valueOf(String s)
        //静态方法：传参String，返回int  String -> Integer
        Integer a1 = Integer.valueOf("100");
        System.out.println(a1);

        //static Integer valueOf(int i)
        //静态方法：传参int，返回Integer  int -> Integer
        Integer a2 = Integer.valueOf(100);
        System.out.println(a2);

        Double d1 = Double.valueOf(1);
        System.out.println(d1);

        Double d2 = Double.valueOf("123");
        System.out.println(d2);

    // 5
        //String -> int
        String s1 = "100";
        int i1 = Integer.parseInt(s1);

        //int -> String
        int i2 = 123;
        String s2 = String.valueOf(i2);

        //String -> Integer
        String s3 = "100";
        Integer i3 = Integer.valueOf(s3);

        // Integer ->String
        Integer i4 = 123;
        String s4 = String.valueOf(i4);

        //int -> Integer 自动装箱
        Integer i5 = 123;

        //Integer -> int 自动拆箱
        int i6 = i5;

    }
}
