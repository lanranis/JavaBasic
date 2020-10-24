package exceptions异常;

public class ExceptionTest12 {
    public static void main(String[] args) {

        System.out.println(m());

    }

    /*
    java语法规则：
        java中有这样一条规则：
            方法体中的代码必须遵循自上而下依次逐行执行（亘古不变的语法）
        java中另外一条语法规则：
            return语句一旦执行，整个方法就必须结束（亘古不变的语法）
     */
    public static int m(){
        int i = 100;
        try{
            //这行代码出现在int i = 100;的下面，所以最终结果必须是返回100
            //return语句还必须保证是最后执行的，一旦执行，整个方法结束
            return i; //返回100
        }finally {
            i++;
        }
    }

    /*
    反编译之后的效果：
    public static int m(){
    int i = 100;
    int j = i;
    i++;
    return j;
    }
     */
}
