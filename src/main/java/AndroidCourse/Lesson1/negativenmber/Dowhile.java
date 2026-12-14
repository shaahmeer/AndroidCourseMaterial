package AndroidCourse.Lesson1.negativenmber;

import java.util.Scanner;
//
public class Dowhile {
    public static void negative(Scanner scanner){
        int num;
        do {
            num = scanner.nextInt();
            if(num>=0){
                System.out.println(num);

            }
        } while (num >= 0);


    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        negative(scanner);

    }
}
