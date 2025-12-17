import java.util.Arrays;

public class RecursiveInsertionSort {
    public static void main(String[] args) {
        int[] arr = {12, 11, 13, 5, 6};
        RecursiveInsertionSort(arr, arr.length);
        System.out.println(Arrays.toString(arr));
        
    }
    static void RecursiveInsertionSort(int[] arr, int n) {
        //Base case
        if(n <= 1) {
            return;
        }

        int last = arr[n - 1];
        int j = n - 2;

        // Sort first n-1 elements
        RecursiveInsertionSort(arr, n - 1);

        // Insert last element at its correct position
        while(j >= 0 && arr[j] > last) {
            arr[j + 1] = arr[j];
            j--;
        }
        arr[j + 1] = last;
    }
}
