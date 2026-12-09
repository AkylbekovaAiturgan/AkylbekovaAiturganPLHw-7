import java.util.ArrayList;
import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();
        int m = input.nextInt();

        ArrayList<Integer> first = new ArrayList<>();
        ArrayList<Integer> second = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            first.add(input.nextInt());
        }
        for (int i = 0; i < m; i++) {
            second.add(input.nextInt());
        }
        first.addAll(second);
        for (int num : first) {
            System.out.print(num + " ");
        }
    }
}
