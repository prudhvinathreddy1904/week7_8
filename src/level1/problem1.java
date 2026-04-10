package week7_8.level1;

import java.util.Scanner;

public class problem1 {

    public static int calculateHandshakes(int n) {
        return (n * (n - 1)) / 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numberOfStudents = sc.nextInt();

        int result = calculateHandshakes(numberOfStudents);

        System.out.println("Maximum number of handshakes = " + result);
    }
}