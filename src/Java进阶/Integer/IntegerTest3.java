package Java进阶.Integer;
/*
Integer 类的两个构造方法：
    Integer(int)
    Integer(String)
 */
public class IntegerTest3 {
    public static void main(String[] args) {
        //java9之后不建议使用这个构造方法
        //将数字转换成Integer包装方法
        Integer x = new Integer(1);
        System.out.println(x);

        //将String类型的数字，转化成Integer包装类型
        Integer y = new Integer("3");
        System.out.println(y);

        //double --> Double
        Double d = new Double(3.14);
        System.out.println(d);

        //String --> Double
        Double z = new Double("15926");
        System.out.println(z);


        //通过访问包装类的【常量】，来获取最大值和最小值
        System.out.println("byte的最大值："+Byte.MAX_VALUE);
        System.out.println("byte的最小值："+Byte.MIN_VALUE);

        System.out.println("short的最大值："+Short.MAX_VALUE);
        System.out.println("short的最小值："+Short.MIN_VALUE);

        System.out.println("int的最大值："+Integer.MAX_VALUE);
        System.out.println("int的最小值："+Integer.MIN_VALUE);

        System.out.println("long的最大值："+Long.MAX_VALUE);
        System.out.println("long的最小值："+Long.MIN_VALUE);

        System.out.println("float的最大值："+Float.MAX_VALUE);
        System.out.println("float的最小值："+Float.MIN_VALUE);

        System.out.println("double的最大值："+Double.MAX_VALUE);
        System.out.println("double的最小值："+Double.MIN_VALUE);

    }
}
