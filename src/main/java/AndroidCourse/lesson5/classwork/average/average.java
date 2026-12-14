package AndroidCourse.lesson5.classwork.average;



import java.util.Scanner;



public class average {
    public void average_Of_Array(int arr[]){


       int sum= 0;
        for(int number:arr){
           sum += number;
        }
        double average =  (double) sum / arr.length;
        System.out.println(average);
    }

    public static void main(String[] args) {

        Scanner scanner= new Scanner(System.in);
        int [] arr = {1,2,3,4,5,6};
        average average = new average();
        average.average_Of_Array(arr);

    }

}
