package second.operator;

import java.util.Scanner;

/**  三元运算符/三目运算符/条件运算符
 *
 *      1、语法规则：
 *       布尔表达式 ？ 表达式1 ：表达式2
 *
 *      2、三元运算符的执行原理：
 *      当布尔表达式的结果为true的时候，选择表达式1作为整个表达式的执行结果
 *      当布尔表达式的结果为false的时候，选择表达式2作为整个表达式的执行结果
 *
 */
public class Operator3 {
    public static void main(String[] args) {
        boolean sex = false;
        char ch = sex ? '男' : '女';
        System.out.println(ch);

        System.out.println(sex ? '男' : "woman");

        Scanner scanner = new Scanner(System.in);
        int age = scanner.nextInt();
    }
}
