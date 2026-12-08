package week12;

public class LaundrySummaryAttendance29 {

    static String[] services = {
        "Wash & Dry",
        "Wash & Iron",
        "Iron Only",
        "Express"
    };

    static int[] prices = {
        6000, 8000, 5000, 12000
    };

    static String[] days = {
        "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"
    };

    static int[][] data = new int[4][6];

    static void inputData() {

        int[][] values = {
            {12, 15, 10, 18, 20, 25},
            {20, 18, 22, 15, 30, 35},
            {8, 5, 10, 7, 6, 12},
            {3, 6, 2, 5, 8, 10}
        };

        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                data[i][j] = values[i][j];
            }
        }
    }

    static void displayData() {

        System.out.println("\n===== LAUNDRY DATA =====");

        System.out.printf("%-15s", "Service");

        for (int j = 0; j < days.length; j++) {
            System.out.printf("%8s", days[j]);
        }

        System.out.println();

        for (int i = 0; i < data.length; i++) {

            System.out.printf("%-15s", services[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%8d", data[i][j]);
            }

            System.out.println();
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

        inputData();

        displayData();

        for (int i = 0; i < services.length; i++) {
            System.out.println("Total " + services[i] + ": "
                    + totalPerService(data, i) + " kg");
        }

        highestService();

        int day = busiestDay(data);

        System.out.println("\nBusiest day: " + days[day]);

        calculateIncome();
    }
}

