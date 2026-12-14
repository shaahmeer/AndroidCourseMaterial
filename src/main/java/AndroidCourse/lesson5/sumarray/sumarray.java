package AndroidCourse.lesson5.sumarray;

import java.util.Scanner;

public class sumarray {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Write array size");
            int[] array = new int[scanner.nextInt()];

            for (int i = 0; i < array.length; i++) {
                array[i] = scanner.nextInt();
            }

            long sum = 0;
            for (int number : array) {
                sum += number;
                
            }

            System.out.println(sum);
        }
    }
}
