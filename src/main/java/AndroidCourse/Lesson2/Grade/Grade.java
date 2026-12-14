package AndroidCourse.Lesson2.Grade;

import java.util.Scanner;
//
public class Grade {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int score = scanner.nextInt();

            if (score < 0 || score > 100) {
                System.out.println("Enter a correct score from  0 to 100.");
            } else if (score >= 90) {
                System.out.println("Grade A");
            } else if (score >= 75) {
                System.out.println("Grade B");
            } else if (score >= 50) {
                System.out.println("Grade C");
            } else if (score >= 30) {
                System.out.println("Grade D");
            } else {
                System.out.println("Grade F");
            }
        }
    }
}