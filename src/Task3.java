import java.util.Scanner;

public class Task3 {
    static int calls1 = 0;
    static int calls2 = 0;

    static long pow1(long a, long n, long m) {
        calls1++;

        if (n == 0) {
            return 1 % m;
        }

        return (a * pow1(a, n - 1, m)) % m;
    }

    static long pow2(long a, long n, long m) {
        calls2++;

        if (n == 0) {
            return 1 % m;
        }

        long x = pow2(a, n / 2, m);
        x = (x * x) % m;

        if (n % 2 == 1) {
            x = (x * a) % m;
        }

        return x;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long a = sc.nextLong();
        long n = sc.nextLong();
        long m = sc.nextLong();

        if (n < 0 || m <= 0) {
            System.out.println("Invalid input");
            return;
        }

        a = ((a % m) + m) % m;

        System.out.println(pow1(a, n, m));
        System.out.println(calls1);
        System.out.println(pow2(a, n, m));
        System.out.println(calls2);
    }
}
