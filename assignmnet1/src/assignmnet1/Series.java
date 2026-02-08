package assignmnet1;
import java.util.Scanner;

public class Series {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();

        int value = 1;

        for (int i = 1; i <= n; i++) {
            System.out.print((i % 2 == 0 ? -value : value) + " ");
            value = value + (i * i);
        }

        sc.close();
    }
}
