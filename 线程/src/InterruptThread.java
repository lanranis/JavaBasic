/*
sleep睡眠太久了，如果叫醒一个正在睡眠的线程？
    注意：这个不是中断线程的执行，而是终止线程的睡眠
 */
public class InterruptThread {
    public static void main(String[] args) {
        Thread t = new Thread(new Runnable1());
        t.setName("t");
        t.start();

        // 希望5秒之后t线程醒来
        try {
            Thread.sleep(1000 * 5);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 中断t线程的睡眠（这种中断睡眠的方式依靠java的异常处理机制：会让当前线程抛出异常，从而中止睡眠）
        t.interrupt();

/*  强行终止一个线程的执行:
        这种方式存在很大的缺点：
            容易丢失数据，因为这种方式是直接将线程杀死，线程没有保存的数据将丢失
        已过时，不建议使用
        t.stop();
 */
    }
}

class Runnable1 implements Runnable{

    // 重点：run方法中的异常不能throws，只能捕获，因为run在父类中没有抛出任何异常，子类不能比父类抛出更多的异常
    @Override
    public void run(){
        System.out.println(Thread.currentThread().getName() + "-->" + "begin");

        // 睡眠一天
        try {
            Thread.sleep(1000 * 60 * 60 * 24);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println(Thread.currentThread().getName() + "-->" + "end");
    }
}
