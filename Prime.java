public class Prime {
    public static boolean isPrime(int n) {
        if (n <= 1) return false;          // 0 and 1 are not prime
        if (n == 2) return true;           // 2 is prime
        if (n % 2 == 0) return false;      // even numbers > 2 are not prime

        // check odd divisors only up to sqrt(n)
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;  // divisible by i -> not prime
        }
        return true;
    }

    public static void main(String[] args) {
        for (int i = 0; i <= 20; i++) {
            System.out.println(i + " -> " + isPrime(i));
        }
    }
}

