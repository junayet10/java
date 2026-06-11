import java.util.Scanner;

public class EvenArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter starting number: ");
        int start = sc.nextInt();

        System.out.print("Enter ending number: ");
        int end = sc.nextInt();

        int[] even = new int[end - start + 1];
        int count = 0;

        for(int i = start; i <= end; i++) {
            if(i % 2 == 0) {
                even[count++] = i;
            }
        }

        System.out.println("Even Numbers:");

        for(int i = 0; i < count; i++) {
            System.out.print(even[i] + " ");
        }

        sc.close();
    }
}