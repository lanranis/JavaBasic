package com.zzw.customAnnotation1;

/*
@CustomAnnotation 只允许出现在以下两个位置
 */

@CustomAnnotation
public class AnnotationDemo {

    @CustomAnnotation
    public void doSomething() {}
}
