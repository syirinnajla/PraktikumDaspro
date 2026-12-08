package week10;

import java.util.Scanner;

public class Assignment2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] menu = {
            "Fried Rice",
            "Fried Noodles",
            "Toast",
            "French Fries",
            "Pulled Tea",
            "Cappuccino",
            "Chocolate Ice"
        };

        int[] prices = {
            15000, 13000, 10000, 12000,
            8000, 18000, 20000
        };
        System.out.println("===== CAMPUS CAFE MENU =====");

        for (int i = 0; i < menu.length; i++) {
            System.out.println(menu[i] + " - Rp" + prices[i]);
        }
        System.out.print("\nEnter menu name to search: ");
        String search = input.nextLine();

        int found = -1;

        for (int i = 0; i < menu.length; i++) {
            if (menu[i].equalsIgnoreCase(search)) {
                found = i;
                break;
            }
        }

        if (found != -1) {
            System.out.println("Item found: " + menu[found]);
            System.out.println("Price: Rp" + prices[found]);
        } else {
            System.out.println("Sorry, this item is not available.");
        }
        System.out.print("\nEnter number of items to order: ");
        int n = input.nextInt();
        input.nextLine();

        String[] orders = new String[n];
        int[] orderPrices = new int[n];

        int total = 0;

        for (int i = 0; i < n; i++) {

            boolean valid = false;

            while (!valid) {
                System.out.print("Enter item name for order " + (i + 1) + ": ");
                String orderName = input.nextLine();

                for (int j = 0; j < menu.length; j++) {

                    if (menu[j].equalsIgnoreCase(orderName)) {

                        orders[i] = menu[j];
                        orderPrices[i] = prices[j];

                        total = total + prices[j];

                        System.out.println("Order added successfully!");
                        System.out.println("Price: Rp" + prices[j]);

                        valid = true;
                        break;
                    }
                }

                if (!valid) {
                    System.out.println("Item not found! Please enter a valid menu name.");
                }
            }
        }
        System.out.println("\n===== ORDER SUMMARY =====");

        for (int i = 0; i < n; i++) {
            System.out.println((i + 1) + ". " + orders[i] + " - Rp" + orderPrices[i]);
        }

        System.out.println("----------------------------");
        System.out.println("Total Cost: Rp" + total);

        System.out.println("\nThank you for ordering!");

        input.close();
    }
}

