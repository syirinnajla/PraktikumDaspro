package week10;

import java.util.Scanner;

public class Assignment1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n;
        
        System.out.print("Enter the number of students: ");
        n = input.nextInt();

        int[] scores = new int[n];

        int total = 0;
        int highest = 0;
        int lowest = 100;

        for (int i = 0; i < n; i++) {
            System.out.print("Enter score for student " + (i + 1) + ": ");
            scores[i] = input.nextInt();

            total = total + scores[i];

            if (scores[i] > highest) {
                highest = scores[i];
            }

            if (scores[i] < lowest) {
                lowest = scores[i];
            }
        }

        double average = (double) total / n;

        System.out.println("\n===== STUDENT SCORE RESULTS =====");

        System.out.println("Average score: " + average);
        System.out.println("Highest score: " + highest);
        System.out.println("Lowest score: " + lowest);

        System.out.println("\nStudent Scores and Status:");

        for (int i = 0; i < n; i++) {
            System.out.print("Student " + (i + 1) + ": " + scores[i]);

            if (scores[i] >= 60) {
                System.out.println(" - PASS");
            } else {
                System.out.println(" - FAIL");
            }
        }

        input.close();
    }
}

