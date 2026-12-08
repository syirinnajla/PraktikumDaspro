package week11;

import java.util.Scanner;

public class CinemaWithScanner29 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[][] audience = new String[4][2];

        int choice;

        do {
            System.out.println("\n===== CINEMA MENU =====");
            System.out.println("1. Enter audience data");
            System.out.println("2. Show audience list");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.print("Enter name: ");
                String name = sc.nextLine();

                System.out.print("Enter row (1-4): ");
                int row = sc.nextInt();

                System.out.print("Enter column (1-2): ");
                int col = sc.nextInt();
                sc.nextLine();

                if (row < 1 || row > audience.length ||
                    col < 1 || col > audience[row - 1].length) {

                    System.out.println("Invalid seat number!");

                } else if (audience[row - 1][col - 1] != null) {

                    System.out.println("Sorry, this seat is already taken!");

                } else {

                    audience[row - 1][col - 1] = name;

                    System.out.println("Audience added successfully!");
                }

            } else if (choice == 2) {

                System.out.println("\n===== AUDIENCE LIST =====");

                for (int i = 0; i < audience.length; i++) {

                    System.out.print("Row " + (i + 1) + ": ");

                    for (int j = 0; j < audience[i].length; j++) {

                        if (audience[i][j] == null) {
                            System.out.print("***\t");
                        } else {
                            System.out.print(audience[i][j] + "\t");
                        }
                    }

                    System.out.println();
                }

            } else if (choice == 3) {

                System.out.println("Thank you! Program finished.");

            } else {

                System.out.println("Invalid menu choice!");
            }

        } while (choice != 3);

        sc.close();
    }
}
