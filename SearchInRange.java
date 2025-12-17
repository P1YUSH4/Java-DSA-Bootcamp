public class SearchInRange {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int target = 3;
        int start = 1;
        int end = 4;
        int result = searchInRange(arr, target, start, end);
        System.out.println("Result: " + result);
    }
    static int searchInRange(int[] arr, int target, int start, int end) {
        if(arr.length == 0) {
            return -1;
        }
        for(int index = start; index <= end; index++) {
            int element = arr[index];
            if(element == target) {
                return index;
            } 
        }
        return -1;
    }
}
