package assignmnet1;
import java.util.Scanner;
public class Series4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();

        long a = 1, b = 5, c = 8;

        if (n >= 1) System.out.print(a + " ");
        if (n >= 2) System.out.print(b + " ");
        if (n >= 3) System.out.print(c + " ");

        for (int i = 3; i < n; i++) {
            long next = a + b + c;
            System.out.print(next + " ");
            a = b;
            b = c;
            c = next;
        }

        sc.close();
    }
}
