package Java进阶.date;

import com.sun.xml.internal.ws.api.model.wsdl.WSDLOutput;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateTest3 {
    public static void main(String[] args) {
        //这个时间是什么时间？
        //1970-01-01 08:00:00 001
        //有参构造函数 （无参构造函数表示系统时间）
        Date time = new Date(1); //注意：参数是一个毫秒

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss SSS");
        String StrTime = sdf.format(time);

        //北京是东八区，差八个小时
        System.out.println(StrTime); // 1970-01-01 08:00:00 001
    }
}
