import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask; //JUC包下的，属于java的并发包，旧JDK没有这个包，新特性

/*
实现线程的第三种方式：实现Callable接口
    优点：可以获取到线程的执行结果
    缺点：效率比较低，在获取t线程执行结果的时候，当前线程受阻塞，导致效率低
 */
public class CallableTest {
    public static void main(String[] args){
        // 第一步：创建一个“未来任务类”对象
        FutureTask t = new FutureTask(() -> {
            // 线程执行一个任务，执行之后可能会有一个执行结果
            System.out.println("call method begin");
            Thread.sleep(3000);
            System.out.println("call method end!");
            return "子线程结束";
        });

        // 创建线程对象
        Thread thread = new Thread(t);
        thread.start();

        // 在主线程中获取thread线程中的返回结果
        try {
            Object obj =t.get();
            System.out.println(obj);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e) {
            e.printStackTrace();
        }
        // main方法这里的程序要想继续执行必须等待get()方法的结束
        // 而get()方法可能会等待很久，因为get()方法是为了拿到另一个线程的执行结果，而另一个线程执行时间可能需要很长
        // 因此get()方法的执行会导致当前线程阻塞
        System.out.println("main end！");
    }
}
