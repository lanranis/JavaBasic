package IO流.BufferedReaderTest;

import java.io.*;

/**BufferedReader：带有缓冲区的字符输入流
 *      使用这个流的时候不需要自定义char数组，或者说不需要自定义byte数组，自带缓冲；
 */

public class BufferedReaderTest2 {
    public static void main(String[] args) throws IOException {

        // 字节流
        FileInputStream in = new FileInputStream("src/IO流/BufferedReaderTest/BufferedReaderTest1.java");

        // 通过转换流转换（InputStreamReader将字节流转换成字符流）
        // in是节点流，reader是包装流
        InputStreamReader reader = new InputStreamReader(in);

        // 这个构造方法只能传一个字符流，不能传字节流
        // reader是字节流，br是包装流
        BufferedReader br = new BufferedReader(reader);

        String s = null;
        while((s = br.readLine()) != null){
            System.out.println(s);
        }

        // 关闭流，对于包装流来说，只需要关闭最外层流就行，里面的节点流会自动关闭（可以看源代码）
        br.close();

    }
}
