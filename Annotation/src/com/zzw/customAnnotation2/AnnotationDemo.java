package com.zzw.customAnnotation2;

import java.lang.reflect.Method;

public class AnnotationDemo {

    @CustomAnnotation(username = "zzw",password = "123456")
    public void doSome() {}

    public static void main(String[] args) throws Exception{
        // 获得AnnotationDemo的doSome()方法上面的注解信息

        Class annotationClass = Class.forName("com.zzw.customAnnotation2.AnnotationDemo");

        // 获取doSome方法
        Method doSomeMethod = annotationClass.getMethod("doSome");
        // 判断方法上是否存在这个注解
        if(doSomeMethod.isAnnotationPresent(CustomAnnotation.class)){
            CustomAnnotation annotation = doSomeMethod.getAnnotation(CustomAnnotation.class);
            System.out.println(annotation.username());
            System.out.println(annotation.password());
        }
    }
}
