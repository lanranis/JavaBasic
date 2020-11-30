/*
sleep方法面试题
 */
public class SleepInterview {
    public static void main(String[] args) {
        MyThread2 t1 = new MyThread2();
        Thread    t2 = new MyThread2();

        t1.setName("分支线程1");
        t2.setName("分支线程2");

        t1.start();
        t2.start();

        try{
            // 这行代码会让线程t1（分支线程1）进入休眠状态吗？ 不会
            // 在执行的时候还是会转成：Thread.sleep(1000 * 5);
            // 也就是说main线程进入休眠
            t1.sleep(1000 * 5);

            // 同样，线程t2（分支线程2） 也不会进入休眠状态
            // 在执行的时候也还是会转成 ：Thread.sleep(1000 * 5);
            // 同样main线程也会进入休眠
            t2.sleep(1000*5);
        }catch (InterruptedException e){
            e.printStackTrace();
        }

        // 因为上面两个线程分别休眠了5秒，所以10秒后才能在控制台上打印输出
        System.out.println(Thread.currentThread().getName() + "-->" + "hello world!");
    }
}

class MyThread2 extends Thread{
    public void run(){
        for (int i = 0; i < 999; i++) {
            System.out.println(Thread.currentThread().getName() + "-->" + i);
        }
    }
}