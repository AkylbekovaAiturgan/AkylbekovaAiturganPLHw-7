import java.util.ArrayList;
import java.util.Scanner;
public class Task2 {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        ArrayList<String> w=new ArrayList<>();
        for (int i=0;i<n; i++) {
            w.add(in.next());
        }
        int c=0;
        for (int i=0; i<w.size(); i++) {
            if (w.get(i).startsWith("A")) {
                c++;
            }
        }
        System.out.println(c);
    }
}
