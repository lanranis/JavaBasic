package threadsafe2;

public class Account {

    private String actno; // 账号
    private double balance; // 余额

    // 共享对象
    Object obj = new Object();

    public Account() {}

    public Account(String actno, double balance) {
        this.actno = actno;
        this.balance = balance;
    }

    public String getActno() {
        return actno;
    }
    public void setActno(String actno) {
        this.actno = actno;
    }
    public double getBalance() {
        return balance;
    }
    public void setBalance(double balance) {
        this.balance = balance;
    }
    // 取款的方法
    public void withdraw(double money){
        // 以下几个线程必须是线程排队的，不能并发
        // 一个线程把这里的代码全部执行结束之后另一个线程才能进来
        /*线程同步机制的语法：
            synchronized (){
                线程同步代码块
            }
      synchronized小括号中传的数据是很关键的，
      这个数据必须是多线程共享的数据，才能达到线程排队

      ()中写什么？
        要看想让哪些线程同步
        假设 t1、t2、t3、t4、t5
        若只希望t1、t2、t3排队，t4,t5不需要排队怎么办？
            一定要在()中写一个t1、t2、t3共享的对象，而这个对象对于t4，t5不是共享的

        这里的共享对象是：账户对象
        账户对象是共享的，那么this就是账户对象
        不一定是this，这里只要多线程共享的那个对象就行

        以下代码执行原理：
            1、假设t1和t2线程并发，开始执行以下代码的时候，会有个先后
            2、假设t1先执行了，遇到了synchronized，这个时候会自动找“后面共享对象”的对象锁，
            找到并占有这把锁，然后执行同步代码中的程序，在程序执行过程中一直都是占有这把锁，
            直到遇到同步代码结束，这把锁才会释放
            3、假设t1已经占有这把锁，此时t2也遇到了synchronized关键字，也会去占有后面
            共享对象这把锁，结果这把锁被t1占有，t2只能在同步代码块外面等待t1的结束，
            直到t1把同步代码块执行结束了，t1会归还这把锁，此时t2等到这把锁，然后t2占有这把锁之后，
            进入同步代码块执行程序。

            这样就达到了线程排队执行
            这里需要注意点是；这个共享独享一定要选好，这个共享对象一定是你需要排队执行的这些线程对象所共享的
         */


        /*
        1、可以使用obj这个对象，因为这个对象是一个实例变量，是可以共享的同一个变量
            synchronized (obj) {

        2、写在withdraw方法中的变量：
                是一个局部变量，不是两个线程共享的对象
                Object obj2 = new Object();
                synchronized (obj2)

        3、使用字符串
            synchronized ("abc")
            "abc"在字符串常量池中，所有的线程都共享的对象，所以所有的线程都会同步

        */

        synchronized (this){ // 最适合的语法 this，该同步的时候同步，不该同步的时候不同步
            double before = this.getBalance();
            double after = before - money;
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            this.setBalance(after);
        }
    }
}


