package exceptions异常;
/*
java语言中异常类以什么形式存在呢？
    1、异常类java中以类的形式存在，每一个异常类都可以创建异常对象
    2、异常对应显示生活中是怎么样的？
        火灾（异常类）：
            2008年4月1日，安利家里着火 （异常对象）
            2008年4月2日，艾奇家里着火 （异常对象）
            2008年4月3日，子鸿家里着火 （异常对象）

        类：模板
        对象：实际存在的个体

        钱包丢了（异常类）：
            2008年4月4日，章就的钱包丢了（异常对象）
            2008年4月5日，达平的钱包丢了（异常对象）
 */
public class ExceptionTest2 {
    public static void main(String[] args) {

        //通过“异常类”实例化“异常对象”
        NumberFormatException nfe = new NumberFormatException("数字格式化显示异常！");

        //java.lang.NumberFormatException: 数字格式化显示异常！
        System.out.println(nfe);


        //通过“异常类”实例化“异常对象”
        NullPointerException npe = new NullPointerException("空指针异常！");

        //java.lang.NullPointerException: 空指针异常！
        System.out.println(npe);
    }
}
