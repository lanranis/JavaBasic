import java.util.ArrayList;
import java.util.List;
/*
1、使用wait()方法和notify()方法实现“生产者和消费者模式”
2、什么是“生产者和消费者模式”？
    生产线程负责生产，消费线程负责消费
    生产线程和消费线程要达到均衡
    这是一种特殊的业务需求，在这种特殊的情况下需要使用wait()和notify()方法

3、wait()和notify()方法不是线程的对象，是普通的java对象都拥有的方法
4、wait()和notify()方法是建立在线程同步的基础之上，多线程需要同时操作一个仓库，会有线程安全问题

模拟需求：
    仓库采用List集合
    List集合中假设只能存储1个元素,1个元素就表示仓库满了
    如果List集合集合中元素个数为0，就表示仓库空了
    保证List集合中永远都是最多存储1个元素
 */
public class ProducerConsumerModel {
    public static void main(String[] args) {
        List list = new ArrayList();
        Thread producer = new Thread(new Producer(list),"Producer线程");
        Thread consumer = new Thread(new Consumer(list),"Consumer线程");
        producer.start();
        consumer.start();
    }
}

// 生产线程
class Producer implements Runnable{
    // 仓库
    private List list;

    public Producer(List list) {
        this.list = list;
    }

    @Override
    public void run() {
        // 一直生产（使用死循环来模拟一直生产）

        while(true) {
            synchronized (list){
                if (list.size() > 5) { // 数量大于0，让活跃在list对象上的线程入等待状态，无限期等待
                    try {
                        // 当前Producer线程进入等待状态，并释放占有list对象的锁
                        list.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }

                Object obj = new Object();
                list.add(obj);
                System.out.println(Thread.currentThread().getName() + "--->" + obj);

                // 唤醒正在等待list对象的消费线程消费
                list.notifyAll();
            }
        }
    }
}

// 消费线程
class Consumer implements Runnable{
    private List list;

    public Consumer(List list) {
        this.list = list;
    }

    @Override
    public void run() {

        while(true) {
            synchronized (list){
                // 一直消费（使用死循环来模拟一直消费）
                if (list.size() <= 0) {
                    try {
                        list.wait();// Consumer线程进入等待状态，释放list对象的锁
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }

                Object obj = list.remove(0);
                System.out.println(Thread.currentThread().getName() + "--->" + obj);

                // 唤醒所有正在等待list线程的生产线程生产
                list.notifyAll();
            }
        }
    }
}