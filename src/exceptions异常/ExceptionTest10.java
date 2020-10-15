package exceptions异常;

public class ExceptionTest10 {
    public static void main(String[] args) {
        /*
        try和finally可以没有catch，单独一起联合使用
        try不能单独使用

        以下代码执行顺序：
        先执行try
        再执行finally
        最后执行 return（return语句只要执行方法必然结束）
         */
        try{
            System.out.println("try...");
            return;
        }finally {
            System.out.println("finally...");
        }

        //这里不能写语句，因为这个代码无法被执行到
        //System.out.println("dfsf");

    }
}
