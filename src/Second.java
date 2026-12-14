import java.util.Scanner;

public class Second{
    static int calls = 0;
    static int find(int arr[], int s, int max){
        calls+=1;
        if (s==0){
            if(arr[0]>max){
                return arr[0];
            }
            return max;

        }
        if (max < arr[s-1]){
            max=arr[s-1];
            return find(arr, s-1, max);
        }

        else {
            return find(arr, s-1, max);
        }
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Print the size of an array: ");
        int size = sc.nextInt();

        if (size<=0){
            System.out.println("Invalid number!");
        }
        else {
            int[] array = new int[size];

            for (int i = 0; i < size; i++) {
                System.out.println("Print elements one by one: ");
                array[i] = sc.nextInt();
            }

            int max = array[size - 1];

            System.out.println(find(array, size - 1, max));
        }
    }
}
