import java.util.Arrays;

public class ArrayAnalyzer {
    public static void main(String[] args) {
        int[] numbers = {24, 7, 91, 13, 56, 4, 68};

        int max = numbers[0];
        int min = numbers[0];
        int sum = 0;

        for (int num : numbers) {
            if (num > max) {
                max = num;
            }
            if (num < min) {
                min = num;
            }
            sum += num;
        }

        double average = (double) sum / numbers.length;

        System.out.println("Massiv: " + Arrays.toString(numbers));
        System.out.println("Ən böyük ədəd: " + max);
        System.out.println("Ən kiçik ədəd: " + min);
        System.out.println("Ədədi orta: " + average);
    }
}