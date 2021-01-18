package com.zzw.reflect;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class ReflectMethodDecompile {
    public static void main(String[] args) throws ClassNotFoundException {

        StringBuilder s = new StringBuilder();

        Class userServiceClass = Class.forName("com.zzw.bean.UserService");
        s.append(Modifier.toString(userServiceClass.getModifiers()) + " class " + userServiceClass.getSimpleName() + " {\n");

        Method[] methods = userServiceClass.getDeclaredMethods();

        for (Method method : methods) {

            s.append("\t");
            s.append(Modifier.toString(method.getModifiers()));
            s.append(" ");

            s.append(method.getReturnType().getSimpleName());
            s.append(" ");

            s.append(method.getName());
            s.append(" ");

            s.append("(");
            Class[] parameterTypes = method.getParameterTypes();
            for (Class parameterType : parameterTypes) {
                s.append(parameterType.getSimpleName());
                s.append(",");
            }

            if(s.charAt(s.length() - 1) == (','))
                s.deleteCharAt(s.length() - 1);
            s.append(") {");
            s.append("}\n");
        }
        s.append("\n}");
        System.out.println(s);
    }
}
