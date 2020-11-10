/*
让位，当前线程暂停，回到就绪状态，让给其他线程
 */
public class ThreadTest13 {
    public static void main(String[] args) {
        System.out.println(Thread.currentThread().getName() + "--> begin");

        Thread t = new Thread(new Runnable6());
        t.setName("t");
        t.start();

        // 线程合并，t合并到当前线程，当前线程受阻塞，t线程执行到阻塞
        try {
            t.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println(Thread.currentThread().getName() + "--> over");
    }
}

class Runnable6 implements Runnable{
    @Override
    public void run() {
        for (int i = 1; i <= 10000; i++) {
            System.out.println(Thread.currentThread().getName() + "-->" + i);
        }
    }
}