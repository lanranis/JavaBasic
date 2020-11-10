/*
获取线程优先级
 */
public class ThreadTest10 {
    public static void main(String[] args) {
        System.out.println("最低优先级" + Thread.MIN_PRIORITY);  // 1
        System.out.println("默认优先级" + Thread.NORM_PRIORITY); // 5
        System.out.println("最高优先级" + Thread.MAX_PRIORITY);  // 10

        // 获取当前线程对象，获取当前线程的优先级
        int threadPriority = Thread.currentThread().getPriority();
        System.out.println(Thread.currentThread().getName() + "线程优先级是：" + threadPriority);

        Thread t = new Thread(new Runnable3());
        t.setName("分支线程");
        t.start();
    }
}

class Runnable3 implements Runnable{
    @Override
    public void run(){
        int threadPriority = Thread.currentThread().getPriority();
        System.out.println(Thread.currentThread().getName() + "线程优先级是：" + threadPriority);
    }
}