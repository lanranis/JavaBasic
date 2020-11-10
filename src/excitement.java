import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;


public class excitement {
    public static void main(String[] args) {
        类型的相互转换();
    }
    public static void 类型的相互转换(){

        //Integer --> String 静态方法
        Integer i1= new Integer(123);
        String.valueOf(i1);
        //Integer --> int 实例方法
        Integer i2 = new Integer(123);
        i2.intValue();


        //String --> Integer 静态方法
        Integer.valueOf("123");
        //String --> int 静态方法
        Integer.parseInt("123");


        //int --> String
        String.valueOf(123);
        //int --> Integer
        Integer.valueOf(123);
    }
}
class other{
    public static void main(String[] args) {
        twoSum();
    }

    //包含了将Object集合转为int数组
    public static int[] intersection(){

        int index = 0;
        int[] nums1 = {1,2,2,3};
        int[] nums2 = {1,2};
        Collection num3 = new ArrayList();

        for(int i = 0;i<nums1.length;i++)
            for(int j = 0;j<nums2.length;j++){
                if(nums1[i] == nums2[j]){
                    if(num3.isEmpty())
                        num3.add(nums1[i]);
                    if(!num3.contains(nums1[i]))
                        num3.add(nums1[i]);
                }
            }

        //将集合转为转为数组
        Object[] obj =  num3.toArray();

        int size = obj.length;
        int[] num = new int[size];

        //将Object数组元素先转为字符串，再用Integer的parseInt方法将字符串转为int类型
        for (Object n:obj) {
            num[index++] = Integer.parseInt(n.toString());
            System.out.println(n);
        }

        return num;
    }

    public static int[] twoSum(){
        int[] array = {1,5,8,6,8,5};
        int target  = 6;
        int[] result = new int[2];
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = i+1; j < array.length; j++) {
                if(array[i] + array[j] == target) {
                    result[0] = i;
                    result[1] = j;
                    System.out.println(Arrays.toString(result));
                    return result;
                }
            }
        }
       return result;

    }
}
