import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int targetNumber = random.nextInt(100) + 1;
        int guess = 0;

        System.out.println("1 ilə 100 arasında bir ədəd tutdum. Tapmağa çalışın!");

        while (guess != targetNumber) {
            System.out.print("Təxmininiz: ");
            guess = scanner.nextInt();

            if (guess < targetNumber) {
                System.out.println("Daha böyük ədəd daxil edin.");
            } else if (guess > targetNumber) {
                System.out.println("Daha kiçik ədəd daxil edin.");
            } else {
                System.out.println("Təbriklər! Doğru ədədi tapdınız: " + targetNumber);
            }
        }

        scanner.close();
    }
}