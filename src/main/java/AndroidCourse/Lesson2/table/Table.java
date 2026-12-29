package AndroidCourse.Lesson2.table;

import java.util.Scanner;
//
public class Table {
        public static void main(String[] args) {
            try (Scanner scanner = new Scanner(System.in)) {
                int n = scanner.nextInt();

                for (int i = 1; i <= 10; i++) {
                    long product = (long) n * i;
                    System.out.println(n + " * " + i + " = " + product);
                }
            }
        }
    }

