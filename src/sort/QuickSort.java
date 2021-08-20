package sort;

import java.util.Arrays;

/**
 * @Author lanRan
 * @Date 2021/8/14 11:41
 * @Version 1.0
 **/
public class QuickSort {
    public static void main(String[] args) {
        int[] arr = {99,5,33,77,134,11,87,46,982};
        quickSort(arr, 0, arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
    public static void quickSort(int[] arr,int l,int r){
        if(l >= r) return;
        int i = l;
        int j = r;
        int x = arr[l];
        while(i < j){
            while(i < j && arr[j] > x){
                j--;
            }
            if(i < j)
                arr[i++] = arr[j];

            while(i < j && arr[i] < x){
                i++;
            }
            if(i < j)
                arr[j--] = arr[i];
        }
        arr[i] = x;
        quickSort(arr, l, i-1);
        quickSort(arr, i+1, r);
    }
}
