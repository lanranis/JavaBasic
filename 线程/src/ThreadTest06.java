/*
关于线程的sleep方法：
    static void sleep(long millis)
    1、静态方法
    2、参数是毫秒
    3、作用：让当前线程进入休眠，进入“阻塞状态”，放弃占有CPU时间，让给其他线程使用
        这行代码若是出现在A线程中，A线程会进入休眠状态
        这行代码若是出现在B线程中，B线程会进入休眠状态

    4、Thread.sleep方法，可以做到这种效果：
        间隔特点的时间，去执行一段特定的代码，每隔多久执行一次
 */
public class ThreadTest06 {
    public static void main(String[] args) {

        // 让当前线程进入休眠，睡眠5秒 当前线程是主线程
        try {
            Thread.sleep(1000*5);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 5秒之后执行这里的代码
        System.out.println("5秒后执行本行代码！");

        // 间隔特定的时间（1秒）输出
        for (int i = 0; i < 10; i++) {
            System.out.println(Thread.currentThread().getName() + "-->" + i);

            // 睡眠1秒
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
