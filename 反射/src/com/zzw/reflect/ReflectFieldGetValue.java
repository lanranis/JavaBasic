package com.zzw.reflect;

import java.lang.reflect.Field;

/*
必须掌握：
    怎么通过反射机制访问一个java对象的属性的值
        给属性赋值 set
        获取属性的值 get
 */
public class ReflectFieldGetValue {
    public static void main(String[] args) throws Exception {

        Class sc = Class.forName("com.zzw.bean.Student");
        Object obj = sc.newInstance(); //obj就是一个Student对象

        // 获取name属性（根据属性名称获取Field）
        Field nameField = sc.getDeclaredField("name");

        /*
        虽然使用了反射机制，但是三要素还是缺一不可：
            1.对象
            2.属性
            3.值
        注意：反射机制虽然让代码复杂，但是为了 灵活 也是值得的
         */
        // 给obj对象（Student对象）的name属性赋值
        nameField.set(obj,"郑智伟");

        // 读取属性的值
        // 两个要素：获取obj对象的name属性的值
        System.out.println(nameField.get(obj)); // 郑智伟


        // 可以访问是有属性吗？ ==> 能
        Field noField = sc.getDeclaredField("no");
        // 通过这个方法来打破封装，缺点就是打破封装，这样会使外部也可以访问到private修饰的属性
        noField.setAccessible(true);
        noField.set(obj,123);
        System.out.println(noField.get(obj));
    }
}
