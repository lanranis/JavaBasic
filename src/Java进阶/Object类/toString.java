package Java进阶.Object类;

/*
关于Object类中的toString()方法
    返回对象的字符串表示形式

    1、源码：
        public String toString() {
            getClass().getName() + '@' + Integer.toHexString(hashCode())
        }
        源码上toString()方法的默认实现是：
            类名@对象的内存地址转换为十六进制的形式

    2、SUN公司设计toString() 方法的目的是？
        通过调用这个方法可以将一个"java对象"转换成"字符串"的表示形式

    3、 建议所有子类覆盖此方法。
        toString()方法的结果应该是一个简明扼要的表达，容易让人阅读。

    注意：输出引用的时候，会自动调用该引用的toString方法
 */
public class toString {
    public static void main(String[] args) {
        P p = new P();
        System.out.println(p);//自动调用toString()方法
    }
}

class P{}