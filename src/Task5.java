import java.util.ArrayList;
import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();

        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(input.nextInt());
        }

        int last = list.remove(list.size() - 1);

        list.add(0, last);

        for (int num : list) {
            System.out.print(num + " ");
        }
    }
}