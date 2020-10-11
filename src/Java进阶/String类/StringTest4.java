package Java进阶.String类;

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

    }
}

