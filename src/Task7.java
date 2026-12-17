import java.util.Scanner;
public class Task7 {
    static int calls = 0;

    static void gen(int n, String s) {
        calls++;

        if (s.length() == n) {
            System.out.println(s);
            return;
        }

        gen(n, s + "a");

        if (s.length() == 0 || s.charAt(s.length() - 1) != 'b') {
            gen(n, s + "b");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid input");
            return;
        }

        gen(n, "");

        System.out.println("Calls: " + calls);
    }
}
