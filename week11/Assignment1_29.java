package week11;

import java.util.Scanner;

public class Assignment1_29 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        final int NUM_RESPONDENTS = 10;
        final int NUM_QUESTIONS = 6;

        int[][] survey = new int[NUM_RESPONDENTS][NUM_QUESTIONS];

        double overallTotal = 0;

        System.out.println("===== SURVEY PROGRAM =====");

        for (int i = 0; i < NUM_RESPONDENTS; i++) {

            System.out.println("\nRespondent " + (i + 1));

            for (int j = 0; j < NUM_QUESTIONS; j++) {

                System.out.print("Question " + (j + 1) + " (1-5): ");
                int answer = sc.nextInt();

                while (answer < 1 || answer > 5) {

                    System.out.println("Invalid answer! Enter 1-5.");

                    System.out.print("Question " + (j + 1) + " (1-5): ");
                    answer = sc.nextInt();
                }

                survey[i][j] = answer;

                overallTotal = overallTotal + answer;
            }
        }

        System.out.println("\n===== AVERAGE PER RESPONDENT =====");

        for (int i = 0; i < NUM_RESPONDENTS; i++) {

            double total = 0;

            for (int j = 0; j < NUM_QUESTIONS; j++) {

                total = total + survey[i][j];
            }

            double average = total / NUM_QUESTIONS;

            System.out.println("Respondent " + (i + 1)
                    + ": " + average);
        }

        System.out.println("\n===== AVERAGE PER QUESTION =====");

        for (int j = 0; j < NUM_QUESTIONS; j++) {

            double total = 0;

            for (int i = 0; i < NUM_RESPONDENTS; i++) {

                total = total + survey[i][j];
            }

            double average = total / NUM_RESPONDENTS;

            System.out.println("Question " + (j + 1)
                    + ": " + average);
        }

        double overallAverage =
                overallTotal / (NUM_RESPONDENTS * NUM_QUESTIONS);

        System.out.println("\n===== OVERALL AVERAGE =====");
        System.out.println("Overall average: " + overallAverage);

        sc.close();
    }
}

