import java.util.Scanner;

public class Sixth {

    static int count = 0;

    static void hanoi(int n, char from, char to, char through) {
        if (n == 0) {
            return;
        }
        hanoi(n - 1, from, through, to);
        System.out.println("disk " + n + ": " + from + " -> " + to);
        count++;
        hanoi(n - 1, through, to, from);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Type n: ");
        int n = sc.nextInt();
        hanoi(n, 'A', 'C', 'B');
        System.out.println("Moves are: " + count);
    }
}