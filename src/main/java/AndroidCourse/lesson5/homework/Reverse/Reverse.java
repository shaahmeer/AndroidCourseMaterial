package AndroidCourse.lesson5.homework.Reverse;

import java.util.Arrays;

//Reverse the array in place, without creating a second array, and print the result.
public class Reverse {
    public void reverse_Array(){
        int[] array = {1,2,3,4,5};
        int left =0;
        int right = array.length-1;
        int temp;
        while(left<right){
            temp = array[left];
            array[left] =array[right];
            array[right] = temp;
            left++;
            right--;

        }
        System.out.println(Arrays.toString(array));
    }
//
    public static void main(String[] args) {
        Reverse reverse = new Reverse();
        reverse.reverse_Array();

    }
}
