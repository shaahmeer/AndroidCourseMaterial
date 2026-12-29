package AndroidCourse.Lesson1.twointegers;

import java.util.Scanner;
//
public  class Twointeger {
    public static int sum(int one, int two) {
        return one + two;
    }

    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            System.out.println("first number: ");
            int num1 = scanner.nextInt();
            System.out.println("second number");
            int num2 = scanner.nextInt();


            System.out.println("total sum is :" + sum(num1, num2));
        }
    }

