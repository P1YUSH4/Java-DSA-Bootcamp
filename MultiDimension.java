
import java.util.Scanner;

public class MultiDimension {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
     //   int[][] arr = new int[3][3];
        

      //  int[][] arr = {
        //    {1, 2, 3},  //0th index
       //     {4, 5, 6},   //1st index
        //    {6, 7, 8, 9}  //2nd index
      // };

    int[][] arr = new int[3][2];
    System.out.println(arr.length);
    //input
    for (int row = 0; row < arr.length; row++) {
        // You can add input logic here if needed
        for (int col = 0; col < arr[row].length; col++) {
            arr[row][col] = in.nextInt();
        }
    }
    //output
   // for (int row = 0; row < arr.length; row++) {
        // You can add input logic here if needed
      //  for (int col = 0; col < arr[row].length; col++) {
      //      System.out.println(arr[row][col]);
//}
       // System.out.println();

 // }

    // output
    //for(int row = 0; row < arr.length; row++) {
     //   System.out.println(java.util.Arrays.toString(arr[row]));
  //  }
 // for(int[] a : arr) {
    //System.out.println(Array.toString(a));
  //}
  
}
}