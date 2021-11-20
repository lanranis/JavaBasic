package Buider注解;

/**
 * @Author lanRan
 * @Date 2021/9/8 10:55
 * @Version 1.0
 **/
public class Demo {
    public static void main(String[] args) {
        Admin admin = Admin.builder()
                        .id(123456L)
                        .name("zzw")
                        .username("郑智伟")
                        .department("蔗州滨江苑")
                        .email("745532828@qq.com")
                        .encodedpassword("123456789")
                        .build();
        System.out.println(admin);
    }
}
