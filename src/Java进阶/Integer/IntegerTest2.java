package Java进阶.Integer;
/*
基本数据类型             包装类型
------------------------------------------
byte                 java.lang.Byte         父类：Number
short                java.lang.Short        父类：Number
int                  java.lang.Integer      父类：Number
long                 java.lang.Long         父类：Number
float                java.lang.Float        父类：Number
double               java.lang.Double       父类：Number
boolean              java.lang.Boolean      父类：Object
char                 java.lang.Character    父类：Object

1、8种包装类中其中6个都是数字对应的包装类，他们的父类都是Number，可以先研究一下Number中公共方法：
    Number是一个抽象类，无法实例化对象
    Number类中有这样的方法：
        abstract byte byteValue() 以 byte 数据类型返回指定的数值
        abstract short shortValue() 以short 数据类型返回指定的数值
        abstract int intValue() 以 int 数据类型返回指定的数值
        abstract long longValue() 以 long 数据类型返回指定的数值
        abstract float floatValue() 以 float 数据类型返回指定的数值
        abstract double doubleValue() 以 double 数据类型返回指定的数值
    这些方法其实所有的数字包装类的子类都有，这些方法负责拆箱
 */


public class IntegerTest2 {
    public static void main(String[] args) {
        //123这个基本数据类型，进行构造方法的包装达到了:基本数据类型向引用数据类型的转换
        //基本数据类型 --(转换为)-->引用数据类型（装箱）
        Integer i = new Integer(123);

        //将引用数据类型--(转换为)-->基本数据类型（拆箱）
        float f = i.floatValue();
        System.out.println(f); //123.0

        //将引用数据类型--(转换为)-->基本数据类型（拆箱）
        int retValue = i.intValue();
        System.out.println(retValue); //123
    }
}
