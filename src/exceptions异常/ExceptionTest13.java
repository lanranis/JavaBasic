package exceptions异常;
/*
之前在简介方法覆盖的时候，遗留了一个问题？
    重写之后的方法不能比重写之前方法抛出更多（更广泛）的异常，可以更少

总结：
    异常捕捉：
            try
            catch
            finally

    throws 在方法声明位置上使用，表明上报异常信息给调用者
    throw  手动抛出异常
 */
class Animal{
    public void doSome(){}
    public void doOther()throws Exception{}
}

class Cat extends Animal{
    //1、编译报错
    //public void doSome()throws Exception{}

    //2、编译正常
/*  @Override
    public void doOther() throws Exception {}
*/

    //3、编译正常 ：不抛出异常（抛出更少的异常）
/*  @Override
    public void doOther(){}
*/

    //4、编译正常 : 抛出更小的异常
/*  @Override
    public void doOther() throws NullPointerException {}
*/
}
