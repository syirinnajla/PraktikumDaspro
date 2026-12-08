package week12;

import java.util.Scanner;

public class CubePyramidAttendance29 {

    static int squareArea(int s) {
        return s * s;
    }

    static int cubeVolume(int s) {
        return s * s * s;
    }

    static int cubeSurfaceArea(int s) {
        return 6 * squareArea(s);
    }

    static double squarePyramidVolume(int s, int h) {
        return (double) squareArea(s) * h / 3;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== SOLID GEOMETRY MENU =====");
            System.out.println("1. Square Area");
            System.out.println("2. Cube Volume");
            System.out.println("3. Cube Surface Area");
            System.out.println("4. Square Pyramid Volume");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            choice = sc.nextInt();

            if (choice == 1) {

                System.out.print("Enter side: ");
                int s = sc.nextInt();

                System.out.println("Square Area: " + squareArea(s));

            } else if (choice == 2) {

                System.out.print("Enter side: ");
                int s = sc.nextInt();

                System.out.println("Cube Volume: " + cubeVolume(s));

            } else if (choice == 3) {

                System.out.print("Enter side: ");
                int s = sc.nextInt();

                System.out.println("Cube Surface Area: " + cubeSurfaceArea(s));

            } else if (choice == 4) {

                System.out.print("Enter side: ");
                int s = sc.nextInt();

                System.out.print("Enter height: ");
                int h = sc.nextInt();

                System.out.println("Square Pyramid Volume: " + squarePyramidVolume(s, h));

            } else if (choice != 0) {
                System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        System.out.println("Program finished.");

        sc.close();
    }
}
