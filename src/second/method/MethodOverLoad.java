package second.method;

/**1、方法的重载：overlord
 *    当功能相似时，尽可能让方法名相同，这个时候就可以使用方法的重载
 *
 * 2、什么条件满足后构成了方法重载？
 *    - 在同一个类中
 *    - 方法名相同
 *    - 参数列表不同：满足其一
 *      * 形参的数据类型不同
 *      * 形参的数据类型的顺序不同
 *      * 形参的个数不同
 *
 *  3、方法重载和什么有关，和什么无关？
 *     (1)和 方法名     有关
 *     (2)和 参数列表   有关
 *     (3)和 返回值类型 无关
 *     (4)和 修饰符类型 无关
 */

public class MethodOverLoad {
    public static void main(String[] args) {

    }

    //形参的数据类型不同
    public static void sum(int i){}
    public static void sum(float i){}

    //形参的数据类型的顺序不同
    public static void sum(int k,double j){}
    public static void sum(double j,int k){}

    //形参的个数不同
    public static void sum(){}
    public static void sum(double j){}
}
