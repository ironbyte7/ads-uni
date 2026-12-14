import java.util.Scanner;

public class Third{
    static int calls = 0;
    static int find(long a, int n, long m){
        calls+=1;
        if(n==0){
            return 1%m;
        }
        return a * (find(a, n-1, m)) % m;
    }

    static int find1(int a, int n, int m){
        if (n==0){
            return 1%m;
        }

        int smth = find1(a, n/2, m);
        int res = (smth * smth) % m;
        if (n % 2 == 1) {
            return (res*a)%m;
        }
        return res;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Write a: ");
        int a = sc.nextLong();

        System.out.println("Write n: ");
        int n = sc.nextInt();

        System.out.println("Write m: ");
        int m = sc.nextLong();

        System.out.println(find(a, n, m));
        System.out.println(find1(a, n, m));
    }
    
}
