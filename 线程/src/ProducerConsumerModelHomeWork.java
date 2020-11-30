/*
使用生产者和消费者模式实现：交替输出
    假设只有两个线程，两个线程共享同一个数字；
    输出结果：
        t1-->1
        t2-->2
        t1-->3
        t2-->4
        t1-->5
        t2-->6
        ...
 */
public class ProducerConsumerModelHomeWork {
    public static void main(String[] args) {
        Num num = new Num();
        Thread t1 = new Thread(new ProducerNumber(num),"t1");
        Thread t2 = new Thread(new ConsumerNumber(num),"t2");
        t1.start();
        t2.start();
    }
}
class Num { int i; }

class ProducerNumber implements Runnable {
    Num num;
    public ProducerNumber(Num num){
        this.num = num;
    }

    @Override
    public void run() {
        while (true){
            synchronized (num){
                if(num.i % 2 == 1){
                    try {
                        num.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                num.i++;
                System.out.println(Thread.currentThread().getName() + "-->" +num.i);
                num.notify();
            }
        }
    }
}

class ConsumerNumber implements Runnable {
    Num num;
    public ConsumerNumber(Num num){
        this.num = num;
    }
    @Override
    public void run() {
        while (true){
            synchronized (num){
                if(num.i % 2 == 0){
                    try {
                        num.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                num.i++;
                System.out.println(Thread.currentThread().getName() + "-->" +num.i);
                num.notify();
            }
        }
    }
}