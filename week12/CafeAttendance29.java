package week12;
import java.util.Scanner;

public class CafeAttendance29 {

    public static void Menu() {
        System.out.println("===== CAFE RESTAURANT MENU =====");
        System.out.println("1. Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Toast - Rp 10,000");
        System.out.println("6. Fried Noodles - Rp 18,000");
        System.out.println("================================");
    }

    public static void Menu(String customerName, boolean isMember, int visitHour) {
        System.out.println("Welcome, " + customerName + "!");
        if (isMember) { System.out.println("You are a member, enjoy 10% off every purchase!");
        }
        if (visitHour >= 14 && visitHour <= 16) { System.out.println("Happy Hour! 20% discount on all drinks");
       }
            Menu();
       }
         public static int calculateTotalPriceAttendanceNo(int menuChoice, int itemCount) {
        int[] itemPrices = {15000, 20000, 22000, 12000, 10000, 18000};

        return itemPrices[menuChoice - 1] * itemCount;
    }

    public static double calculateDiscount(int total, String promoCode, boolean isMember) {
        double discount = 0;

        if (promoCode.equalsIgnoreCase("DISCOUNT50")) {
            discount = total * 0.50;
        } else if (promoCode.equalsIgnoreCase("DISCOUNT30")) {
            discount = total * 0.30;
        } else if (!promoCode.equalsIgnoreCase("NONE")) {
            System.out.println("Invalid promo code");
        }

        if (isMember) {
            discount = discount + (total * 0.10);
        }

        if (discount > total) {
            discount = total;
        }

        return discount;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter customer name: ");
        String name = sc.nextLine();
        System.out.print("Are you a member? (y/n): ");
        String member = sc.nextLine();

        boolean isMember = member.equalsIgnoreCase("y");

        System.out.print("Enter visit hour: ");
        int hour = sc.nextInt();
        sc.nextLine();

        Menu(name, isMember, hour);

        System.out.print("\nEnter number of different items: ");
        int n = sc.nextInt();

        int totalPayment = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Enter menu number: ");
            int menuChoice = sc.nextInt();

            System.out.print("Enter quantity: ");
            int itemCount = sc.nextInt();

            if (menuChoice >= 1 && menuChoice <= 6 && itemCount > 0) {
                int price = calculateTotalPriceAttendanceNo(menuChoice, itemCount);
                totalPayment = totalPayment + price;
            } else {
                System.out.println("Menu not available");
                i--;
            }
        }

        sc.nextLine();

        System.out.print("Enter promo code (NONE if no promo): ");
        String promoCode = sc.nextLine();

        double discount = calculateDiscount(totalPayment, promoCode, isMember);
        double finalPayment = totalPayment - discount;

        System.out.println("\n===== PAYMENT SUMMARY =====");
        System.out.println("Total price: Rp" + totalPayment);
        System.out.println("Discount: Rp" + discount);
        System.out.println("Total to be paid: Rp" + finalPayment);

        sc.close();
    }
}
