package threadSafe;

public class Test {
    public static void main(String[] args) {
        // 创建账户对象
        Account act = new Account("act-001",10000);
        // 创建两个线程
        Thread t1 = new AccountThread(act);
        Thread t2 = new AccountThread(act);

        // 设置name
        t1.setName("用户1");
        t2.setName("用户2");

        t1.start();
        t2.start();
    }
}

class Account {

    private String actno; // 账号
    private double balance; // 余额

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
        // 取款之前的余额
        double before = this.getBalance();
        // 取款之后的余额
        double after = before - money;

        // 在这里模拟网络延迟，100%出现问题
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 更新余额
        this.setBalance(after);
    }
}

class AccountThread extends Thread{

    // 两个线程必须共享同一个账户对象
    private Account act;

    // 通过构造方法传递过来账户对象
    public AccountThread(Account act) {
        this.act = act;
    }

    public void run(){
        // run方法的执行表示取款操作
        double money = 5000;
        act.withdraw(money);
        // 取款 多线程并发执行这个方法
        System.out.println("账户"+ act.getActno()+"取款成功，余额" + act.getBalance());
    }
}
