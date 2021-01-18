package com.zzw.reflect;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/*
反射类中的方法
 */
public class ReflectMethod {
    public static void main(String[] args) throws ClassNotFoundException {
        // 获取类
        Class userService = Class.forName("com.zzw.bean.UserService");

        // 获取Method
        Method[] methods = userService.getDeclaredMethods();
        System.out.println(methods.length);

        for (Method method : methods) {
            // 获取方法修饰符列表
            String modifierName = Modifier.toString(method.getModifiers());
            System.out.print(modifierName + " ");

            // 获取方法返回值类型
            Class returnType = method.getReturnType();
            String returnTypeName = returnType.getName();
            System.out.print(returnTypeName + " ");

            // 获得方法名
            String methodName = method.getName();
            System.out.println(methodName + " ");

            // 获得方法的修饰符列表
            Class[] parameterTypes = method.getParameterTypes();
            for (Class parameterType : parameterTypes) {
                System.out.println(parameterType.getSimpleName());
            }

        }
    }
}
