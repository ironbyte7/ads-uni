import java.util.Scanner;

public class First{
    static int calls = 0;
    static int count(int n, int b, int sum){
        calls+=1;
        if (n==0){
            return sum;
        }
        int num = n / b;
        int remainder = n % b;
        sum+=remainder;
        return count(num, b, sum);
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Write last four digits: ");
        int x = sc.nextInt();

        System.out.println("Write base: ");
        int base = sc.nextInt();

        int summ=0;

        System.out.println(count(x, base, summ));

    }




}
