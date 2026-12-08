package week12;

import java.util.Scanner;

public class WasteBankAttendance29 {

    static double[] inputDeposits(int n) {
        Scanner sc = new Scanner(System.in);
        double[] deposits = new double[n];

        for (int i = 0; i < deposits.length; i++) {
            System.out.print("Enter deposit weight for customer " + (i + 1) + ": ");
            deposits[i] = sc.nextDouble();
        }
        return deposits;
    }
    static void displayDeposits(double[] deposits) {
        System.out.println("\n===== DEPOSIT LIST =====");
        for (int i = 0; i < deposits.length; i++) {
            System.out.println("Customer " + (i + 1) + ": " + deposits[i] + " kg");
        }
    }
    static double totalDeposits(double[] deposits) {
        double total = 0;
        for (int i = 0; i < deposits.length; i++) {
            total = total + deposits[i];
        }
        return total;
    }

    static double calculateBalance(double weight, double price) {
        return weight * price;
    }

    static int topDepositor(double[] deposits) {

        int highest = 0;

        for (int i = 1; i < deposits.length; i++) {
            if (deposits[i] > deposits[highest]) {
                highest = i;
            }
        }

        return highest;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of customers: ");
        int n = sc.nextInt();

        double[] deposits = inputDeposits(n);

        displayDeposits(deposits);

        System.out.println("\n===== CUSTOMER BALANCE =====");

        for (int i = 0; i < deposits.length; i++) {
            double balance = calculateBalance(deposits[i], 3000);

            System.out.println("Customer " + (i + 1) + ": Rp" + balance);
        }

        System.out.println("\nTotal deposits: " + totalDeposits(deposits) + " kg");

        int highest = topDepositor(deposits);

        System.out.println("Top depositor: Customer " + (highest + 1));
        System.out.println("Highest deposit: " + deposits[highest] + " kg");

        sc.close();
    }
}

