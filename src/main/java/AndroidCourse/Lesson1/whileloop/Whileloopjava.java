package AndroidCourse.Lesson1.whileloop;

import java.util.Scanner;
//
public class Whileloopjava {
    public static int number;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("write any number ");
        number = scanner.nextInt();

        System.out.println(numcount(number));

    }

    public static int numcount(int number) {
        int sum = 0;
        int count =1;
        while (count <= number) {
           sum+=count;
           count++;

        }
        return sum;
    }
}
