
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Collections;

public class Task15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> indexes = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
            indexes.add(i + 1);
        }

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (list.get(i) > list.get(j)) {
                    Collections.swap(list, i, j);
                    Collections.swap(indexes, i, j);
                }
            }
        }

        long min = (long) list.get(1) - list.get(0);

        int index1 = indexes.get(0);
        int index2 = indexes.get(1);

        for (int i = 1; i < n - 1; i++) {
            long diff = (long) list.get(i + 1) - list.get(i);

            if (diff < min) {
                min = diff;
                index1 = indexes.get(i);
                index2 = indexes.get(i + 1);
            }
        }

        System.out.println(min);
        System.out.println(index1 + " " + index2);

        sc.close();
    }
}
