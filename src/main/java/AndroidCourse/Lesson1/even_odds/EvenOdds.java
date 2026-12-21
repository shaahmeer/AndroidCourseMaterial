package AndroidCourse.Lesson1.even_odds;

import java.util.Scanner;
//
public class EvenOdds {
     public static void main(String[] args) {
        System.out.println("enter number ");
        Scanner scanner= new Scanner(System.in);
        int num = scanner.nextInt();
        EvenOdd evenOdds = new EvenOdd();
        evenOdds.even_odds(num);
    }
    public void evenodd(int num) {
        if (num%2==0){
            System.out.println("even");
        }else{
            System.out.println("odds");
        }
    }
}
