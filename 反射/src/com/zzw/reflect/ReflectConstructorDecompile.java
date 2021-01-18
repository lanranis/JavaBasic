package com.zzw.reflect;

        import java.lang.reflect.Constructor;
        import java.lang.reflect.Modifier;

/*
反编译一个类的构造方法   好像反编译属性，方法，构造器都没什么用？
 */
public class ReflectConstructorDecompile {

    public static void main(String[] args) throws Exception{
        StringBuilder s = new StringBuilder();

        // Class studentClass = Class.forName("com.zzw.bean.Student");
        Class studentClass = Class.forName("java.lang.String");

        s.append(Modifier.toString(studentClass.getModifiers()) + " class " + studentClass.getSimpleName() + "{\n");

        Constructor[] constructors = studentClass.getDeclaredConstructors();

        for (Constructor constructor : constructors) {
            s.append("\t");
            s.append(Modifier.toString(constructor.getModifiers()));
            s.append(" ");
            s.append(studentClass.getSimpleName() + "(");


            Class[] parametersTypes = constructor.getParameterTypes();
            for (Class parametersType : parametersTypes) {
                s.append(parametersType.getSimpleName());
                s.append(",");
            }
            if(s.charAt(s.length() - 1) == (','))
                s.deleteCharAt(s.length() - 1);
            s.append("){}\n");
        }

        s.append("}");
        System.out.println(s);

    }
}
