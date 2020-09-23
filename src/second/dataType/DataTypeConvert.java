package second.dataType;

/** 关于基本数据类型之间的互相转换
 *  1、8中基本数据类型当中除布尔类型之外剩下7种类型之间都可以互相转换
 *
 *  2、小容量向大容量转换，称为自动类型转换，容量从大到小排序：
 *      byte < short < int < long < float < double
 *           < char  <
 *      Attention:
 *               任何浮点类型不管占用几个字节，都比整数型容量大
 *               char和short可表示的种类数量相同，但是char可以取更大的正整数
 *
 *  3、大容量转换成小容量，叫做强制类型转换，需要加强制类型转换符，程序才能正常编译通过，但是在运行时可能会损失精度
 *
 *  4、byte，short，char混合运算时，各自先转成int类型再做运算
 *
 *  5、多种数据类型混合运算，先转成容量最大的那种类型再做运算
 */
public class DataTypeConvert {
    public static void main(String[] args) {

        short a = 1234;

        //错误，不能直接将大容量---->小容量
        //byte  b = a;

        //解决方法：进行强制类型转换
        byte  b = (byte)a;

        byte m = 10;//编译通过，没有超出的取值范围
        //编译错误
        //编译器只检查语法，不运行程序，编译器发现b+5的类型是int类型，b变量的数据类型是byte
        //大容量向小容量转换需要加强制转换符，以下程序编译错误
        //byte n= m + 2;

        //纠错：
        //方式1
        byte n= (byte)(m + 2);

        //方式2
        n += 5; //等同于：n= (byte)(m + 2)，其实并不等同于 n = n + 5;

    }
     // have a test in ipad's github
     // just a test emmmm~~
}
