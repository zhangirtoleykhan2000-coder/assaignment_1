import java.util.Scanner;
public class Task1 {
    static int calls = 0;

    static long sum(int n, int b) {
        calls++;

        if (n == 0) {
            return 0;
        }

        return n % b + sum(n / b, b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int b = sc.nextInt();

        if (n < 0 || b < 2 || b > 10) {
            System.out.println();
            return;
        }

        System.out.println(sum(n, b));
        System.out.println(calls);
    }
}