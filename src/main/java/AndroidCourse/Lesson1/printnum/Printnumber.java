package AndroidCourse.Lesson1.printnum;

import java.util.Scanner;
//
public class Printnumber {

    public static void main(String[] args) {
    Scanner scanner= new Scanner(System.in);
        System.out.println("enter a number");
    int num = scanner.nextInt();
    for(int i= 1 ; i <= num; i++){
        System.out.println(i);

    }
    scanner.close();
    }
}
