package AndroidCourse.Lesson1.loop;

import java.util.Scanner;
//
public class Loop {
    public static int loop1(int num1){

        for (int i=1; i< num1-1; i++){
            System.out.println(i);
        }
        return num1;
    }
    public static void main(String[] args) {

        Scanner sc= new Scanner(System.in);
        int num12 = sc.nextInt();

        System.out.println(loop1(num12));

    }
}
