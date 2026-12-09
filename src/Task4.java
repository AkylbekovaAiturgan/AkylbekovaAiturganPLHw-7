import java.util.ArrayList;
import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();

        ArrayList<Double> numbers = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            numbers.add(input.nextDouble());
        }

        int count = 0;
        double sum = 0;

        for (double num : numbers) {
            if (num < 0) {
                count++;
                sum += num;
            }
        }

        System.out.printf("%d %.2f", count, sum);
    }
}
