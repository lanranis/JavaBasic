package second.operator;

/**关于java中的"+"运算符：
 * 1、"+"运算符在java语言中有两个作用：
 *      加法运算，求和
 *      字符串的连接运算
 *
 * 2、当"+"运算符两边的数据都是数字，一定进行加法运算
 *
 * 3、当"+"运算符两边的数据只要有一边的数据是字符串，则一定进行字符串拼接运算
 *    并且，连接运算之后的结果还是一个字符串类型
 *
 *    数字 + 数字 = 数字  【求和】
 *    数字 + 字符串 = 字符串  【字符串连接】
 */

public class Operator2 {
    public static void main(String[] args) {

        System.out.println(10 + 20 + "30");//3030
        System.out.println(10 + (20 + "30"));//102030
    }
}
