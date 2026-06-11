import java.util.Scanner;

public class PrimeArray {

    static boolean isPrime(int n) {

        if(n < 2)
            return false;

        for(int i = 2; i <= Math.sqrt(n); i++) {
            if(n % i == 0)
                return false;
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter starting number: ");
        int start = sc.nextInt();

        System.out.print("Enter ending number: ");
        int end = sc.nextInt();

        int[] prime = new int[end - start + 1];
        int count = 0;

        for(int i = start; i <= end; i++) {
            if(isPrime(i)) {
                prime[count++] = i;
            }
        }

        System.out.println("Prime Numbers:");

        for(int i = 0; i < count; i++) {
            System.out.print(prime[i] + " ");
        }

        sc.close();
    }
}