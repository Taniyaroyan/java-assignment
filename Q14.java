public class Q14 {
    public static void hollowPyramid(int n) {
        for (int i = 1; i <= n; i++) {
            // print leading spaces
            for (int j = i; j < n; j++) {
                System.out.print(" ");
            }
            // print stars and spaces
            for (int j = 1; j <= (2 * i - 1); j++) {
                if (i == 1 || i == n || j == 1 || j == (2 * i - 1)) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        hollowPyramid(5);
    }
}