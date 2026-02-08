package assignmnet1;

import java.util.Scanner;

public class Series3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int N = sc.nextInt();

        int odd = 1;   
        int even = -2;  

        for (int i = 1; i <= N; i++) {

            if (i % 2 != 0) {
                System.out.print(odd+ " ");
                odd += 3;
            } else {
                System.out.print(even + " ");
                even -= 4;
            }
        }

        sc.close();
    }
}
