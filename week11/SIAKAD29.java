package week11;
import java.util.Scanner;

public class SIAKAD29 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numStudents = sc.nextInt();

        System.out.print("Enter number of courses: ");
        int numCourses = sc.nextInt();

        int[][] scores = new int[numStudents][numCourses];

        for (int i = 0; i < scores.length; i++) {

            System.out.println("\nEnter scores for student " + (i + 1));

            double totalPerStudent = 0;

            for (int j = 0; j < scores[i].length; j++) {

                System.out.print("Score for course " + (j + 1) + ": ");
                scores[i][j] = sc.nextInt();

                totalPerStudent = totalPerStudent + scores[i][j];
            }

            double average = totalPerStudent / scores[i].length;

            System.out.println("Average score: " + average);
        }

        System.out.println("\n===== AVERAGE SCORE OF EACH COURSE =====");

        for (int j = 0; j < scores[0].length; j++) {

            double totalPerCourse = 0;

            for (int i = 0; i < scores.length; i++) {

                totalPerCourse = totalPerCourse + scores[i][j];
            }

            double averageCourse = totalPerCourse / scores.length;

            System.out.println("Course " + (j + 1) + ": " + averageCourse);
        }

        sc.close();
    }
}

