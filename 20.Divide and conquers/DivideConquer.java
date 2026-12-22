import java.util.*;

public class DivideConquer {

    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // for merge sort array reate function

    public static void mergeSort(int arr[], int si, int ei) { // this is recursion function
        // base case
        if (si >= ei) {
            return;

        }

        // work
        int mid = si + (ei - si) / 2; // or (si+ei) / 2
        mergeSort(arr, si, mid); // this is left part
        mergeSort(arr, mid + 1, ei); // this is right part
        merge(arr, si, mid, ei);

    }

    public static void merge(int arr[], int si, int mid, int ei) { // this is merge function-->
        int temp[] = new int[ei - si + 1]; // ye temp array make kiye jo dono ko merge kar sake l and r

        int i = si; // this is for iterator for left part
        int j = mid + 1; // this is iterator for right part
        int k = 0; // iterator for temp arr

        while (i <= mid && j <= ei) {
            if (arr[i] < arr[j]) {
                temp[k] = arr[i];
                i++;

            } else {
                temp[k] = arr[j];
                j++;
            }
            k++;
        }
        // left part
        while (i <= mid) {
            temp[k++] = arr[i++];

        }

        // right part
        while (j <= ei) {
            temp[k++] = arr[j++];

        }

        // cpoy temp to original array
        for (k = 0, i = si; k < temp.length; k++, i++) {
            arr[i] = temp[k];
        }
    }

    public static void main(String[] args) {
        int arr[] = { 6, 3, 9, 5, 6, 8 };
        mergeSort(arr, 0, arr.length - 1);
        printArr(arr);
        System.out.println("helli");

    }
}
