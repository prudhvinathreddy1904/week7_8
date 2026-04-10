package week7_8.level2;

import java.util.Scanner;

public class problem1 {

    public static int recursiveSum(int n) {
        if (n == 1)
            return 1;
        return n + recursiveSum(n - 1);
    }

    public static int formulaSum(int n) {
        return (n * (n + 1)) / 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n > 0) {
            int sum1 = recursiveSum(n);
            int sum2 = formulaSum(n);

            System.out.println("Recursive Sum = " + sum1);
            System.out.println("Formula Sum = " + sum2);

            if (sum1 == sum2)
                System.out.println("Both results are correct");
            else
                System.out.println("Results are not matching");
        }
    }
}
