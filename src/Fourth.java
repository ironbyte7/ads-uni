import java.util.Scanner;
public class Fourth{
    static int calls=0;
    static int G(int p, int q, int n){
        calls+=1;
        if(n==0){
            return p;
        }

        if(n==1){
            return q;
        }

        return G(p, q, n-1) + G(p, q, n-2);
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Write p: ");
        int p = sc.nextInt();

        System.out.println("Write q: ");
        int q = sc.nextInt();

        System.out.println("Write n: ");
        int n = sc.nextInt();
        calls=0;
        System.out.println(G(p, q, n));
        System.out.println("Calls: " + calls);
    }
}
