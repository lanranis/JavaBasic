package com.zzw.customAnnotation1;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// 可以出现在类和方法中
@Target({ElementType.TYPE,ElementType.METHOD})
// SOURCE：只保留在java源文件中  CLASS：保存在Class文件中  RUNTIME：保存在Class文件中，并且可以被反射机制读取
@Retention(RetentionPolicy.RUNTIME)
public @interface CustomAnnotation {
    String value() default "迪迦奥特曼";
}
