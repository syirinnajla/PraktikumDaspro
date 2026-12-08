package week12;
import java.util.Scanner;

public class CylinderConeAttendanceNo29 {

    static double circleArea(double r) {
        return Math.PI * r * r;
    }

    static double cylinderVolume(double r, double h) {
        return circleArea(r) * h;
    }

    static double cylinderSurfaceArea(double r, double h) {
        return 2 * Math.PI * r * (r + h);
    }

    static double coneVolume(double r, double h) {
        return cylinderVolume(r, h) / 3;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== SOLID GEOMETRY MENU =====");
            System.out.println("1. Circle Area");
            System.out.println("2. Cylinder Volume");
            System.out.println("3. Cylinder Surface Area");
            System.out.println("4. Cone Volume");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            choice = sc.nextInt();

            if (choice >= 1 && choice <= 4) {

                System.out.print("Enter radius: ");
                double r = sc.nextDouble();

                if (choice != 1) {
                    System.out.print("Enter height: ");
                    double h = sc.nextDouble();

                    if (choice == 2) {
                        System.out.println("Cylinder Volume: " + cylinderVolume(r, h));
                    } else if (choice == 3) {
                        System.out.println("Cylinder Surface Area: " + cylinderSurfaceArea(r, h));
                    } else {
                        System.out.println("Cone Volume: " + coneVolume(r, h));
                    }

                } else {
                    System.out.println("Circle Area: " + circleArea(r));
                }

            } else if (choice != 0) {
                System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        System.out.println("Program finished.");

        sc.close();
    }
}

