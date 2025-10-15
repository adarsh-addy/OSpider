public class P1 {
    public static void printPattern(int n) {
        for (int i = 1; i <= n; i++) {
            // If row number is odd → print one star
            if (i % 2 != 0)
                System.out.println("*");
            else
                System.out.println("**");
        }
    }

    public static void main(String[] args) {
        int n = 4;
        printPattern(n);
    }
}
