/*
让位，当前线程暂停，回到就绪状态，让给其他线程
 */
public class ThreadTest12 {
    public static void main(String[] args) {
        Thread t = new Thread(new Runnable5());
        t.setName("t");
        t.start();

        for (int i = 1; i <= 1000; i++) {
            System.out.println(Thread.currentThread().getName() + "-->" + i);
        }
    }
}

class Runnable5 implements Runnable{
    @Override
    public void run() {
        for (int i = 1; i <= 1000; i++) {
            // 没两个让位一次
            if (i % 2 == 0)
                Thread.yield(); //暂停当前线程让给其他线程
            System.out.println(Thread.currentThread().getName() + "-->" + i);
        }
    }
}