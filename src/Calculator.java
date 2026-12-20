import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Birinci ədədi daxil edin: ");
        double num1 = scanner.nextDouble();

        System.out.print("İkinci ədədi daxil edin: ");
        double num2 = scanner.nextDouble();

        System.out.print("Əməliyyatı seçin (+, -, *, /): ");
        char operator = scanner.next().charAt(0);

        double result;

        switch (operator) {
            case '+':
                result = num1 + num2;
                System.out.println("Nəticə: " + result);
                break;
            case '-':
                result = num1 - num2;
                System.out.println("Nəticə: " + result);
                break;
            case '*':
                result = num1 * num2;
                System.out.println("Nəticə: " + result);
                break;
            case '/':
                if (num2 == 0) {
                    System.out.println("Xəta: Sıfıra bölmək olmaz!");
                } else {
                    result = num1 / num2;
                    System.out.println("Nəticə: " + result);
                }
                break;
            default:
                System.out.println("Yanlış əməliyyat simvolu daxil edilib!");
        }

        scanner.close();
    }
}