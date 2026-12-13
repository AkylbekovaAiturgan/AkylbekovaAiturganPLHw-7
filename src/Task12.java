
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Collections;

public class Task12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ArrayList<Integer> odd = new ArrayList<>();
        ArrayList<Integer> even = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();

            if (num % 2 != 0) {
                odd.add(num);
            } else {
                even.add(num);
            }
        }

        Collections.sort(odd);
        Collections.sort(even, Collections.reverseOrder());

        for (int i = 0; i < odd.size(); i++) {
            System.out.print(odd.get(i) + " ");
        }

        for (int i = 0; i < even.size(); i++) {
            System.out.print(even.get(i) + " ");
        }

        sc.close();
    }
}
