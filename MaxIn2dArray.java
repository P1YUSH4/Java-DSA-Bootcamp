public class MaxIn2dArray {
    public static void main(String[] args) {
        int[][] arr = {
            {1, 2,3},
            {4, 5, 6, 7},
            {8, 9, 10, 11},
            {12, 13, 14}
        };
        int target = 10;
        // int[] ans = search(arr, target);
        // System.out.println(Arrays.toString(ans));
            int maxValue = max(arr);
            System.out.println("Max value: " + maxValue);
        }
    
        static int max(int[][] arr) {
            int max = Integer.MIN_VALUE;
            for (int row = 0; row < arr.length; row++) {
                for (int col = 0; col < arr[row].length; col++) {
                    if (arr[row][col] > max) {
                        max = arr[row][col];
                    }
                }
            }
            return max;
        }
    }
