import java.util.HashMap;
import java.util.Map;

/**
 * @Author lanRan
 * @Date 2021/10/28 14:44
 * @Version 1.0
 **/
public class d {
    public static void main(String[] args) {
        Map<Integer, String> m = new HashMap<>();
        m.put(0, "未成班");
        m.put(1, "未开班");
        m.put(2, "进行中");
        m.put(3, "完成");
        m.put(4, "取消");
        System.out.println(m.get(new Integer(0)));
    }
}
