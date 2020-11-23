package threadsafe3;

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


    /*
    在实例方法上可以使用synchronized，一定锁的是this，不能是其他对象，因此这种方式不灵活

    另外还有一个缺点：synchronized出现在实例方法体上，表示整个方法都需要同步，可能会无故扩大
                    同步的范围，导致程序的执行效率降低，所以这种方式不常用;

    优点：代码节俭了;如果共享的对象就是this，并且需要同步的代码块就是整个方法体，建议使用这种方法


     */
    public synchronized void withdraw(double money){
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


