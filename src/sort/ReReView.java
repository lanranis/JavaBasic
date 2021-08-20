package sort;

import java.util.Arrays;

/**
 * @Author lanRan
 * @Date 2021/8/18 11:54
 * @Version 1.0
 **/
public class ReReView {
    public static void main(String[] args) {
        bubbleSort();
        selectSort();
        insertSort();
        shellSort();
        int[] arr = {999,5,33,77,134,11,87,46,682};
        quickSort(arr,0,arr.length - 1);
        System.out.println(Arrays.toString(arr));
    }

    static void bubbleSort() {
        int[] arr = {999,5,33,77,134,11,87,46,682};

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
            if(flag)
                flag = false;
            else
                break;
        }
        System.out.println(Arrays.toString(arr));
    }
    static void selectSort() {
        int[] arr = {999,5,33,77,134,11,87,46,682};
        int min_index,min_value;
        for (int i = 0; i < arr.length - 1; i++) {
            min_value = arr[i];
            min_index = i;
            for (int j = i + 1; j < arr.length; j++) {
                if(min_value > arr[j]){
                    min_value = arr[j];
                    min_index = j;
                }
            }

            arr[min_index] = arr[i];
            arr[i] = min_value;
        }
        System.out.println(Arrays.toString(arr));
    }

    static void insertSort() {
        int[] arr = {999,5,33,77,134,11,87,46,682};
        int insert_value,insert_index;
        for (int i = 1; i < arr.length; i++) {
            insert_index = i - 1;
            insert_value = arr[i];
            while(insert_index >= 0 && insert_value < arr[insert_index]){
                arr[insert_index + 1] = arr[insert_index];
                insert_index --;
            }
            arr[insert_index + 1] = insert_value;
        }
        System.out.println(Arrays.toString(arr));
    }

    static void shellSort() {
        int[] arr = {999,5,33,77,134,11,87,46,682};
        int insert_value,insert_index;
        for (int gap = arr.length/2; gap > 0 ; gap /= 2) {
            for (int i = gap; i < arr.length; i++) {
                insert_index = i - gap;
                insert_value = arr[i];
                while(insert_index >= 0 && insert_value < arr[insert_index]){
                    arr[insert_index + gap] = arr[insert_index];
                    insert_index -= gap;
                }
                arr[insert_index + gap] = insert_value;
            }
        }
        System.out.println(Arrays.toString(arr));
    }

    static void quickSort(int[] arr, int l, int r) {
        if (l >= r) return;
        int i = l, j = r, x = arr[l];
        while(i < j){
            //找到比x小的数移到左边
            while(i < j && arr[j] > x)
                j--;
            if(i < j)
                arr[i++] = arr[j];
            while(i < j && arr[i] < x)
                i++;
            if(i < j)
                arr[j--] = arr[i];
        }
        arr[i] = x;
        quickSort(arr, l, i - 1);
        quickSort(arr, i+1, r);
    }
}
