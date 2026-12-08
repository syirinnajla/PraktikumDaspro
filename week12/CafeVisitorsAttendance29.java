package week12;

public class CafeVisitorsAttendance29 {

    static void listVisitors(String... visitorNames) {
        System.out.println("Visitor Name List:");

        for (String name : visitorNames) {
            System.out.println("- " + name);
        }
    }

    static void listVisitors(int tableNumber, String... visitorNames) {
        System.out.println("Table Number: " + tableNumber);
        System.out.println("Visitor Name List:");

        for (String name : visitorNames) {
            System.out.println("- " + name);
        }
    }

    static int calculateTotalPurchase(int... prices) {
        int total = 0;

        for (int price : prices) {
            total = total + price;
        }

        return total;
    }

    public static void main(String[] args) {

        listVisitors("Ali", "Budi", "Citra");
        listVisitors("Andi");
        listVisitors("Doni", "Eti", "Fahmi", "Galih");
        listVisitors();

        String[] guests = {"Ali", "Budi", "Citra"};
        listVisitors(guests);

        listVisitors(5, "Andi", "Budi", "Citra");

        System.out.println("Total 1: Rp" + calculateTotalPurchase(10000));
        System.out.println("Total 2: Rp" + calculateTotalPurchase(10000, 15000, 20000));
        System.out.println("Total 3: Rp" + calculateTotalPurchase(5000, 10000, 15000, 20000, 25000));
    }
}

