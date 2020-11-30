/*
守护线程
 */
public class Daemon {
    public static void main(String[] args) {
        Thread t = new BackupDataThread();
        t.setName("备份数据的线程");
        t.setDaemon(true);
        t.start();
        // 主线程是用户线程
        for (int i = 0; i < 10; i++) {
            System.out.println(Thread.currentThread().getName() + "--->" + i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class BackupDataThread extends Thread {
    @Override
    public void run() {
        int i = 0;
        // 即使是死循环，但是由于该线程是守护线程，当用户线程结束，守护线程自动结束
        while(true){
            System.out.println(this.getName() + "--->" + ++i);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}