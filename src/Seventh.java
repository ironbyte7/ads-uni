import java.util.Scanner;

public class Seventh {

    static long calls = 0;

    static long ways(int n) {
        calls++;
        if (n < 0) {
            return 0;
        }
        if (n == 0) {
            return 1;
        }
        return ways(n - 1) + ways(n - 2) + ways(n - 3);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Type n: ");
        int n = sc.nextInt();
        long result = ways(n);

        System.out.println("Result is "+ result);
        System.out.println("Calls: " + calls);
    }
}