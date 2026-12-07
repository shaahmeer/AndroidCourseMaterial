package AndroidCourse.Lesson4.Reverse;

import java.util.Scanner;

import static AndroidCourse.Lesson4.Reverse.Method.reverseWordOrder;

public class reversestring {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            String text = scanner.nextLine();
            System.out.println(reverseWordOrder(text));
        }
    }
}
