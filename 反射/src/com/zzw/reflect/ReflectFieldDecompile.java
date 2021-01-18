package com.zzw.reflect;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

/*
通过反射机制，反编译一个类的属性Field
 */
public class ReflectFieldDecompile {
    public static void main(String[] args) throws ClassNotFoundException {

        // 为了拼接字符串
        StringBuilder s = new StringBuilder();

        //Class sc = Class.forName("com.zzw.bean.Student");
        Class sc = Class.forName("java.lang.String");

        s.append(Modifier.toString(sc.getModifiers()) + " class " + sc.getSimpleName() + " {\n");

        Field[] fields = sc.getDeclaredFields();
        for(Field field : fields){
            s.append("\t");
            s.append(Modifier.toString(field.getModifiers()));
            s.append(" ");
            s.append(field.getType().getSimpleName());
            s.append(" ");
            s.append(field.getName());
            s.append(";\n");
        }

        s.append("}");
        System.out.println(s);
    }
}
