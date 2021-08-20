package sort;

import java.util.Arrays;

/**
 * @Author lanRan
 * @Date 2021/8/14 11:47
 * @Version 1.0
 **/
public class InsertSort {
    public static void main(String[] args) {
        int[] arr = {99,5,33,77,134,11,87,46,982};

        int insert_value;
        int insert_index;
        for (int i = 1; i < arr.length; i++) {
            insert_value = arr[i];
            insert_index = i - 1;
            while(insert_index >= 0 && insert_value < arr[insert_index]){
                arr[insert_index+1] = arr[insert_index];
                insert_index--;
            }
            arr[insert_index+1] = insert_value;
        }
        System.out.println(Arrays.toString(arr));
        insertSort();
    }
    //另外一种写法
    static void insertSort(){
        int[] arr = {99,5,33,77,134,11,87,46,982};

        for (int i = 1; i < arr.length; i++) {
            for (int j = i; j > 0; j--) {
                if(arr[j] < arr[j-1]){
                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                }
            }
        }

        System.out.println(Arrays.toString(arr));
    }
}
