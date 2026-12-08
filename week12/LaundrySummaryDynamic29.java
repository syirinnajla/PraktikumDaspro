package week12;

import java.util.Scanner;

public class LaundrySummaryDynamic29 {

    static Scanner sc = new Scanner(System.in);

    static int[][] data;
    static String[] services;
    static int[] prices;

    static void inputData(int numServices, int numDays) {

        services = new String[numServices];
        prices = new int[numServices];
        data = new int[numServices][numDays];

        for (int i = 0; i < numServices; i++) {

            sc.nextLine();

            System.out.print("Enter service name: ");
            services[i] = sc.nextLine();

            System.out.print("Enter price per kg: ");
            prices[i] = sc.nextInt();

            for (int j = 0; j < numDays; j++) {
                System.out.print("Enter weight for Day " + (j + 1) + ": ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void displayData() {

        System.out.println("\n===== LAUNDRY DATA =====");

        System.out.printf("%-15s", "Service");

        for (int j = 0; j < data[0].length; j++) {
            System.out.printf("%10s", "Day " + (j + 1));
        }

        System.out.printf("%12s%n", "Price/kg");

        for (int i = 0; i < data.length; i++) {

            System.out.printf("%-15s", services[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%10d", data[i][j]);
            }

            System.out.printf("%12d%n", prices[i]);
        }
    }

    static int totalPerService(int[][] data, int serviceIndex) {

        int total = 0;

        for (int j = 0; j < data[serviceIndex].length; j++) {
            total = total + data[serviceIndex][j];
        }

        return total;
    }

    static void highestService() {

        int highest = 0;

        for (int i = 1; i < data.length; i++) {
            if (totalPerService(data, i) > totalPerService(data, highest)) {
                highest = i;
            }
        }

        System.out.println("\nHighest service: " + services[highest]);
        System.out.println("Total weight: " + totalPerService(data, highest) + " kg");
    }

    static int busiestDay(int[][] data) {

        int busiest = 0;

        for (int j = 1; j < data[0].length; j++) {

            int totalCurrent = 0;
            int totalHighest = 0;

            for (int i = 0; i < data.length; i++) {
                totalCurrent = totalCurrent + data[i][j];
                totalHighest = totalHighest + data[i][busiest];
            }

            if (totalCurrent > totalHighest) {
                busiest = j;
            }
        }

        return busiest;
    }

    static void calculateIncome() {

        int totalIncome = 0;

        System.out.println("\n===== LAUNDRY INCOME =====");

        for (int i = 0; i < services.length; i++) {

            int weight = totalPerService(data, i);
            int income = weight * prices[i];

            totalIncome = totalIncome + income;

            System.out.println(services[i] + ": Rp" + income);
        }

        System.out.println("Total income: Rp" + totalIncome);
    }

    public static void main(String[] args) {

        System.out.print("Enter number of services: ");
        int numServices = sc.nextInt();

        System.out.print("Enter number of days: ");
        int numDays = sc.nextInt();

        inputData(numServices, numDays);

        displayData();

        for (int i = 0; i < services.length; i++) {
            System.out.println("Total " + services[i] + ": "
                    + totalPerService(data, i) + " kg");
        }

        highestService();

        int day = busiestDay(data);

        System.out.println("\nBusiest day: Day " + (day + 1));

        calculateIncome();

        sc.close();
    }
}

