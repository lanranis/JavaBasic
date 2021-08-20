package sort;

import java.util.Arrays;

/**
 * @Author lanRan
 * @Date 2021/8/14 11:51
 * @Version 1.0
 **/
public class SelectSort {
    public static void main(String[] args) {
        int[] arr = {999,5,33,77,134,11,87,46,982};
        int min_index, temp;
        for (int i = 0; i < arr.length - 1; i++) {
            min_index = i;
            for (int j = i + 1; j < arr.length; j++) {
                if(arr[min_index] > arr[j])
                    min_index = j;
            }
            temp = arr[i];
            arr[i] = arr[min_index];
            arr[min_index] = temp;
        }
        System.out.println(Arrays.toString(arr));
    }
}
