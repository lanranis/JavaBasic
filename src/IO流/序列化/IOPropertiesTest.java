package IO流.序列化;

import java.io.FileReader;
import java.util.Properties;

public class IOPropertiesTest {
    public static void main(String[] args) throws Exception{
        /*
        properties是一个Map集合，key和value都是String类型；
        想将userinfo中的数据加载到properties对象当中。
         */

        //新建一个输入流对象
        FileReader fr = new FileReader("src/IO流/序列化/userinfo");

        // 新建一个map集合
        Properties pro = new Properties();

        // 调用properties对象的load方法将文件的数据加载到map集合当中；
        // 文件中的数据顺着管道加载到Map集合中，其中等号左边做key，右边做value
        pro.load(fr);

        // 通过key来获取value
        String username = pro.getProperty("username");
        String password = pro.getProperty("password");
        System.out.println(username);
        System.out.println(password);
    }
}
