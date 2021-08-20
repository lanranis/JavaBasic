package IO流.序列化;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

public class ObjectOutputStreamTest1 {
    public static void main(String[] args) throws Exception {
//        List<Student> list = new ArrayList<>();
//        list.add(new Student(12,"安利"));
//        list.add(new Student(14,"章就"));
//        list.add(new Student(16,"达平"));
//
//        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("students"));
//        // 序列化一个集合
//        oos.writeObject(list);
//
//        oos.flush();
//        oos.close();

        // 将集合反序列化
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("students"));
        Object obj = ois.readObject();
        System.out.println(obj);
        ois.close();
    }
}
