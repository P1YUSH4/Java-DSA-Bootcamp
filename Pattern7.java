public class Pattern7 {
    public static void main(String[] args) {
        pattern7(5);  // fixed method call
    }

    static void pattern7(int n) {
        for (int row = 1; row <= n; row++) {

            // print spaces
            for (int space = 0; space < n - row; space++) {
                System.out.print("  ");
            }

            // print descending numbers
            for (int col = row; col >= 1; col--) {
                System.out.print(col + " ");
            }

            // print ascending numbers
            for (int col = 2; col <= row; col++) {
                System.out.print(col + " ");
            }

            System.out.println();
        }
    }
}
