package Second;

import com.sun.xml.internal.ws.api.model.wsdl.WSDLOutput;
import org.w3c.dom.ls.LSOutput;

/**逻辑运算符：
 * &  逻辑与
 * |  逻辑或
 * !  逻辑非    取反，单目运算符
 * ^  逻辑异或  两边的算子不一样，结果为true
 *
 *  && 短路与
 *  || 短路或
 *
 *  短路与和逻辑与的运算结果相同，只不过短路与存在短路现象
 *  短路或和逻辑或的运算结果相同，只不过短路或存在短路现象
 *
 *   什么情况下发生短路与？
 *      第一个表达式执行结果是false，会发生短路与；
 *
 *   什么情况下发生短路或？
 *     第一个表达式执行结果是true，会发生短路或；
 */
public class Operator {
    public static void main(String[] args) {

        //逻辑与
        int x = 10;
        int y = 8;
        System.out.println( x < y & ++x < y);
        System.out.println(x); //11

        //短路与
        int i = 10;
        int j = 8;
        //i < j,整个表达式已经可以确定为false
        //所以后面的表达式没有再执行，这种现象称为短路现象
        System.out.println( i < j && ++i < j);
        System.out.println(i); //10

        /*
        在某个角度看，短路与更智能，由于后面的表达式可能不执行，所以执行效率高。
         */
    }
}
