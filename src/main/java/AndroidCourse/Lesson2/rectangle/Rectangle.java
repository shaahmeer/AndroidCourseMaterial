package AndroidCourse.Lesson2.rectangle;

import java.util.Scanner;
//
public class Rectangle {
    public static boolean calculation(Scanner scanner){
        double length = scanner.nextDouble();
        double width = scanner.nextDouble();
        double perimeter = 2*(length+width);
        double area = length * width;
        System.out.println("area : " + area);
        System.out.println("perimeter : " + perimeter);


        return true;
    }
    public static void main(String[] args) {
           Scanner scanner = new Scanner(System.in);
           System.out.println(calculation(scanner));

    }
}
