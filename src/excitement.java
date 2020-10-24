import java.util.Iterator;

public class excitement {
    public static void main(String[] args) {
        类型的相互转换();
    }
    public static void 类型的相互转换(){

        //Integer --> String 静态方法
        Integer i1= new Integer(123);
        String.valueOf(i1);
        //Integer --> int 实例方法
        Integer i2 = new Integer(123);
        i2.intValue();


        //String --> Integer 静态方法
        Integer.valueOf("123");
        //String --> int 静态方法
        Integer.parseInt("123");


        //int --> String
        String.valueOf(123);
        //int --> Integer
        Integer.valueOf(123);
    }
}
