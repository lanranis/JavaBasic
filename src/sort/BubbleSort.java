package sort;

import java.util.Arrays;

/**
 * @Author lanRan
 * @Date 2021/8/14 11:38
 * @Version 1.0
 **/
public class BubbleSort {
    public static void main(String[] args) {
        int[] arr = {99,5,33,77,134,11,87,46,982};
        boolean flag = false;
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if(arr[j] > arr[j+1]){
                    flag = true;
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
            if(!flag)
                break;
            flag = false;
        }
        System.out.println(Arrays.toString(arr));
    }
}
