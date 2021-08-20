package sort;

import java.util.Arrays;

/**
 * @Author lanRan
 * @Date 2021/8/17 22:45
 * @Version 1.0
 **/
public class Review {
    public static void main(String[] args) {
        ReBubbleSort();
        ReSelectSort();
        ReInsertSort();
        ReShellSort();
        int[] arr = {999,5,33,77,134,11,87,46,682};
        reQuickSort(arr, 0, arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
    public static void ReBubbleSort() {
        int[] arr = {999,5,33,77,134,11,87,46,682};
        boolean flag = false;

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    flag = true;
                }
            }
            if(!flag){
                break;
            }
            flag = false;
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void ReSelectSort() {
        int[] arr = {999,5,33,77,134,11,87,46,682};

        for (int i = 0; i < arr.length; i++) {
            int min_index = i;
            for (int j = i + 1; j < arr.length; j++) {
                if(arr[min_index] > arr[j])
                    min_index = j;
            }
            int temp = arr[min_index];
            arr[min_index] = arr[i];
            arr[i] = temp;
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void ReInsertSort() {
        int[] arr = {999,5,33,77,134,11,87,46,682};
        int insert_value,insert_index;
        for (int i = 1; i < arr.length; i++) {
            insert_value = arr[i];
            insert_index = i - 1;
            while(insert_index >= 0 && arr[insert_index] > insert_value){
                arr[insert_index + 1] = arr[insert_index];
                insert_index --;
            }
            arr[insert_index+1] = insert_value;
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void ReShellSort() {
        int[] arr = {999,5,33,77,134,11,87,46,682};
        for (int gap = arr.length/2; gap > 0; gap /= 2) {
            int insert_value,insert_index;
            for (int i = gap; i < arr.length; i++) {
                insert_value = arr[i];
                insert_index = i - gap;
                while(insert_index >= 0 && arr[insert_index] > insert_value){
                    arr[insert_index + gap] = arr[insert_index];
                    insert_index -= gap;
                }
                arr[insert_index+gap] = insert_value;
            }

        }
        System.out.println(Arrays.toString(arr));
    }

    public static void reQuickSort(int[] arr,int l,int r){
        if(l >= r) return;
        int i = l;
        int j = r;
        int x = arr[l];
        while(i < j){
            while(i < j && x < arr[j])
                j--;
            if(i < j)
                arr[i++] = arr[j];
            while(i < j && x > arr[i])
                i++;
            if(i < j)
                arr[j--] = arr[i];
        }
        arr[i] = x;
        reQuickSort(arr, l, i-1);
        reQuickSort(arr, i+1, r);
    }


}
