package Java进阶.String类;

import com.sun.corba.se.spi.ior.ObjectKey;

public class StringTest4 {
    public static void main(String[] args) {
        //String类常用的方法
        //1、 char charAt(int index)
        char c= "中国人".charAt(1); //"中国人"是一个字符串String对象，只要是对象就能调用方法
        System.out.println(c); // 国

        //2、 boolean contains(CharSequence s)
        // 判断前面的字符串是否包含后面的字符串
        System.out.println("helloworld.java".contains(".java")); //true
        System.out.println("http://www.baidu.com".contains("https://")); //false

        //3、boolean endsWith(String suffix)
        //判断当前字符串是否以某个字符结尾
        System.out.println("test.txt".endsWith(".java"));// false
        System.out.println("test.txt".endsWith(".txt")); // true

        // boolean startsWith(String prefix)
        //判断某个字符串是否以某个子字符串开始
        System.out.println("http://www.baidu.com".startsWith("http")); // true
        System.out.println("http://www.baidu.com".startsWith("https"));// false

        //4、boolean equalsIgnoreCase(String anotherString)
        //判断两个字符串是否相等，同时忽略大小写
        System.out.println("aBc".equalsIgnoreCase("abc")); //true

        //5、byte[] getBytes[]
        //将字符串对象转成字节数组
        byte[] bytes = "abcdef".getBytes();
        for (byte b:bytes) { System.out.println(b); } //97 98 99 100 101 102

        //6、int indexOf(String str)
        //判断某个字符串在当前字符串第一次出现的索引下标
        System.out.println("sfezzwgesee".indexOf("zzw"));

        //7、boolean isEmpty()
        //判断某个字符串是否为空字符串，底层源代码调用的应该是字符串的length()方法
        String s = "a";
        System.out.println(s.isEmpty()); //false

        //8、int length()
        //面试题：判断数组长度和判断字符串长度不一样
        //判断数组长度是length属性，判断字符串长度是length()方法
        System.out.println("abc".length()); //3

        //9、String replace(CharSequence target,CharSequence replacement)
        //替换字符串
        //String的父接口就是：CharSequence
        String newString = "http://www.baidu.com".replace("http://","https://");
        System.out.println(newString);

        //10、String[] split(String regex)
        //拆分字符串
        String[] ymd = "1980-10-7".split("-");
        for (String str:ymd) { System.out.println(str); }

        //11、String substring(int beginIndex)参数：起始下标
        //返回截取字符串
        System.out.println("http://www.baidu.com".substring(7));

        //String substring(int beginIndex，int endIndex)参数：起始下标,结束下标（endIndex-1）
        //beginIndex包括起始位置
        //endIndex不包括结束位置
        //返回截取字符串
        System.out.println("http://www.baidu.com".substring(7,16));

        //12、char[] toCharArray()
        //将字符串转为char数组
        char[] chars = "我是中国人".toCharArray();
        for (char ch:chars) {
            System.out.println(ch);
        }

        //13、String toUpperCase()
        //将字符串全部转为大写
        System.out.println("AFIEHasffeffse".toUpperCase());

        //String toLowerCase()
        //将字符串全部转为小写
        System.out.println("AFIEHasffeffse".toLowerCase());

        //14、String trim()
        //去除前后空白
        System.out.println("  hello  world   ".trim());

        //15、String中只有一个方法是静态的，不需要new对象
        //这个方法是valueOf()，作用是将"非字符串"转为"字符串"
        String str1 = String.valueOf(true);
        String str2 = String.valueOf(100);
        System.out.println(str1);
        System.out.println(str2);

        //这个静态方法valueOf() 方法，参数是一个对象的时候，会自动调用该对象的toString方法吗？
        String str3 = String.valueOf(new Customer());

        //System.out.println(str3);//没有重写toString方法之前是对象内存地址 Java进阶.String类.Customer@1b6d3586

        System.out.println(str3); //重写toString方法之后，则是重写后的方法

        //现在可以研究一下println()方法的源代码
        //由源码可知先调用了String类的valueOf()方法,valueOf()方法里调用了 Integer包装类重写的toString方法，最后会返回一个字符串对象
        System.out.println(100);
        //由源码可知先调用了String类的valueOf()方法,valueOf()方法里调用了 Float包装类重写的toString方法
        System.out.println(3.14);
        //由源码可知先调用了String类的valueOf()方法,valueOf()方法里直接返回"true"或"false"
        System.out.println(true);

        Object obj = new Object();
        //通过源码可以看出：为什么输出一个引用的时候，会调用toString()方法!!
        //先调用了String类的valueOf()方法,接着valueOf()方法又会调用Object类中的toString()方法
        //所以调用一个引用的时候，都会调用该类中的toString()方法
        // 若该类中没有重写toString()方法,则会调用基类Object中的toString()方法
        System.out.println(obj);

        //总结：所以本质上System.out.println()这个方法在输出任何数据的时候，都是先转成字符串再输出的

    }
}
class Customer{
    @Override
    public String toString() {
        return "这是重写后的方法~~";
    }
}
