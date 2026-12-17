import java.util.Scanner;

public class Task6 {
    static int calls = 0;

    static void hanoi(int n, char a, char b, char c) {
        calls++;

        if (n == 0) {
            return;
        }

        hanoi(n - 1, a, c, b);

        System.out.println("disk " + n + ": " + a + " -> " + c);

        hanoi(n - 1, b, a, c);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Enter a positive number");
            return;
        }

        hanoi(n, 'A', 'B', 'C');

        System.out.println("Moves: " + ((int)Math.pow(2, n) - 1));
        System.out.println(calls);
    }
}
