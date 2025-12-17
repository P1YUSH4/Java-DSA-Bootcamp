public class Pattern3 {
    public static void main(String[] args) {
        Pattern1(5);
        
    }
    static void Pattern1(int n) {
        for (int row = 1; row <= n; row++) {
             //for every row, run the col
            for(int col = 1; col <= n - row + 1; col++) {
                System.out.print("* ");
            }
            //when one row is printed, we need to add a new line
            System.out.println();
        }
    }
}
