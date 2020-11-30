/*
设置线程的优先级
 */
public class SetPriority {
    public static void main(String[] args) {
        Thread t = new Thread(new Runnable4());
        t.setName("分支线程");

        // 设置主线程的优先级为 1
        Thread.currentThread().setPriority(1);
        // 设置分支线程的优先级为 10
        t.setPriority(10);
        t.start();

        for (int i = 0; i < 100; i++) {
            System.out.println(Thread.currentThread().getName() + "-->" + i);
        }
    }
}

class Runnable4 implements Runnable{
    @Override
    public void run(){
        for (int i = 0; i < 100; i++) {
            System.out.println(Thread.currentThread().getName() + "-->" + i);
        }
    }
}
