/*
1、获取当前线程对象
    Thread currentThread = Thread.currentThread();
    返回值就是当前线程

2、获取现场对象的名字
    线程对象.getName();

3、修改线程对象的名字
    线程对象.setName("线程名字")

4、当线程没有设置名字的时候，默认的名字的规律：
    Thread-0
    Thread-1
    Thread-2
    Thread-3
    ...
 */
public class GetCurrentThread{
    public static void main(String[] args) {
        // 这个代码出现在main方法中，所以当前线程就是主线程
        Thread currentThread = Thread.currentThread();
        System.out.println(currentThread.getName()); // main

        MyThread1 t1 = new MyThread1();

        // 设置线程的名字
        //t1.setName("tttt");

        // 获取线程的名字
        System.out.println(t1.getName());  // 默认名字：Thread-0

        MyThread1 t2 = new MyThread1();
        System.out.println(t2.getName()); // Thread-1

        t1.start();
        t2.start();
    }
}

class MyThread1 extends Thread{
    public void run(){
        for (int i = 0; i < 20; i++) {
            // 获取当前线程对象 Thread-0  Thread-1
            // 当Thread-0线程执行run方法，那么这个当前线程就是Thread-0
            // 当Thread-1线程执行run方法，那么这个当前线程就是Thread-1
            Thread currentThread = Thread.currentThread();
            System.out.println(currentThread.getName()+"-->" + i);

            // 因为继承了Thread类，所以子类可以使用super 或 this的方式调用线程名字
            // System.out.println(super.getName() + "-->" + i);
            // System.out.println(this.getName() + "-->" + i);
        }
    }
}
