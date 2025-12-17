public class Pattern8 {
    public static void main(String[] args) {
        pattern7(5);  // fixed method call
    }

    static void pattern7(int n) {
        for (int row = 1; row <= 2 * n - 1; row++) {

            int c = row > n ? 2 * n - row : row;

            // print spaces
            for (int space = 0; space < n - c; space++) {
                System.out.print("  ");
            }

            // print descending numbers
            for (int col = c; col >= 1; col--) {
                System.out.print(col + " ");
            }

            // print ascending numbers
            for (int col = 2; col <= c; col++) {
                System.out.print(col + " ");
            }

            System.out.println();
        }
    }
}
