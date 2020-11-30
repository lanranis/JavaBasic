import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;

/*
使用定时器指定定时任务
 */
public class TimerTest {
    public static void main(String[] args) throws Exception{
        // 创建定时器对象
        Timer timer = new Timer();

        Timer timer1 = new Timer( "timer1",true);// 指定为守护线程

        // 定义格式化规则
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        // sdf.parse()方法用于将输入的字符串转成Date类的对象
        Date firstTime = sdf.parse("2020-11-27 22:31:30");


        // 指定定时任务，第一次执行时间，间隔多久执行一次
        timer.schedule(new LogTimerTask(),firstTime,1000*5);
    }
}

// 编写一个TimerTask抽象类的子类-->定时任务类
// 假设这是一个记录日志的定时任务
class LogTimerTask extends TimerTask {
    @Override
    public void run() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        // sdf.format()方法用于将Date类的对象转成字符串
        String currentTime = sdf.format(new Date());
        System.out.println(currentTime + "：完成了一次数据备份！");
    }
}