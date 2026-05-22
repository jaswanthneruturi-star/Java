import java.util.Scanner;
public class eleven {
    public static void main(String[] args) {
        
        int a = 0;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number to check prime or non prime: ");
        a = scanner.nextInt();
        boolean isPrime = true;
        for (int i = 2; i < a; i++) {
            if (a % i == 0) {
                isPrime = false;
                break;
            }
        }  
        if (isPrime) {
            System.out.println(a + " is a prime number.");
        } else {
            System.out.println(a + " is not a prime number.");
        }
        scanner.close();
    }
}