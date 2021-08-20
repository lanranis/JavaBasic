package sort;

import java.util.Arrays;

/**
 * @Author lanRan
 * @Date 2021/8/13 12:10
 * @Version 1.0
 * 希尔排序
 **/
public class ShellSort {
    public static void main(String[] args) {
        int[] arr = {99,5,33,77,134,11,87,46,982};

        int insert_index;
        int insert_value;
        for (int gap = arr.length/2; gap > 0; gap /= 2) {
            for (int i = gap; i < arr.length; i++) {
                insert_value = arr[i];
                insert_index = i - gap;
                while(insert_index >= 0 && insert_value < arr[insert_index]){
                    arr[insert_index + gap] = arr[insert_index];
                    insert_index -= gap;
                }
                arr[insert_index + gap] = insert_value;
            }
        }
        System.out.println(Arrays.toString(arr));
        shellSort();
    }
    //另一种写法
    static void shellSort(){
        int[] arr = {99,5,33,77,134,11,87,46,982};
        for (int gap = arr.length/2; gap > 0  ; gap /= 2) {
            for (int i = gap; i < arr.length ; i++) {
                int insert_value = arr[i];
                //int insert_index = i - gap;
                int j;
                for(j = i - gap; j >= 0 && insert_value < arr[j]; j -= gap){
                    arr[j + gap] = arr[j];
                }
                arr[j + gap] = insert_value;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
