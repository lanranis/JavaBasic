package Java进阶.date;

/*
获取自1970年1月1日 00:00:00 到当前系统时间的总毫秒数
    System.currentTimeMillis();
    该方法用来计算某个程序运行的时长

 简单总结System类的相关属性和方法：
    System.out           【out是System类的静态变量】
    System.gc()          【建议启动垃圾回收器】
    System.exit(0)       【退出JVM】
    System.out.println()       【println()方法不是System类的，是PrintStream类的方法】
    System.currentTimeMillis() 【获取自1970年1月1日 00:00:00 到当前系统时间的总毫秒数】

 */
public class DateTest2 {
    public static void main(String[] args) {
        //获取自1970年1月1日 00:00:00 到当前系统时间的总毫秒数
        long nowTimeMillis = System.currentTimeMillis();
        System.out.println(nowTimeMillis);

        //统计一个方法耗时
        //在调用目标方法之前记录一个毫秒数
        long begin = System.currentTimeMillis();

        print();

        //在调用目标方法之后记录一个毫秒数
        long end = System.currentTimeMillis();
        System.out.println("耗费时长"+(end - begin)+"毫秒");

    }
    public static void print(){
        for (int i = 0; i <1000 ; i++) {
            System.out.println(i);
        }
    }
}
