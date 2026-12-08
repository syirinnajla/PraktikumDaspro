package week11;
import java.util.Arrays;

public class Numbers29 {
    public static void main(String[] args) {

        int[][] myNumbers = new int[3][];

        myNumbers[0] = new int[5];
        myNumbers[1] = new int[3];
        myNumbers[2] = new int[1];

        System.out.println("===== JAGGED ARRAY =====");

        for (int i = 0; i < myNumbers.length; i++) {
            System.out.println(Arrays.toString(myNumbers[i]));
        }

        System.out.println("\n===== ROW LENGTH =====");

        for (int i = 0; i < myNumbers.length; i++) {
            System.out.println("Length of row " + (i + 1) + ": "
                    + myNumbers[i].length);
        }

        myNumbers[0][0] = 10;
        myNumbers[0][1] = 20;
        myNumbers[0][2] = 30;
        myNumbers[0][3] = 40;
        myNumbers[0][4] = 50;

        myNumbers[1][0] = 60;
        myNumbers[1][1] = 70;
        myNumbers[1][2] = 80;

        myNumbers[2][0] = 90;

        System.out.println("\n===== UPDATED ARRAY =====");

        System.out.println(Arrays.deepToString(myNumbers));

        myNumbers[0] = new int[7];

        System.out.println("\n===== AFTER CHANGING ROW 1 =====");

        System.out.println("Number of rows: " + myNumbers.length);
        System.out.println("Length of row 1: " + myNumbers[0].length);

    }
}

