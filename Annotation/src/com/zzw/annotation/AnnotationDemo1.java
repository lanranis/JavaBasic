package com.zzw.annotation;
/*
1、注解，或者叫做注释，英文单词是：Annotation
2、注解 Annotation 是一种引用数据类型，编译之后也是生成xxx.class文件
3、语法格式：
    [修饰符列表] @interface 注解类型名{}
 */

public class AnnotationDemo1 {

    // 这个注解表示标注的元素已过时；向程序员传达一个信息，告知已过时。
    @Deprecated
    public static void doSome(){}

    @Deprecated
    public void doOther(){}

    // 在本类中调用不会显示已过时
    public static void main(String[] args) {
        AnnotationDemo1 a = new AnnotationDemo1();
        a.doOther();
        doSome();
    }
}

class T{
    public static void main(String[] args) {
        AnnotationDemo1 a = new AnnotationDemo1();
        a.doOther();
        AnnotationDemo1.doSome();
    }
}
