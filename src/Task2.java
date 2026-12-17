import java.util.Scanner;

public class Task2 {
    static int calls = 0;

    static int max(int[] a, int i) {
        calls++;

        if (i == a.length - 1) {
            return a[i];
        }

        int m = max(a, i + 1);

        if (a[i] > m) {
            return a[i];
        } else {
            return m;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid input");
            return;
        }

        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int ans = max(a, 0);

        System.out.println(ans);
        System.out.println(calls);
    }
}
