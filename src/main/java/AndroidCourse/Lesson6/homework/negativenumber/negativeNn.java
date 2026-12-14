package AndroidCourse.Lesson6.homework.negativenumber;

import java.util.Arrays;

//1. Negative Numbers First
//Move the negative numbers to the front, maintaining the order within each group.
//[4, -3, 2, -1, 0, -5] → [-3, -1, -5, 4, 2, 0]
static class negativeNn {
    public void Negative_number(int[] array){
        int[] corrected = new int[array.length];
        int temp=0;
        for(int number : array) {
            if (number < 0) {
                corrected[temp] = number;
                temp++;
            }
        }
            for(int number : array) {
                if (number >= 0) {
                    corrected[temp] = number;
                    temp++;
                }
            }
            System.out.println(Arrays.toString(corrected).toCharArray());





    }


    }

   public static void main(String[] args) {

   negativeNn negativeN= new negativeNn();
   negativeN.Negative_number(new int[]{1,2,3,-2,-3});

}

