package package和import;

import java.util.Scanner;

/*
关于java语言中的package和import机制：
    1、为什么使用package？
        package是java中包机制，包机制的作用是为了方便程序的管理
        不同功能的类分别放在不同的包下

    2、package怎么用？
        package是一个关键字，后面加包名  只出现在java源代码中的第一句
        package java.util.lang

    3、包名的命名规范？
        一般都采用公司域名倒序的方式
            公司域名倒序 + 项目名 + 模块名 + 功能名

    4、import什么时候使用？
        A类和B类不在同一个包下，A类中使用B类，需要使用import，若在同一个包下，则不需要
        java.lang.*; 这个包下的类不需要使用import导入

    5、import怎么用？
        import语句只能出现在package语句之下，class声明语句之上
        import语句可以采用星号的方式
 */
public class Package {
    public static void main(String[] args) {
        System.out.println(Package.class);
        Scanner sc = new Scanner(System.in);
    }
}
