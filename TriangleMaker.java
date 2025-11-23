/*
 * Written by Makayla Godfrey
 */

import java.util.Scanner;

public class TriangleMaker {

    public static void main(String[] args) {
        System.out.println("Welcome to Triangle Maker! Enter the size of the triangle.");

        Scanner scanner = new Scanner(System.in);
        int size = scanner.nextInt();

     
        if (size > 5) {
            System.out.println("Invaid: Maximum allowed size is 5.");
            return;
        }

       
        for (int i = 1; i <= size; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }


        for (int i = size - 1; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println("DONE!");
        scanner.close();
    }
}
