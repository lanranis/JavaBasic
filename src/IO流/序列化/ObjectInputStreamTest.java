package IO流.序列化;

import java.io.FileInputStream;
import java.io.ObjectInput;
import java.io.ObjectInputStream;

public class ObjectInputStreamTest {
    public static void main(String[] args) throws Exception{
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("Students"));
        // 开始反序列化，读
        Object obj = ois.readObject();
        // 反序列化的是一个学生对象，所以会调用对象的toString()方法
        System.out.println(obj.toString());

        ois.close();
    }
}
