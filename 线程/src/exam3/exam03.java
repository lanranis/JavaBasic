package exam3;
/*
面试题:doOther方法执行的时候需要等待doSome方法的结束吗？
    需要，因为静态方法是类锁，不管创建了几个对象，类锁只有一把
    线程t2需要等待线程t1释放锁后才能执行
 */
public class exam03 {
    public static void main(String[] args) throws InterruptedException{

        Thread t1 = new MyThread(new MyClass(),"t1");
        Thread t2 = new MyThread(new MyClass(),"t2");

        t1.start();
        Thread.sleep(1000 *2);
        t2.start();
    }
}

class MyThread extends Thread {
    private MyClass mc;
    public MyThread (MyClass mc ,String name){
        super(name);
        this.mc = mc;
    }
    @Override
    public void run(){
        if(Thread.currentThread().getName().equals("t1")){
            mc.doSome();
        }
        if(Thread.currentThread().getName().equals("t2")){
            mc.doOther();
        }
    }
}

class MyClass{
    // synchronized 出现在静态方法上是找类锁
    public synchronized static void doSome(){
        System.out.println(Thread.currentThread().getName() + " --> doSome begin");
        try {
            Thread.sleep(1000*5);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
        System.out.println(Thread.currentThread().getName() + " --> doSome over");
    }

    public synchronized static void doOther(){
        System.out.println(Thread.currentThread().getName() + " --> doOther begin");
        System.out.println(Thread.currentThread().getName() + " -->   doOther over");
    }
}