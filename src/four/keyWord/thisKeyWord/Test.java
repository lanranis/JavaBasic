package four.keyWord.thisKeyWord;


public class Test {
    public static void main(String[] args) {
    //使用类名调用
        Test.doSome();
    //省略调用
        doSome();

        Test t = new Test();
        t.doSome();

        t = null;//引用为空

        //带有static的方法，其实既可以使用类名的方式访问，也可以使用引用的方式访问
        //但是即使使用引用的方式去访问，实际上执行的时候和引用指向的对象无关
        //在开发过程中使用引用调用static方法时，会出现警告
        //建议使用类名的方式访问
        t.doSome();//这里不会出现空指针异常
    }

    public static void doSome(){
        System.out.println("do Some!");
    }
}
