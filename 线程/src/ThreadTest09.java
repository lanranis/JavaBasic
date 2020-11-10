/*
常用的合理终止线程的方式
 */
public class ThreadTest09 {
    public static void main(String[] args) {
        Runnable2 r = new Runnable2();
        Thread t = new Thread(r);
        t.setName("t");
        t.start();

        try {
            Thread.sleep(1000 * 5);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 终止线程
        // 想要什么时候终止t的执行，就将run的值改为false
        r.run = false;
    }
}

class Runnable2 implements Runnable{

    boolean run = true;

    @Override
    public void run(){
        for (int i = 0; i < 10; i++) {
            if(run){
                System.out.println(Thread.currentThread().getName() + "-->" + i);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }else{
                System.out.println("线程终止，在这里可以保存数据等操作");
                return;
            }
        }
    }
}