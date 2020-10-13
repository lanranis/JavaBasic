package Java进阶.date;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateTest1 {
    public static void main(String[] args)throws Exception {
    // 1
        //获取系统当前时间（精确到毫秒的系统当前时间）
        Date nowTime = new Date();
        System.out.println(nowTime);

    // 2
        //日期的格式化：将日期类型Date，按照指定的格式化转换
        /*
        yyyy 年
        MM 月
        dd 日
        HH 时
        mm 分
        ss 秒
        SSS 毫秒 毫秒为3位，最高999，1000毫秒代表1秒
        注意：在日期格式中，除了y M d H m s S这些字符不能随便写，剩下的字符格式自己随意组织
         */
        //SimpleDateFormat是java.text包下的，专门负责日期格式化的
        SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS");
        SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss:SSS");
        SimpleDateFormat sdf3 = new SimpleDateFormat("dd/MM/yyyy");

        String nowTimeStr1 = sdf1.format(nowTime);
        String nowTimeStr2 = sdf2.format(nowTime);
        String nowTimeStr3 = sdf3.format(nowTime);

        System.out.println(nowTimeStr1); // 2020-10-13 11:46:00:125
        System.out.println(nowTimeStr2); // 2020/10/13 11:46:00:125
        System.out.println(nowTimeStr3); // 13/10/2020

    // 3
        //假设现在有一个日期字符串String，怎么转成Date类型？
        String time = "2008-08-08 08:18:12";
        //SimpleDateFormat sdf = new SimpleDateFormat("格式不能随便写，要和日期字符串格式相同");
        //注意：字符串的日期格式和SimpleDateFormat对象指定的日期格式要一致，不然会出现异常
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date dateTime = sdf.parse(time);
        System.out.println(dateTime); //Fri Aug 08 08:18:12 CST 2008


    }
}
