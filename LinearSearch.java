public class LinearSearch {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int target = 7;
        int ans = linearsearch(nums, target);
        System.out.println(ans);
        
    }
    //search the target and return the element
    static int linearsearch(int[] arr, int target) {
       if(arr.length == 0) {
           return -1;
     }

     
     for (int index = 0; index < arr.length; index++) {
       //     check for element at every index 
           int element = arr[index];
           if(element == target) {
                return element;
          }


    // search in the array
    //static int linearsearch(int[] arr, int target) {
        //if(arr.length == 0) {
        //    return -1;
       // }
        // run a for loop
       // for (int index = 0; index < arr.length; index++) {
       //     //check for element at every index 
      //      int element = arr[index];
      //      if(element == target) {
      //          return index;
     //       }

            
       // }
        //return -1;
        

    }
        return 0;
    
}
    }