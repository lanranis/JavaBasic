package 集合.Map;

import java.util.Properties;

public class PropertiesTest {
    public static void main(String[] args) {
        // 创建一个Properties对象
        Properties pro = new Properties();

        // 需要掌握的方法有两个，一个存，一个取；
        // 这个方法调用put()方法
        pro.setProperty("url","jdbc:mysql://localhost:3306/jdbc?TimeZone=UTC");
        pro.setProperty("driver","com.mysql.cj.jdbc.driver");
        pro.setProperty("username","zzw");
        pro.setProperty("password","123");

        // 通过key获取value
        String url = pro.getProperty("url");
        String driver = pro.getProperty("driver");
        String username = pro.getProperty("username");
        String password = pro.getProperty("password");

        System.out.println(url);
        System.out.println(driver);
        System.out.println(username);
        System.out.println(password);
    }
}
